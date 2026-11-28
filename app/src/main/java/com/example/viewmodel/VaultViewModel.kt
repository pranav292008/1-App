package com.example.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.catalog.ChaptersCatalog
import com.example.data.local.PreferencesManager
import com.example.data.local.VaultDatabase
import com.example.data.model.ChapterData
import com.example.data.model.ChapterProgress
import com.example.data.model.McqAttemptState
import com.example.data.model.PracticeMode
import com.example.data.model.PyqItem
import com.example.data.model.SolutionMode
import com.example.data.model.SubjectKey
import com.example.data.model.SubjectStatusFilter
import com.example.data.repository.VaultRepository
import com.example.export.PdfBookletExporter
import com.example.export.WindowsPackageExporter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

enum class BottomTab {
    VAULT,
    SAVED,
    DOWNLOADS
}

sealed interface VaultScreen {
    data class TopLevel(val tab: BottomTab) : VaultScreen
    data class Subject(val subjectKey: SubjectKey) : VaultScreen
    data class Chapter(val chapterId: String) : VaultScreen
}

sealed interface PendingExportRequest {
    val suggestedFileName: String

    data class ChapterPdf(val chapterId: String, override val suggestedFileName: String) : PendingExportRequest
    data class SubjectPdf(val subjectKey: SubjectKey, override val suggestedFileName: String) : PendingExportRequest
    data class WindowsZip(val includeProgress: Boolean, override val suggestedFileName: String) : PendingExportRequest
    data class WindowsHtml(val includeProgress: Boolean, override val suggestedFileName: String) : PendingExportRequest
    data class BackupJson(override val suggestedFileName: String) : PendingExportRequest
}

data class SearchHit(
    val chapter: ChapterData,
    val matchedPyq: PyqItem? = null
)

private data class NavFilterState(
    val screen: VaultScreen = VaultScreen.TopLevel(BottomTab.VAULT),
    val unitFilter: String = "All",
    val statusFilter: SubjectStatusFilter = SubjectStatusFilter.ALL,
    val yearFilter: Int? = null,
    val markFilter: Int? = null,
    val searchOpen: Boolean = false,
    val searchQuery: String = "",
    val includeProgressInWindowsExport: Boolean = true,
    val isExporting: Boolean = false,
    val autoSavePulse: Boolean = false
)

data class VaultUiState(
    val screen: VaultScreen = VaultScreen.TopLevel(BottomTab.VAULT),
    val darkMode: Boolean? = null,
    val practiceMode: PracticeMode = PracticeMode.MCQ,
    val solutionMode: SolutionMode = SolutionMode.DETAILED,
    val chapterProgress: Map<String, ChapterProgress> = emptyMap(),
    val mcqAttempts: Map<String, McqAttemptState> = emptyMap(),
    val unitFilter: String = "All",
    val statusFilter: SubjectStatusFilter = SubjectStatusFilter.ALL,
    val yearFilter: Int? = null,
    val markFilter: Int? = null,
    val searchOpen: Boolean = false,
    val searchQuery: String = "",
    val includeProgressInWindowsExport: Boolean = true,
    val isExporting: Boolean = false,
    val autoSavePulse: Boolean = false
) {
    val savedChapterIds: Set<String>
        get() = chapterProgress.filterValues { it.isSaved }.keys

    val completedChapterIds: Set<String>
        get() = chapterProgress.filterValues { it.isCompleted }.keys

    val solvedQuestionCount: Int
        get() = mcqAttempts.values.count { it.solved }

    val chaptersWithNotesCount: Int
        get() = chapterProgress.values.count { it.notes.isNotBlank() }

    val savedChapters: List<ChapterData>
        get() = ChaptersCatalog.allChapters.filter { savedChapterIds.contains(it.id) }
}

sealed interface VaultEvent {
    data class Snackbar(val message: String) : VaultEvent
    data class ShareFile(val file: File, val mimeType: String, val chooserTitle: String) : VaultEvent
}

class VaultViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = VaultRepository(
        dao = VaultDatabase.getInstance(application).vaultDao(),
        prefsManager = PreferencesManager(application)
    )

    private val navFilterState = MutableStateFlow(NavFilterState())

    private val _events = MutableSharedFlow<VaultEvent>()
    val events = _events.asSharedFlow()

    val uiState: StateFlow<VaultUiState> = combine(
        navFilterState,
        repository.prefsFlow,
        repository.chapterProgressMapFlow,
        repository.mcqAttemptsMapFlow
    ) { nav, prefs, progressMap, attemptsMap ->
        VaultUiState(
            screen = nav.screen,
            darkMode = prefs.darkMode,
            practiceMode = prefs.practiceMode,
            solutionMode = prefs.solutionMode,
            chapterProgress = progressMap,
            mcqAttempts = attemptsMap,
            unitFilter = nav.unitFilter,
            statusFilter = nav.statusFilter,
            yearFilter = nav.yearFilter,
            markFilter = nav.markFilter,
            searchOpen = nav.searchOpen,
            searchQuery = nav.searchQuery,
            includeProgressInWindowsExport = nav.includeProgressInWindowsExport,
            isExporting = nav.isExporting,
            autoSavePulse = nav.autoSavePulse
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = VaultUiState()
    )

    fun selectTab(tab: BottomTab) {
        navFilterState.update { it.copy(screen = VaultScreen.TopLevel(tab)) }
    }

    fun openSubject(subjectKey: SubjectKey) {
        navFilterState.update {
            it.copy(
                screen = VaultScreen.Subject(subjectKey),
                unitFilter = "All",
                statusFilter = SubjectStatusFilter.ALL
            )
        }
    }

    fun openChapter(chapterId: String) {
        navFilterState.update {
            it.copy(
                screen = VaultScreen.Chapter(chapterId),
                yearFilter = null,
                markFilter = null,
                searchOpen = false
            )
        }
    }

    fun navigateBack() {
        val current = navFilterState.value.screen
        when (current) {
            is VaultScreen.Chapter -> {
                val subject = ChaptersCatalog.chapterById[current.chapterId]?.subject ?: SubjectKey.PHYSICS
                navFilterState.update { it.copy(screen = VaultScreen.Subject(subject)) }
            }
            is VaultScreen.Subject -> {
                navFilterState.update { it.copy(screen = VaultScreen.TopLevel(BottomTab.VAULT)) }
            }
            is VaultScreen.TopLevel -> {
                if (current.tab != BottomTab.VAULT) {
                    navFilterState.update { it.copy(screen = VaultScreen.TopLevel(BottomTab.VAULT)) }
                }
            }
        }
    }

    fun setUnitFilter(unit: String) {
        navFilterState.update { it.copy(unitFilter = unit) }
    }

    fun setStatusFilter(filter: SubjectStatusFilter) {
        navFilterState.update { it.copy(statusFilter = filter) }
    }

    fun setYearFilter(year: Int?) {
        navFilterState.update { it.copy(yearFilter = year) }
    }

    fun setMarkFilter(marks: Int?) {
        navFilterState.update { it.copy(markFilter = marks) }
    }

    fun setSearchOpen(open: Boolean) {
        navFilterState.update { it.copy(searchOpen = open, searchQuery = if (!open) "" else it.searchQuery) }
    }

    fun updateSearchQuery(query: String) {
        navFilterState.update { it.copy(searchQuery = query) }
    }

    fun setIncludeProgressInWindowsExport(include: Boolean) {
        navFilterState.update { it.copy(includeProgressInWindowsExport = include) }
    }

    fun toggleDarkMode(currentDark: Boolean) {
        viewModelScope.launch {
            repository.setDarkMode(!currentDark)
        }
    }

    fun setPracticeMode(mode: PracticeMode) {
        viewModelScope.launch { repository.setPracticeMode(mode) }
    }

    fun setSolutionMode(mode: SolutionMode) {
        viewModelScope.launch { repository.setSolutionMode(mode) }
    }

    fun toggleSaveChapter(chapterId: String) {
        viewModelScope.launch {
            val saved = repository.toggleSaveChapter(chapterId)
            pulseAutoSave()
            _events.emit(
                VaultEvent.Snackbar(
                    if (saved) "Chapter pinned to Saved permanently" else "Removed from Saved Chapters"
                )
            )
        }
    }

    fun toggleCompleteChapter(chapterId: String) {
        viewModelScope.launch {
            val done = repository.toggleCompleteChapter(chapterId)
            pulseAutoSave()
            _events.emit(
                VaultEvent.Snackbar(
                    if (done) "Chapter marked Completed" else "Chapter marked Pending"
                )
            )
        }
    }

    fun updateChapterNotes(chapterId: String, notes: String) {
        viewModelScope.launch {
            repository.updateChapterNotes(chapterId, notes)
            pulseAutoSave()
        }
    }

    fun selectMcqOption(chapterId: String, questionId: String, optionIdx: Int, correctIdx: Int) {
        viewModelScope.launch {
            val result = repository.recordMcqSelection(chapterId, questionId, optionIdx, correctIdx)
            pulseAutoSave()
            val msg = when {
                result.solved -> "Correct on Attempt ${result.tries}! Detailed Board Solution unlocked"
                result.unlocked -> "2/2 attempts used — Correct answer & Board Solution revealed"
                else -> "Wrong option — 1 attempt remaining, try again!"
            }
            _events.emit(VaultEvent.Snackbar(msg))
        }
    }

    fun resetSingleMcq(questionId: String) {
        viewModelScope.launch {
            repository.resetSingleMcq(questionId)
            pulseAutoSave()
        }
    }

    fun resetChapterMcqs(chapterId: String) {
        viewModelScope.launch {
            repository.resetChapterMcqs(chapterId)
            pulseAutoSave()
            _events.emit(VaultEvent.Snackbar("All 30 MCQs reset for fresh practice"))
        }
    }

    fun searchCatalog(query: String): List<SearchHit> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()
        val hits = mutableListOf<SearchHit>()
        ChaptersCatalog.allChapters.forEach { ch ->
            if (
                ch.title.lowercase().contains(q) ||
                ch.unit.lowercase().contains(q) ||
                ch.task.lowercase().contains(q) ||
                ch.formulas.any { it.lowercase().contains(q) }
            ) {
                hits.add(SearchHit(chapter = ch))
            }
        }
        ChaptersCatalog.allChapters.forEach { ch ->
            ch.pyqs.take(8).forEach { pyq ->
                if (pyq.question.lowercase().contains(q) || pyq.answer.lowercase().contains(q)) {
                    hits.add(SearchHit(chapter = ch, matchedPyq = pyq))
                }
            }
        }
        return hits.take(18)
    }

    fun performSafExport(request: PendingExportRequest, uri: Uri) {
        viewModelScope.launch {
            navFilterState.update { it.copy(isExporting = true) }
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val resolver = getApplication<Application>().contentResolver
                    resolver.openOutputStream(uri)?.use { out ->
                        when (request) {
                            is PendingExportRequest.ChapterPdf -> {
                                val chapter = ChaptersCatalog.chapterById.getValue(request.chapterId)
                                PdfBookletExporter.writeChapterPdf(
                                    chapter = chapter,
                                    solutionMode = uiState.value.solutionMode,
                                    outputStream = out
                                )
                            }
                            is PendingExportRequest.SubjectPdf -> {
                                PdfBookletExporter.writeFullSubjectPdf(
                                    subject = request.subjectKey,
                                    outputStream = out
                                )
                            }
                            is PendingExportRequest.WindowsZip -> {
                                val backupJson = if (request.includeProgress) repository.buildBackupJsonString() else null
                                WindowsPackageExporter.writeWindowsZipPackage(
                                    outputStream = out,
                                    progressBackupJson = backupJson,
                                    includeProgress = request.includeProgress
                                )
                            }
                            is PendingExportRequest.WindowsHtml -> {
                                val backupJson = if (request.includeProgress) repository.buildBackupJsonString() else null
                                WindowsPackageExporter.writeStandaloneWindowsHtml(
                                    outputStream = out,
                                    progressBackupJson = backupJson,
                                    includeProgress = request.includeProgress
                                )
                            }
                            is PendingExportRequest.BackupJson -> {
                                val json = repository.buildBackupJsonString()
                                out.write(json.toByteArray(Charsets.UTF_8))
                            }
                        }
                    } ?: error("Unable to open destination file")
                }
            }
            navFilterState.update { it.copy(isExporting = false) }
            result.fold(
                onSuccess = {
                    val label = when (request) {
                        is PendingExportRequest.ChapterPdf -> "5-Year Chapter PDF saved!"
                        is PendingExportRequest.SubjectPdf -> "Full Subject PDF Booklet saved!"
                        is PendingExportRequest.WindowsZip -> "Windows Desktop Package (.zip) saved!"
                        is PendingExportRequest.WindowsHtml -> "Standalone Windows App (.html) saved!"
                        is PendingExportRequest.BackupJson -> "Progress Backup (.json) saved!"
                    }
                    _events.emit(VaultEvent.Snackbar(label))
                },
                onFailure = { err ->
                    _events.emit(VaultEvent.Snackbar("Export failed: ${err.message ?: "Unknown error"}"))
                }
            )
        }
    }

    fun prepareAndShare(request: PendingExportRequest) {
        viewModelScope.launch {
            navFilterState.update { it.copy(isExporting = true) }
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val exportDir = File(getApplication<Application>().cacheDir, "exports").apply { mkdirs() }
                    val file = File(exportDir, request.suggestedFileName)
                    file.outputStream().use { out ->
                        when (request) {
                            is PendingExportRequest.ChapterPdf -> {
                                val ch = ChaptersCatalog.chapterById.getValue(request.chapterId)
                                PdfBookletExporter.writeChapterPdf(ch, uiState.value.solutionMode, out)
                            }
                            is PendingExportRequest.SubjectPdf -> {
                                PdfBookletExporter.writeFullSubjectPdf(request.subjectKey, out)
                            }
                            is PendingExportRequest.WindowsZip -> {
                                val json = if (request.includeProgress) repository.buildBackupJsonString() else null
                                WindowsPackageExporter.writeWindowsZipPackage(out, json, request.includeProgress)
                            }
                            is PendingExportRequest.WindowsHtml -> {
                                val json = if (request.includeProgress) repository.buildBackupJsonString() else null
                                WindowsPackageExporter.writeStandaloneWindowsHtml(out, json, request.includeProgress)
                            }
                            is PendingExportRequest.BackupJson -> {
                                out.write(repository.buildBackupJsonString().toByteArray(Charsets.UTF_8))
                            }
                        }
                    }
                    val mime = when (request) {
                        is PendingExportRequest.ChapterPdf, is PendingExportRequest.SubjectPdf -> "application/pdf"
                        is PendingExportRequest.WindowsZip -> "application/zip"
                        is PendingExportRequest.WindowsHtml -> "text/html"
                        is PendingExportRequest.BackupJson -> "application/json"
                    }
                    val title = when (request) {
                        is PendingExportRequest.WindowsZip -> "Send Windows Desktop Package to PC"
                        is PendingExportRequest.WindowsHtml -> "Send Standalone Windows App to PC"
                        is PendingExportRequest.BackupJson -> "Share Progress Sync Backup"
                        else -> "Share 5-Year PYQ PDF Booklet"
                    }
                    Triple(file, mime, title)
                }
            }
            navFilterState.update { it.copy(isExporting = false) }
            result.fold(
                onSuccess = { (file, mime, title) ->
                    _events.emit(VaultEvent.ShareFile(file, mime, title))
                },
                onFailure = { err ->
                    _events.emit(VaultEvent.Snackbar("Could not prepare share file: ${err.message}"))
                }
            )
        }
    }

    fun importBackupFromUri(uri: Uri) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val resolver = getApplication<Application>().contentResolver
                    val content = resolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
                        ?: error("Unable to read selected file")
                    repository.restoreFromBackupJson(content).getOrThrow()
                }
            }
            result.fold(
                onSuccess = { count ->
                    pulseAutoSave()
                    _events.emit(VaultEvent.Snackbar("Restored $count records from backup!"))
                },
                onFailure = {
                    _events.emit(VaultEvent.Snackbar("Invalid backup JSON file"))
                }
            )
        }
    }

    private fun pulseAutoSave() {
        navFilterState.update { it.copy(autoSavePulse = !it.autoSavePulse) }
    }
}
