package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface VaultDao {
    @Query("SELECT * FROM chapter_progress")
    fun observeAllChapterProgress(): Flow<List<ChapterProgressEntity>>

    @Query("SELECT * FROM chapter_progress")
    suspend fun getAllChapterProgressOnce(): List<ChapterProgressEntity>

    @Query("SELECT * FROM chapter_progress WHERE chapterId = :chapterId LIMIT 1")
    suspend fun getChapterProgress(chapterId: String): ChapterProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChapterProgress(entity: ChapterProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllChapterProgress(entities: List<ChapterProgressEntity>)

    @Query("DELETE FROM chapter_progress")
    suspend fun clearAllChapterProgress()

    @Query("SELECT * FROM mcq_attempts")
    fun observeAllMcqAttempts(): Flow<List<McqAttemptEntity>>

    @Query("SELECT * FROM mcq_attempts")
    suspend fun getAllMcqAttemptsOnce(): List<McqAttemptEntity>

    @Query("SELECT * FROM mcq_attempts WHERE questionId = :questionId LIMIT 1")
    suspend fun getMcqAttempt(questionId: String): McqAttemptEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMcqAttempt(entity: McqAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllMcqAttempts(entities: List<McqAttemptEntity>)

    @Query("DELETE FROM mcq_attempts WHERE questionId = :questionId")
    suspend fun deleteMcqAttempt(questionId: String)

    @Query("DELETE FROM mcq_attempts WHERE chapterId = :chapterId")
    suspend fun deleteMcqAttemptsForChapter(chapterId: String)

    @Query("DELETE FROM mcq_attempts")
    suspend fun clearAllMcqAttempts()

    @Transaction
    suspend fun replaceAllFromBackup(
        chapters: List<ChapterProgressEntity>,
        attempts: List<McqAttemptEntity>
    ) {
        clearAllChapterProgress()
        clearAllMcqAttempts()
        if (chapters.isNotEmpty()) upsertAllChapterProgress(chapters)
        if (attempts.isNotEmpty()) upsertAllMcqAttempts(attempts)
    }
}
