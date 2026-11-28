package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chapter_progress")
data class ChapterProgressEntity(
    @PrimaryKey val chapterId: String,
    val isSaved: Boolean = false,
    val isCompleted: Boolean = false,
    val notes: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mcq_attempts")
data class McqAttemptEntity(
    @PrimaryKey val questionId: String,
    val chapterId: String,
    val tries: Int = 0,
    val wrongIndicesCsv: String = "",
    val solved: Boolean = false,
    val unlocked: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)
