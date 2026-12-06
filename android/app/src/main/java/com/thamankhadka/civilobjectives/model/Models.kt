package com.thamankhadka.civilobjectives.model

enum class OptionKey {
    A, B, C, D
}

data class ObjectiveQuestion(
    val id: Int,
    val topic: String,
    val question: String,
    val options: Map<OptionKey, String>,
    val correctAnswer: OptionKey
)

data class CivilQuote(
    val id: Int,
    val text: String,
    val author: String,
    val role: String
)

data class CivilSubject(
    val id: String,
    val title: String,
    val shortTitle: String,
    val description: String,
    val totalQuestions: Int,
    val examQuestionsCount: Int,
    val isAvailable: Boolean,
    val topics: List<String>
)

data class AttemptSummary(
    val id: Long,
    val score: Int,
    val total: Int,
    val elapsedSeconds: Int
)

data class EvaluatedQuestion(
    val orderNumber: Int,
    val question: ObjectiveQuestion,
    val selectedOption: OptionKey?,
    val isCorrect: Boolean
)

enum class ExamPhase {
    HUB,
    ACTIVE,
    RESULTS
}
