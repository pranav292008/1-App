package com.example.ui

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.catalog.ChaptersCatalog
import com.example.data.model.SubjectKey
import com.example.ui.components.SearchModal
import com.example.ui.components.VaultTopBar
import com.example.ui.screens.ChapterStudioScreen
import com.example.ui.screens.DownloadsHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SubjectScreen
import com.example.ui.theme.HscVaultTheme
import com.example.viewmodel.BottomTab
import com.example.viewmodel.PendingExportRequest
import com.example.viewmodel.VaultEvent
import com.example.viewmodel.VaultScreen
import com.example.viewmodel.VaultViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun VaultApp(viewModel: VaultViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()
    val isDarkMode = uiState.darkMode ?: systemDark
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    var pendingExport by remember { mutableStateOf<PendingExportRequest?>(null) }

    val pdfSaverLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val req = pendingExport
        pendingExport = null
        if (uri != null && req != null) {
            viewModel.performSafExport(req, uri)
        }
    }

    val zipSaverLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/zip")
    ) { uri ->
        val req = pendingExport
        pendingExport = null
        if (uri != null && req != null) {
            viewModel.performSafExport(req, uri)
        }
    }

    val htmlSaverLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/html")
    ) { uri ->
        val req = pendingExport
        pendingExport = null
        if (uri != null && req != null) {
            viewModel.performSafExport(req, uri)
        }
    }

    val jsonSaverLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        val req = pendingExport
        pendingExport = null
        if (uri != null && req != null) {
            viewModel.performSafExport(req, uri)
        }
    }

    val jsonImportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            viewModel.importBackupFromUri(uri)
        }
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is VaultEvent.Snackbar -> {
                    snackbarHostState.showSnackbar(event.message)
                }
                is VaultEvent.ShareFile -> {
                    val uri = FileProvider.getUriForFile(
                        context,
                        "${context.packageName}.fileprovider",
                        event.file
                    )
                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                        type = event.mimeType
                        putExtra(Intent.EXTRA_STREAM, uri)
                        putExtra(Intent.EXTRA_SUBJECT, event.chooserTitle)
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    context.startActivity(Intent.createChooser(sendIntent, event.chooserTitle))
                }
            }
        }
    }

    fun todayStamp(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    fun startChapterPdfSave(chapterId: String) {
        val ch = ChaptersCatalog.chapterById[chapterId] ?: return
        val meta = ChaptersCatalog.subjectMetas.getValue(ch.subject)
        val safeTitle = ch.title.replace(Regex("[^a-zA-Z0-9]+"), "_")
        val fileName = "HSC_${meta.name}_Ch${ch.num}_${safeTitle}_5Yr_PYQs.pdf"
        pendingExport = PendingExportRequest.ChapterPdf(chapterId, fileName)
        pdfSaverLauncher.launch(fileName)
    }

    fun startChapterPdfShare(chapterId: String) {
        val ch = ChaptersCatalog.chapterById[chapterId] ?: return
        val meta = ChaptersCatalog.subjectMetas.getValue(ch.subject)
        val safeTitle = ch.title.replace(Regex("[^a-zA-Z0-9]+"), "_")
        val fileName = "HSC_${meta.name}_Ch${ch.num}_${safeTitle}_5Yr_PYQs.pdf"
        viewModel.prepareAndShare(PendingExportRequest.ChapterPdf(chapterId, fileName))
    }

    fun startSubjectPdfSave(subjectKey: SubjectKey) {
        val meta = ChaptersCatalog.subjectMetas.getValue(subjectKey)
        val fileName = "Maharashtra_HSC_${meta.name}_5Yr_PYQ_Booklet.pdf"
        pendingExport = PendingExportRequest.SubjectPdf(subjectKey, fileName)
        pdfSaverLauncher.launch(fileName)
    }

    fun startSubjectPdfShare(subjectKey: SubjectKey) {
        val meta = ChaptersCatalog.subjectMetas.getValue(subjectKey)
        val fileName = "Maharashtra_HSC_${meta.name}_5Yr_PYQ_Booklet.pdf"
        viewModel.prepareAndShare(PendingExportRequest.SubjectPdf(subjectKey, fileName))
    }

    fun startWindowsZipSave() {
        val fileName = "HSC_PYQ_Vault_Windows_Desktop.zip"
        pendingExport = PendingExportRequest.WindowsZip(uiState.includeProgressInWindowsExport, fileName)
        zipSaverLauncher.launch(fileName)
    }

    fun startWindowsZipShare() {
        val fileName = "HSC_PYQ_Vault_Windows_Desktop.zip"
        viewModel.prepareAndShare(
            PendingExportRequest.WindowsZip(uiState.includeProgressInWindowsExport, fileName)
        )
    }

    fun startWindowsHtmlSave() {
        val fileName = "HSC_PYQ_Vault_Windows.html"
        pendingExport = PendingExportRequest.WindowsHtml(uiState.includeProgressInWindowsExport, fileName)
        htmlSaverLauncher.launch(fileName)
    }

    fun startWindowsHtmlShare() {
        val fileName = "HSC_PYQ_Vault_Windows.html"
        viewModel.prepareAndShare(
            PendingExportRequest.WindowsHtml(uiState.includeProgressInWindowsExport, fileName)
        )
    }

    fun startBackupJsonSave() {
        val fileName = "HSC_PYQ_Vault_Backup_${todayStamp()}.json"
        pendingExport = PendingExportRequest.BackupJson(fileName)
        jsonSaverLauncher.launch(fileName)
    }

    fun startBackupJsonShare() {
        val fileName = "HSC_PYQ_Vault_Backup_${todayStamp()}.json"
        viewModel.prepareAndShare(PendingExportRequest.BackupJson(fileName))
    }

    val activeTab = when (val scr = uiState.screen) {
        is VaultScreen.TopLevel -> scr.tab
        else -> BottomTab.VAULT
    }

    HscVaultTheme(darkTheme = isDarkMode) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 700.dp

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    VaultTopBar(
                        isDarkMode = isDarkMode,
                        savedCount = uiState.savedChapterIds.size,
                        doneCount = uiState.completedChapterIds.size,
                        onBrandClick = { viewModel.selectTab(BottomTab.VAULT) },
                        onSearchClick = { viewModel.setSearchOpen(true) },
                        onToggleTheme = { viewModel.toggleDarkMode(isDarkMode) }
                    )
                },
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                            NavigationBarItem(
                                selected = activeTab == BottomTab.VAULT,
                                onClick = { viewModel.selectTab(BottomTab.VAULT) },
                                icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null) },
                                label = { Text(stringResource(R.string.nav_vault)) },
                                modifier = Modifier.testTag("nav_tab_vault")
                            )
                            NavigationBarItem(
                                selected = activeTab == BottomTab.SAVED,
                                onClick = { viewModel.selectTab(BottomTab.SAVED) },
                                icon = { Icon(Icons.Filled.Bookmark, contentDescription = null) },
                                label = { Text(stringResource(R.string.nav_saved)) },
                                modifier = Modifier.testTag("nav_tab_saved")
                            )
                            NavigationBarItem(
                                selected = activeTab == BottomTab.DOWNLOADS,
                                onClick = { viewModel.selectTab(BottomTab.DOWNLOADS) },
                                icon = { Icon(Icons.Filled.Computer, contentDescription = null) },
                                label = { Text(stringResource(R.string.nav_downloads)) },
                                modifier = Modifier.testTag("nav_tab_downloads")
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                            NavigationRailItem(
                                selected = activeTab == BottomTab.VAULT,
                                onClick = { viewModel.selectTab(BottomTab.VAULT) },
                                icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null) },
                                label = { Text(stringResource(R.string.nav_vault)) },
                                modifier = Modifier.testTag("rail_tab_vault")
                            )
                            NavigationRailItem(
                                selected = activeTab == BottomTab.SAVED,
                                onClick = { viewModel.selectTab(BottomTab.SAVED) },
                                icon = { Icon(Icons.Filled.Bookmark, contentDescription = null) },
                                label = { Text(stringResource(R.string.nav_saved)) },
                                modifier = Modifier.testTag("rail_tab_saved")
                            )
                            NavigationRailItem(
                                selected = activeTab == BottomTab.DOWNLOADS,
                                onClick = { viewModel.selectTab(BottomTab.DOWNLOADS) },
                                icon = { Icon(Icons.Filled.Computer, contentDescription = null) },
                                label = { Text(stringResource(R.string.nav_downloads)) },
                                modifier = Modifier.testTag("rail_tab_downloads")
                            )
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                        when (val screen = uiState.screen) {
                            is VaultScreen.TopLevel -> when (screen.tab) {
                                BottomTab.VAULT -> HomeScreen(
                                    uiState = uiState,
                                    onOpenSubject = viewModel::openSubject,
                                    onOpenChapter = viewModel::openChapter,
                                    onToggleSaveChapter = viewModel::toggleSaveChapter,
                                    onOpenDownloadsHub = { viewModel.selectTab(BottomTab.DOWNLOADS) }
                                )
                                BottomTab.SAVED -> SavedScreen(
                                    uiState = uiState,
                                    onOpenChapter = viewModel::openChapter,
                                    onToggleSaveChapter = viewModel::toggleSaveChapter
                                )
                                BottomTab.DOWNLOADS -> DownloadsHubScreen(
                                    uiState = uiState,
                                    onToggleIncludeProgress = viewModel::setIncludeProgressInWindowsExport,
                                    onDownloadWindowsZip = ::startWindowsZipSave,
                                    onShareWindowsZip = ::startWindowsZipShare,
                                    onDownloadWindowsHtml = ::startWindowsHtmlSave,
                                    onShareWindowsHtml = ::startWindowsHtmlShare,
                                    onExportJsonBackup = ::startBackupJsonSave,
                                    onShareJsonBackup = ::startBackupJsonShare,
                                    onImportJsonBackup = {
                                        jsonImportLauncher.launch(arrayOf("application/json", "text/plain", "*/*"))
                                    }
                                )
                            }
                            is VaultScreen.Subject -> SubjectScreen(
                                subjectKey = screen.subjectKey,
                                uiState = uiState,
                                onBack = viewModel::navigateBack,
                                onOpenChapter = viewModel::openChapter,
                                onToggleSaveChapter = viewModel::toggleSaveChapter,
                                onToggleCompleteChapter = viewModel::toggleCompleteChapter,
                                onSelectUnitFilter = viewModel::setUnitFilter,
                                onSelectStatusFilter = viewModel::setStatusFilter,
                                onDownloadSubjectPdf = ::startSubjectPdfSave,
                                onShareSubjectPdf = ::startSubjectPdfShare
                            )
                            is VaultScreen.Chapter -> ChapterStudioScreen(
                                chapterId = screen.chapterId,
                                uiState = uiState,
                                onBack = viewModel::navigateBack,
                                onToggleSave = { viewModel.toggleSaveChapter(screen.chapterId) },
                                onToggleComplete = { viewModel.toggleCompleteChapter(screen.chapterId) },
                                onUpdateNotes = { notes -> viewModel.updateChapterNotes(screen.chapterId, notes) },
                                onSetPracticeMode = viewModel::setPracticeMode,
                                onSetSolutionMode = viewModel::setSolutionMode,
                                onSetYearFilter = viewModel::setYearFilter,
                                onSetMarkFilter = viewModel::setMarkFilter,
                                onSelectMcqOption = { qId, optIdx, corrIdx ->
                                    viewModel.selectMcqOption(screen.chapterId, qId, optIdx, corrIdx)
                                },
                                onResetSingleMcq = viewModel::resetSingleMcq,
                                onResetChapterMcqs = { viewModel.resetChapterMcqs(screen.chapterId) },
                                onDownloadChapterPdf = { startChapterPdfSave(screen.chapterId) },
                                onShareChapterPdf = { startChapterPdfShare(screen.chapterId) }
                            )
                        }
                    }
                }
            }

            if (uiState.searchOpen) {
                val results = remember(uiState.searchQuery) {
                    viewModel.searchCatalog(uiState.searchQuery)
                }
                SearchModal(
                    query = uiState.searchQuery,
                    results = results,
                    onQueryChange = viewModel::updateSearchQuery,
                    onSelectChapter = viewModel::openChapter,
                    onDismiss = { viewModel.setSearchOpen(false) }
                )
            }
        }
    }
}
