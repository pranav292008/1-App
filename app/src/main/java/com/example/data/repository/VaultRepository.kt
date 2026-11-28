package com.example.data.repository

import com.example.data.catalog.ChaptersCatalog
import com.example.data.local.ChapterProgressEntity
import com.example.data.local.McqAttemptEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.UserPrefs
import com.example.data.local.VaultDao
import com.example.data.model.ChapterProgress
import com.example.data.model.McqAttemptState
import com.example.data.model.PracticeMode
import com.example.data.model.SolutionMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class VaultRepository(
    private val dao: VaultDao,
    private val prefsManager: PreferencesManager
) {
    val prefsFlow: Flow<UserPrefs> = prefsManager.prefsFlow

    val chapterProgressMapFlow: Flow<Map<String, ChapterProgress>> =
        dao.observeAllChapterProgress().map { rows ->
            rows.associate { row ->
                row.chapterId to ChapterProgress(
                    chapterId = row.chapterId,
                    isSaved = row.isSaved,
                    isCompleted = row.isCompleted,
                    notes = row.notes,
                    updatedAt = row.updatedAt
                )
            }
        }

    val mcqAttemptsMapFlow: Flow<Map<String, McqAttemptState>> =
        dao.observeAllMcqAttempts().map { rows ->
            rows.associate { row ->
                row.questionId to McqAttemptState(
                    tries = row.tries,
                    wrongIndices = row.wrongIndicesCsv
                        .split(",")
                        .mapNotNull { it.trim().toIntOrNull() },
                    solved = row.solved,
                    unlocked = row.unlocked
                )
            }
        }

    suspend fun toggleSaveChapter(chapterId: String): Boolean {
        val existing = dao.getChapterProgress(chapterId)
        val newSaved = !(existing?.isSaved ?: false)
        dao.upsertChapterProgress(
            ChapterProgressEntity(
                chapterId = chapterId,
                isSaved = newSaved,
                isCompleted = existing?.isCompleted ?: false,
                notes = existing?.notes ?: "",
                updatedAt = System.currentTimeMillis()
            )
        )
        return newSaved
    }

    suspend fun toggleCompleteChapter(chapterId: String): Boolean {
        val existing = dao.getChapterProgress(chapterId)
        val newDone = !(existing?.isCompleted ?: false)
        dao.upsertChapterProgress(
            ChapterProgressEntity(
                chapterId = chapterId,
                isSaved = existing?.isSaved ?: false,
                isCompleted = newDone,
                notes = existing?.notes ?: "",
                updatedAt = System.currentTimeMillis()
            )
        )
        return newDone
    }

    suspend fun updateChapterNotes(chapterId: String, notes: String) {
        val existing = dao.getChapterProgress(chapterId)
        dao.upsertChapterProgress(
            ChapterProgressEntity(
                chapterId = chapterId,
                isSaved = existing?.isSaved ?: false,
                isCompleted = existing?.isCompleted ?: false,
                notes = notes,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun recordMcqSelection(
        chapterId: String,
        questionId: String,
        optionIdx: Int,
        correctIdx: Int
    ): McqAttemptState {
        val existing = dao.getMcqAttempt(questionId)
        val currentWrong = existing?.wrongIndicesCsv
            ?.split(",")
            ?.mapNotNull { it.trim().toIntOrNull() }
            ?.toMutableList() ?: mutableListOf()
        val currentTries = existing?.tries ?: 0
        val alreadyUnlocked = existing?.unlocked ?: false

        if (alreadyUnlocked || currentWrong.contains(optionIdx)) {
            return McqAttemptState(
                tries = currentTries,
                wrongIndices = currentWrong,
                solved = existing?.solved ?: false,
                unlocked = alreadyUnlocked
            )
        }

        val newTries = currentTries + 1
        val isCorrect = optionIdx == correctIdx
        val newSolved: Boolean
        val newUnlocked: Boolean
        if (isCorrect) {
            newSolved = true
            newUnlocked = true
        } else {
            currentWrong.add(optionIdx)
            newSolved = false
            newUnlocked = newTries >= 2
        }

        dao.upsertMcqAttempt(
            McqAttemptEntity(
                questionId = questionId,
                chapterId = chapterId,
                tries = newTries,
                wrongIndicesCsv = currentWrong.joinToString(","),
                solved = newSolved,
                unlocked = newUnlocked,
                updatedAt = System.currentTimeMillis()
            )
        )

        return McqAttemptState(
            tries = newTries,
            wrongIndices = currentWrong,
            solved = newSolved,
            unlocked = newUnlocked
        )
    }

    suspend fun resetSingleMcq(questionId: String) {
        dao.deleteMcqAttempt(questionId)
    }

    suspend fun resetChapterMcqs(chapterId: String) {
        dao.deleteMcqAttemptsForChapter(chapterId)
    }

    suspend fun setDarkMode(enabled: Boolean) = prefsManager.setDarkMode(enabled)
    suspend fun setPracticeMode(mode: PracticeMode) = prefsManager.setPracticeMode(mode)
    suspend fun setSolutionMode(mode: SolutionMode) = prefsManager.setSolutionMode(mode)

    /**
     * Generates a JSON backup 100% compatible with the Windows HSC PYQ Vault HTML app.
     */
    suspend fun buildBackupJsonString(): String {
        val chapters = dao.getAllChapterProgressOnce()
        val attempts = dao.getAllMcqAttemptsOnce()

        val savedObj = JSONObject()
        val completedObj = JSONObject()
        val notesObj = JSONObject()
        chapters.forEach { row ->
            if (row.isSaved) savedObj.put(row.chapterId, true)
            if (row.isCompleted) completedObj.put(row.chapterId, true)
            if (row.notes.isNotBlank()) notesObj.put(row.chapterId, row.notes)
        }

        val solvedObj = JSONObject()
        val attemptsObj = JSONObject()
        attempts.forEach { att ->
            if (att.solved) solvedObj.put(att.questionId, true)
            val wrongArr = JSONArray()
            att.wrongIndicesCsv.split(",").mapNotNull { it.trim().toIntOrNull() }
                .forEach { wrongArr.put(it) }
            attemptsObj.put(
                att.questionId,
                JSONObject().apply {
                    put("tries", att.tries)
                    put("wrongIndices", wrongArr)
                    put("solved", att.solved)
                    put("unlocked", att.unlocked)
                }
            )
        }

        val isoFmt = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }

        return JSONObject().apply {
            put("app", "Maharashtra HSC 5-Year PYQ Vault")
            put("exportedAt", isoFmt.format(Date()))
            put("savedChapters", savedObj)
            put("completedChapters", completedObj)
            put("solvedQuestions", solvedObj)
            put("mcqAttempts", attemptsObj)
            put("chapterNotes", notesObj)
        }.toString(2)
    }

    /**
     * Restores a JSON backup exported from either this Android app or the Windows desktop edition.
     */
    suspend fun restoreFromBackupJson(rawJson: String): Result<Int> {
        return runCatching {
            val root = JSONObject(rawJson)
            val savedObj = root.optJSONObject("savedChapters") ?: JSONObject()
            val completedObj = root.optJSONObject("completedChapters") ?: JSONObject()
            val notesObj = root.optJSONObject("chapterNotes") ?: JSONObject()
            val attemptsObj = root.optJSONObject("mcqAttempts") ?: JSONObject()
            val solvedObj = root.optJSONObject("solvedQuestions") ?: JSONObject()

            val allChapterIds = mutableSetOf<String>()
            savedObj.keys().forEach { allChapterIds.add(it) }
            completedObj.keys().forEach { allChapterIds.add(it) }
            notesObj.keys().forEach { allChapterIds.add(it) }

            val now = System.currentTimeMillis()
            val chapterEntities = allChapterIds.map { chId ->
                ChapterProgressEntity(
                    chapterId = chId,
                    isSaved = savedObj.optBoolean(chId, false),
                    isCompleted = completedObj.optBoolean(chId, false),
                    notes = notesObj.optString(chId, ""),
                    updatedAt = now
                )
            }

            val attemptEntities = mutableListOf<McqAttemptEntity>()
            val seenQuestionIds = mutableSetOf<String>()
            attemptsObj.keys().forEach { qId ->
                val obj = attemptsObj.optJSONObject(qId) ?: return@forEach
                val wrongList = mutableListOf<Int>()
                val wrongArr = obj.optJSONArray("wrongIndices")
                if (wrongArr != null) {
                    for (i in 0 until wrongArr.length()) {
                        wrongList.add(wrongArr.optInt(i))
                    }
                }
                seenQuestionIds.add(qId)
                attemptEntities.add(
                    McqAttemptEntity(
                        questionId = qId,
                        chapterId = ChaptersCatalog.chapterIdForQuestion(qId),
                        tries = obj.optInt("tries", 0),
                        wrongIndicesCsv = wrongList.joinToString(","),
                        solved = obj.optBoolean("solved", false),
                        unlocked = obj.optBoolean("unlocked", false),
                        updatedAt = now
                    )
                )
            }

            // Also honor solvedQuestions entries if not already present in mcqAttempts
            solvedObj.keys().forEach { qId ->
                if (solvedObj.optBoolean(qId, false) && !seenQuestionIds.contains(qId)) {
                    attemptEntities.add(
                        McqAttemptEntity(
                            questionId = qId,
                            chapterId = ChaptersCatalog.chapterIdForQuestion(qId),
                            tries = 1,
                            wrongIndicesCsv = "",
                            solved = true,
                            unlocked = true,
                            updatedAt = now
                        )
                    )
                }
            }

            dao.replaceAllFromBackup(chapterEntities, attemptEntities)
            chapterEntities.size + attemptEntities.size
        }
    }
}
