package com.thamankhadka.civilobjectives.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.thamankhadka.civilobjectives.data.ConcreteQuestionsRepository
import com.thamankhadka.civilobjectives.data.QuotesRepository
import com.thamankhadka.civilobjectives.model.AttemptSummary
import com.thamankhadka.civilobjectives.model.EvaluatedQuestion
import com.thamankhadka.civilobjectives.model.ExamPhase
import com.thamankhadka.civilobjectives.model.ObjectiveQuestion
import com.thamankhadka.civilobjectives.model.OptionKey
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ExamUiState(
    val phase: ExamPhase = ExamPhase.HUB,
    val questions: List<ObjectiveQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswers: Map<Int, OptionKey> = emptyMap(),
    val elapsedSeconds: Int = 0,
    val showUnansweredWarning: Boolean = false,
    val recentAttempts: List<AttemptSummary> = emptyList(),
    val activeQuoteIndex: Int = 0
)

class ExamViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("civil_objectives_prefs", Context.MODE_PRIVATE)
    private val _uiState = MutableStateFlow(ExamUiState(recentAttempts = loadAttempts()))
    val uiState: StateFlow<ExamUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    fun prevQuote() {
        val total = QuotesRepository.quotes.size
        _uiState.update { state ->
            val prev = if (state.activeQuoteIndex == 0) total - 1 else state.activeQuoteIndex - 1
            state.copy(activeQuoteIndex = prev)
        }
    }

    fun nextQuote() {
        val total = QuotesRepository.quotes.size
        _uiState.update { state ->
            state.copy(activeQuoteIndex = (state.activeQuoteIndex + 1) % total)
        }
    }

    fun randomQuote() {
        val total = QuotesRepository.quotes.size
        _uiState.update { state ->
            var next = (0 until total).random()
            if (next == state.activeQuoteIndex && total > 1) {
                next = (state.activeQuoteIndex + 1) % total
            }
            state.copy(activeQuoteIndex = next)
        }
    }

    fun selectQuote(index: Int) {
        _uiState.update { it.copy(activeQuoteIndex = index) }
    }

    fun startNewMockTest() {
        timerJob?.cancel()
        val freshTen = ConcreteQuestionsRepository.getShuffledMockTest(10)
        _uiState.update {
            it.copy(
                phase = ExamPhase.ACTIVE,
                questions = freshTen,
                currentIndex = 0,
                selectedAnswers = emptyMap(),
                elapsedSeconds = 0,
                showUnansweredWarning = false
            )
        }
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                _uiState.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }
            }
        }
    }

    fun exitToHub() {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                phase = ExamPhase.HUB,
                showUnansweredWarning = false
            )
        }
    }

    fun selectOption(questionId: Int, option: OptionKey) {
        _uiState.update { state ->
            val updated = state.selectedAnswers.toMutableMap().apply {
                put(questionId, option)
            }
            state.copy(selectedAnswers = updated, showUnansweredWarning = false)
        }
    }

    fun goToQuestion(index: Int) {
        _uiState.update { state ->
            if (index in state.questions.indices) {
                state.copy(currentIndex = index, showUnansweredWarning = false)
            } else {
                state
            }
        }
    }

    fun previousQuestion() {
        _uiState.update { state ->
            state.copy(
                currentIndex = (state.currentIndex - 1).coerceAtLeast(0),
                showUnansweredWarning = false
            )
        }
    }

    fun nextQuestion() {
        _uiState.update { state ->
            state.copy(
                currentIndex = (state.currentIndex + 1).coerceAtMost(state.questions.lastIndex.coerceAtLeast(0)),
                showUnansweredWarning = false
            )
        }
    }

    fun requestSubmit() {
        val state = _uiState.value
        val unanswered = state.questions.count { !state.selectedAnswers.containsKey(it.id) }
        if (unanswered > 0 && !state.showUnansweredWarning) {
            _uiState.update { it.copy(showUnansweredWarning = true) }
        } else {
            finalizeExam()
        }
    }

    fun jumpToFirstUnanswered() {
        val state = _uiState.value
        val idx = state.questions.indexOfFirst { !state.selectedAnswers.containsKey(it.id) }
        if (idx >= 0) {
            _uiState.update { it.copy(currentIndex = idx, showUnansweredWarning = false) }
        }
    }

    fun finalizeExam() {
        timerJob?.cancel()
        val state = _uiState.value
        val score = state.questions.count { q -> state.selectedAnswers[q.id] == q.correctAnswer }
        val newAttempt = AttemptSummary(
            id = System.currentTimeMillis(),
            score = score,
            total = state.questions.size,
            elapsedSeconds = state.elapsedSeconds
        )
        val updatedAttempts = (listOf(newAttempt) + state.recentAttempts).take(6)
        saveAttempts(updatedAttempts)
        _uiState.update {
            it.copy(
                phase = ExamPhase.RESULTS,
                showUnansweredWarning = false,
                recentAttempts = updatedAttempts
            )
        }
    }

    fun evaluateResults(): List<EvaluatedQuestion> {
        val state = _uiState.value
        return state.questions.mapIndexed { index, question ->
            val selected = state.selectedAnswers[question.id]
            EvaluatedQuestion(
                orderNumber = index + 1,
                question = question,
                selectedOption = selected,
                isCorrect = selected == question.correctAnswer
            )
        }
    }

    private fun saveAttempts(attempts: List<AttemptSummary>) {
        val serialized = attempts.joinToString(";") { "${it.id},${it.score},${it.total},${it.elapsedSeconds}" }
        prefs.edit().putString("attempts", serialized).apply()
    }

    private fun loadAttempts(): List<AttemptSummary> {
        val raw = prefs.getString("attempts", null) ?: return emptyList()
        if (raw.isBlank()) return emptyList()
        return raw.split(";").mapNotNull { entry ->
            val parts = entry.split(",")
            if (parts.size == 4) {
                val id = parts[0].toLongOrNull() ?: return@mapNotNull null
                val score = parts[1].toIntOrNull() ?: return@mapNotNull null
                val total = parts[2].toIntOrNull() ?: return@mapNotNull null
                val secs = parts[3].toIntOrNull() ?: return@mapNotNull null
                AttemptSummary(id = id, score = score, total = total, elapsedSeconds = secs)
            } else null
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
