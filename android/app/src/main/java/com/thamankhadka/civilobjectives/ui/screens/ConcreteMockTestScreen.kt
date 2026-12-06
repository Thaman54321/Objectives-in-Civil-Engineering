package com.thamankhadka.civilobjectives.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.thamankhadka.civilobjectives.data.ConcreteQuestionsRepository
import com.thamankhadka.civilobjectives.model.EvaluatedQuestion
import com.thamankhadka.civilobjectives.model.ExamPhase
import com.thamankhadka.civilobjectives.model.OptionKey
import com.thamankhadka.civilobjectives.ui.theme.AmberNotice
import com.thamankhadka.civilobjectives.ui.theme.AmberSurface
import com.thamankhadka.civilobjectives.ui.theme.BluePrimary
import com.thamankhadka.civilobjectives.ui.theme.BlueSurfaceTint
import com.thamankhadka.civilobjectives.ui.theme.EmeraldCorrect
import com.thamankhadka.civilobjectives.ui.theme.EmeraldSurface
import com.thamankhadka.civilobjectives.ui.theme.RoseSurface
import com.thamankhadka.civilobjectives.ui.theme.RoseWrong
import com.thamankhadka.civilobjectives.ui.theme.SlateMuted
import com.thamankhadka.civilobjectives.ui.theme.SlateOutline
import com.thamankhadka.civilobjectives.ui.theme.SlateText
import com.thamankhadka.civilobjectives.viewmodel.ExamUiState

private fun formatDuration(totalSeconds: Int): String {
    val mins = totalSeconds / 60
    val secs = totalSeconds % 60
    return String.format("%02d:%02d", mins, secs)
}

@Composable
fun ConcreteMockTestScreen(
    uiState: ExamUiState,
    evaluatedResults: List<EvaluatedQuestion>,
    onStartNewTest: () -> Unit,
    onExitToHub: () -> Unit,
    onSelectOption: (Int, OptionKey) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onPrevQuestion: () -> Unit,
    onNextQuestion: () -> Unit,
    onRequestSubmit: () -> Unit,
    onJumpUnanswered: () -> Unit,
    onFinalizeExam: () -> Unit
) {
    when (uiState.phase) {
        ExamPhase.HUB -> ConcreteHubContent(
            uiState = uiState,
            onStartNewTest = onStartNewTest
        )
        ExamPhase.ACTIVE -> ConcreteActiveExamContent(
            uiState = uiState,
            onExitToHub = onExitToHub,
            onSelectOption = onSelectOption,
            onGoToQuestion = onGoToQuestion,
            onPrevQuestion = onPrevQuestion,
            onNextQuestion = onNextQuestion,
            onRequestSubmit = onRequestSubmit,
            onJumpUnanswered = onJumpUnanswered,
            onFinalizeExam = onFinalizeExam
        )
        ExamPhase.RESULTS -> ConcreteResultsContent(
            uiState = uiState,
            evaluated = evaluatedResults,
            onStartNewTest = onStartNewTest,
            onBackToHub = onExitToHub
        )
    }
}

@Composable
private fun ConcreteHubContent(
    uiState: ExamUiState,
    onStartNewTest: () -> Unit
) {
    val bestScore = uiState.recentAttempts.maxOfOrNull { it.score }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SlateOutline)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Concrete Technology · 50 Question Bank",
                        style = MaterialTheme.typography.labelMedium,
                        color = BluePrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Concrete Technology Objective Mock Test",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SlateText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Each mock exam randomly shuffles 10 questions from the 50-question Concrete Technology bank. After submitting, view your obtained score and the exact correct answer for every wrong response.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateMuted
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = SlateOutline)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Questions / Test", style = MaterialTheme.typography.labelMedium, color = SlateMuted)
                            Text("10", style = MaterialTheme.typography.titleLarge, color = SlateText)
                        }
                        Column {
                            Text("Total Bank", style = MaterialTheme.typography.labelMedium, color = SlateMuted)
                            Text("${ConcreteQuestionsRepository.allQuestions.size}", style = MaterialTheme.typography.titleLarge, color = SlateText)
                        }
                        Column {
                            Text("Best Score", style = MaterialTheme.typography.labelMedium, color = SlateMuted)
                            Text(
                                text = if (bestScore != null) "$bestScore/10" else "—",
                                style = MaterialTheme.typography.titleLarge,
                                color = BluePrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                    Button(
                        onClick = onStartNewTest,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                    ) {
                        Icon(Icons.Rounded.Shuffle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Start 10-Question Mock Test", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SlateOutline)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Syllabus Coverage (50 Questions)",
                        style = MaterialTheme.typography.titleMedium,
                        color = SlateText
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    val topics = listOf(
                        "01. Cement & Hydration" to "10 Questions",
                        "02. Aggregates & Water" to "10 Questions",
                        "03. Fresh Concrete & Workability" to "10 Questions",
                        "04. Hardened Concrete & Durability" to "20 Questions"
                    )
                    topics.forEachIndexed { idx, (name, count) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(name, style = MaterialTheme.typography.bodyMedium, color = SlateText)
                            Text(count, style = MaterialTheme.typography.labelMedium, color = SlateMuted)
                        }
                        if (idx < topics.lastIndex) {
                            HorizontalDivider(color = SlateOutline.copy(alpha = 0.6f))
                        }
                    }
                }
            }
        }

        if (uiState.recentAttempts.isNotEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SlateOutline)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Recent Mock Attempts",
                            style = MaterialTheme.typography.titleMedium,
                            color = SlateText
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        uiState.recentAttempts.forEachIndexed { idx, attempt ->
                            val pct = (attempt.score * 100) / attempt.total
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "Attempt #${uiState.recentAttempts.size - idx}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateText,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        text = "Time ${formatDuration(attempt.elapsedSeconds)}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SlateMuted
                                    )
                                }
                                Text(
                                    text = "${attempt.score}/${attempt.total} ($pct%)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = BluePrimary
                                )
                            }
                            if (idx < uiState.recentAttempts.lastIndex) {
                                HorizontalDivider(color = SlateOutline.copy(alpha = 0.6f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConcreteActiveExamContent(
    uiState: ExamUiState,
    onExitToHub: () -> Unit,
    onSelectOption: (Int, OptionKey) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onPrevQuestion: () -> Unit,
    onNextQuestion: () -> Unit,
    onRequestSubmit: () -> Unit,
    onJumpUnanswered: () -> Unit,
    onFinalizeExam: () -> Unit
) {
    val activeQuestion = uiState.questions.getOrNull(uiState.currentIndex) ?: return
    val selectedOption = uiState.selectedAnswers[activeQuestion.id]
    val answeredCount = uiState.questions.count { uiState.selectedAnswers.containsKey(it.id) }
    val unansweredCount = uiState.questions.size - answeredCount

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Exam Status + 1..10 Quick Jump
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SlateOutline)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(onClick = onExitToHub) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Exit")
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Answered $answeredCount/${uiState.questions.size}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SlateMuted
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Icon(
                                    imageVector = Icons.Rounded.Schedule,
                                    contentDescription = null,
                                    tint = BluePrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = formatDuration(uiState.elapsedSeconds),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = BluePrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        LinearProgressIndicator(
                            progress = { (uiState.currentIndex + 1f) / uiState.questions.size.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = BluePrimary,
                            trackColor = SlateOutline
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // 2 rows of 5 question jump chips
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(0..4, 5..9).forEach { range ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    range.forEach { idx ->
                                        val q = uiState.questions.getOrNull(idx)
                                        val isCurrent = idx == uiState.currentIndex
                                        val isAnswered = q != null && uiState.selectedAnswers.containsKey(q.id)
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(38.dp)
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(
                                                    when {
                                                        isCurrent -> BluePrimary
                                                        isAnswered -> BlueSurfaceTint
                                                        else -> Color(0xFFF8FAFC)
                                                    }
                                                )
                                                .clickable { onGoToQuestion(idx) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "${idx + 1}",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = when {
                                                    isCurrent -> Color.White
                                                    isAnswered -> BluePrimary
                                                    else -> SlateMuted
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Active Question Card
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SlateOutline)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "${activeQuestion.topic} · Question ${uiState.currentIndex + 1} of ${uiState.questions.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = BluePrimary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = activeQuestion.question,
                            style = MaterialTheme.typography.titleLarge,
                            color = SlateText
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            OptionKey.entries.forEach { key ->
                                val isSelected = selectedOption == key
                                Card(
                                    onClick = { onSelectOption(activeQuestion.id, key) },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (isSelected) BlueSurfaceTint else Color.White
                                    ),
                                    border = BorderStroke(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) BluePrimary else SlateOutline
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(if (isSelected) BluePrimary else Color(0xFFF1F5F9)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = key.name,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isSelected) Color.White else SlateText
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(
                                            text = activeQuestion.options[key].orEmpty(),
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = SlateText,
                                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (uiState.showUnansweredWarning) {
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = AmberSurface),
                        border = BorderStroke(1.dp, AmberNotice.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "You have $unansweredCount unanswered question(s).",
                                style = MaterialTheme.typography.bodyMedium,
                                color = AmberNotice,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedButton(
                                    onClick = onJumpUnanswered,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text("Review Unanswered", color = AmberNotice)
                                }
                                Button(
                                    onClick = onFinalizeExam,
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                                ) {
                                    Text("Submit Anyway")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Bottom Exam Navigation Bar
        HorizontalDivider(color = SlateOutline)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = onPrevQuestion,
                enabled = uiState.currentIndex > 0,
                modifier = Modifier.height(48.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Previous")
            }

            if (uiState.currentIndex < uiState.questions.lastIndex) {
                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier.height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                ) {
                    Text("Next")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            } else {
                Button(
                    onClick = onRequestSubmit,
                    modifier = Modifier.height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Submit Mock Test", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun ConcreteResultsContent(
    uiState: ExamUiState,
    evaluated: List<EvaluatedQuestion>,
    onStartNewTest: () -> Unit,
    onBackToHub: () -> Unit
) {
    val correctCount = evaluated.count { it.isCorrect }
    val wrongList = evaluated.filter { !it.isCorrect }
    val percentage = if (evaluated.isNotEmpty()) (correctCount * 100) / evaluated.size else 0
    var showAllQuestions by remember(evaluated) { mutableStateOf(wrongList.isEmpty()) }

    val displayList = if (showAllQuestions) evaluated else wrongList

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SlateOutline)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.WorkspacePremium,
                            contentDescription = null,
                            tint = BluePrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Concrete Technology Mock Test Result",
                            style = MaterialTheme.typography.labelMedium,
                            color = BluePrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "You scored $correctCount out of ${evaluated.size} ($percentage%)",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SlateText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Time taken: ${formatDuration(uiState.elapsedSeconds)} · Wrong / Missed: ${wrongList.size}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateMuted
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = onStartNewTest,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("New Shuffled Test (10 Questions)", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = onBackToHub,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Back to Concrete Overview", color = SlateText)
                    }
                }
            }
        }

        // Toggle Wrong Only vs All 10
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { showAllQuestions = false },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, if (!showAllQuestions) BluePrimary else SlateOutline),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (!showAllQuestions) BlueSurfaceTint else Color.White
                    )
                ) {
                    Text(
                        text = "Wrong (${wrongList.size})",
                        color = if (!showAllQuestions) BluePrimary else SlateMuted,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                OutlinedButton(
                    onClick = { showAllQuestions = true },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, if (showAllQuestions) BluePrimary else SlateOutline),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (showAllQuestions) BlueSurfaceTint else Color.White
                    )
                ) {
                    Text(
                        text = "All ${evaluated.size} Questions",
                        color = if (showAllQuestions) BluePrimary else SlateMuted,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        if (displayList.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = EmeraldSurface),
                    border = BorderStroke(1.dp, EmeraldCorrect.copy(alpha = 0.3f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = EmeraldCorrect,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Perfect Score! Zero wrong answers.",
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldCorrect
                        )
                    }
                }
            }
        } else {
            items(displayList, key = { it.question.id }) { item ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SlateOutline)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Test Q${item.orderNumber} · Bank #${item.question.id}",
                                style = MaterialTheme.typography.labelMedium,
                                color = SlateMuted
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (item.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                                    contentDescription = null,
                                    tint = if (item.isCorrect) EmeraldCorrect else RoseWrong,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (item.isCorrect) "Correct" else if (item.selectedOption != null) "Wrong Answer" else "Unanswered",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (item.isCorrect) EmeraldCorrect else RoseWrong,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = item.question.question,
                            style = MaterialTheme.typography.titleMedium,
                            color = SlateText
                        )

                        if (!item.isCorrect) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(RoseSurface)
                                    .padding(12.dp)
                            ) {
                                Column {
                                    Text(
                                        text = "Your Answer",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = RoseWrong
                                    )
                                    Text(
                                        text = if (item.selectedOption != null) {
                                            "${item.selectedOption.name}. ${item.question.options[item.selectedOption]}"
                                        } else {
                                            "No option selected"
                                        },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateText,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(EmeraldSurface)
                                .padding(12.dp)
                        ) {
                            Column {
                                Text(
                                    text = "Correct Answer",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = EmeraldCorrect
                                )
                                Text(
                                    text = "${item.question.correctAnswer.name}. ${item.question.options[item.question.correctAnswer]}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SlateText,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
