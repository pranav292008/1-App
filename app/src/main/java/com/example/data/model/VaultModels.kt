package com.example.data.model

enum class SubjectKey(val key: String) {
    PHYSICS("physics"),
    CHEMISTRY("chemistry"),
    MATHEMATICS("mathematics");

    companion object {
        fun fromKey(value: String): SubjectKey =
            entries.firstOrNull { it.key == value } ?: PHYSICS
    }
}

enum class PracticeMode(val key: String) {
    MCQ("mcq"),
    BOOKLET("pdf");

    companion object {
        fun fromKey(value: String): PracticeMode =
            entries.firstOrNull { it.key == value } ?: MCQ
    }
}

enum class SolutionMode(val key: String) {
    DETAILED("detailed"),
    CONCISE("concise"),
    HIDDEN("hidden");

    companion object {
        fun fromKey(value: String): SolutionMode =
            entries.firstOrNull { it.key == value } ?: DETAILED
    }
}

enum class SubjectStatusFilter(val label: String) {
    ALL("All"),
    SAVED("Saved"),
    PENDING("Pending")
}

data class SubjectMeta(
    val subject: SubjectKey,
    val name: String,
    val phase: String,
    val tagline: String,
    val bufferNote: String,
    val units: List<String>
)

data class DetailedSolution(
    val formula: String,
    val markingScheme: String,
    val steps: List<String>
)

data class RawPyqSeed(
    val id: String,
    val year: Int,
    val session: String,
    val marks: Int,
    val repeat: Boolean = false,
    val q: String,
    val a: String
)

data class PyqItem(
    val id: String,
    val qNum: Int,
    val year: Int,
    val session: String,
    val marks: Int,
    val repeat: Boolean,
    val question: String,
    val answer: String,
    val options: List<String>,
    val correctIndex: Int,
    val detailed: DetailedSolution
)

data class ChapterSeed(
    val id: String,
    val subject: SubjectKey,
    val num: Int,
    val unit: String,
    val date: String,
    val title: String,
    val task: String,
    val formulas: List<String>,
    val corePyqs: List<RawPyqSeed>
)

data class ChapterData(
    val id: String,
    val subject: SubjectKey,
    val num: Int,
    val unit: String,
    val date: String,
    val title: String,
    val task: String,
    val formulas: List<String>,
    val pyqs: List<PyqItem>
)

data class McqAttemptState(
    val tries: Int = 0,
    val wrongIndices: List<Int> = emptyList(),
    val solved: Boolean = false,
    val unlocked: Boolean = false
)

data class ChapterProgress(
    val chapterId: String,
    val isSaved: Boolean = false,
    val isCompleted: Boolean = false,
    val notes: String = "",
    val updatedAt: Long = 0L
)
