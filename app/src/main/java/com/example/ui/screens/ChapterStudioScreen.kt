package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.catalog.ChaptersCatalog
import com.example.data.model.McqAttemptState
import com.example.data.model.PracticeMode
import com.example.data.model.PyqItem
import com.example.data.model.SolutionMode
import com.example.ui.components.VaultPillBadge
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.FormulaMonoFontFamily
import com.example.viewmodel.VaultUiState

@Composable
fun ChapterStudioScreen(
    chapterId: String,
    uiState: VaultUiState,
    onBack: () -> Unit,
    onToggleSave: () -> Unit,
    onToggleComplete: () -> Unit,
    onUpdateNotes: (String) -> Unit,
    onSetPracticeMode: (PracticeMode) -> Unit,
    onSetSolutionMode: (SolutionMode) -> Unit,
    onSetYearFilter: (Int?) -> Unit,
    onSetMarkFilter: (Int?) -> Unit,
    onSelectMcqOption: (questionId: String, optionIdx: Int, correctIdx: Int) -> Unit,
    onResetSingleMcq: (questionId: String) -> Unit,
    onResetChapterMcqs: () -> Unit,
    onDownloadChapterPdf: () -> Unit,
    onShareChapterPdf: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val chapter = ChaptersCatalog.chapterById[chapterId] ?: return
    val meta = ChaptersCatalog.subjectMetas.getValue(chapter.subject)
    val accent = subjectAccentColor(chapter.subject)
    val isSaved = uiState.savedChapterIds.contains(chapter.id)
    val isCompleted = uiState.completedChapterIds.contains(chapter.id)
    val persistedNotes = uiState.chapterProgress[chapter.id]?.notes.orEmpty()
    var localNotes by remember(chapter.id, persistedNotes) { mutableStateOf(persistedNotes) }

    val filteredPyqs = remember(chapter, uiState.yearFilter, uiState.markFilter) {
        chapter.pyqs
            .filter { uiState.yearFilter == null || it.year == uiState.yearFilter }
            .filter { uiState.markFilter == null || it.marks == uiState.markFilter }
    }
    val solvedCount = remember(chapter, uiState.mcqAttempts) {
        chapter.pyqs.count { uiState.mcqAttempts[it.id]?.solved == true }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 920.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "chapter_nav_bar") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("chapter_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(meta.name, fontWeight = FontWeight.Bold)
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            onClick = onToggleSave,
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSaved) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .heightIn(min = 42.dp)
                                .testTag("chapter_save_toggle")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Icon(
                                    imageVector = if (isSaved) Icons.Filled.Star else Icons.Outlined.StarBorder,
                                    contentDescription = stringResource(R.string.cd_save_chapter),
                                    tint = if (isSaved) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(17.dp)
                                )
                                Text(
                                    text = if (isSaved) "Saved" else "Save",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }

                        Surface(
                            onClick = onToggleComplete,
                            shape = RoundedCornerShape(12.dp),
                            color = if (isCompleted) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .heightIn(min = 42.dp)
                                .testTag("chapter_complete_toggle")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Icon(
                                    imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                                    contentDescription = stringResource(R.string.cd_complete_chapter),
                                    tint = if (isCompleted) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(17.dp)
                                )
                                Text(
                                    text = if (isCompleted) "Done" else "Done?",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }
                    }
                }
            }

            item(key = "chapter_header_and_pdf") {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.28f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            VaultPillBadge(
                                text = "${meta.name} • Ch. ${chapter.num}",
                                containerColor = accent.copy(alpha = 0.14f),
                                contentColor = accent
                            )
                            Text(
                                text = "${chapter.unit} • ${chapter.date}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = chapter.title,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Showing ${filteredPyqs.size} of 30 PYQs (2022–2026) • $solvedCount/30 MCQs Solved",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = onDownloadChapterPdf,
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(Color(0xFF4338CA), Color(0xFF7C3AED))
                                        )
                                    )
                                    .testTag("download_chapter_pdf_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PictureAsPdf,
                                    contentDescription = stringResource(R.string.cd_download_pdf),
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "Save 5-Yr PDF (30 PYQs)",
                                    color = Color.White,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }

                            OutlinedButton(
                                onClick = onShareChapterPdf,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("share_chapter_pdf_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Share,
                                    contentDescription = "Share chapter PDF",
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            item(key = "mode_switcher_card") {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ModeToggleButton(
                                selected = uiState.practiceMode == PracticeMode.MCQ,
                                label = "2-Attempt MCQ",
                                icon = Icons.Filled.Quiz,
                                onClick = { onSetPracticeMode(PracticeMode.MCQ) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("mode_mcq_button")
                            )
                            ModeToggleButton(
                                selected = uiState.practiceMode == PracticeMode.BOOKLET,
                                label = "5-Yr Booklet",
                                icon = Icons.AutoMirrored.Filled.MenuBook,
                                onClick = { onSetPracticeMode(PracticeMode.BOOKLET) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("mode_booklet_button")
                            )
                        }

                        if (uiState.practiceMode == PracticeMode.MCQ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Solved: $solvedCount / 30",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                TextButton(
                                    onClick = onResetChapterMcqs,
                                    modifier = Modifier.testTag("reset_chapter_mcqs_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Refresh,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = "Reset All 30 MCQs",
                                        color = MaterialTheme.colorScheme.error,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }
                        } else {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Answers:",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                SolutionMode.entries.forEach { mode ->
                                    val label = when (mode) {
                                        SolutionMode.DETAILED -> "Detailed"
                                        SolutionMode.CONCISE -> "Short Key"
                                        SolutionMode.HIDDEN -> "Hide"
                                    }
                                    FilterChip(
                                        selected = uiState.solutionMode == mode,
                                        onClick = { onSetSolutionMode(mode) },
                                        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                        modifier = Modifier.testTag("solution_mode_${mode.key}")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item(key = "year_and_mark_filters") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = uiState.yearFilter == null,
                                onClick = { onSetYearFilter(null) },
                                label = { Text("All Years") },
                                modifier = Modifier.testTag("year_filter_all")
                            )
                        }
                        items(listOf(2026, 2025, 2024, 2023, 2022)) { yr ->
                            FilterChip(
                                selected = uiState.yearFilter == yr,
                                onClick = { onSetYearFilter(yr) },
                                label = { Text("$yr") },
                                modifier = Modifier.testTag("year_filter_$yr")
                            )
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = uiState.markFilter == null,
                                onClick = { onSetMarkFilter(null) },
                                label = { Text("All Marks") },
                                modifier = Modifier.testTag("mark_filter_all")
                            )
                        }
                        items(listOf(2, 3, 4)) { mk ->
                            FilterChip(
                                selected = uiState.markFilter == mk,
                                onClick = { onSetMarkFilter(mk) },
                                label = { Text("${mk}M") },
                                modifier = Modifier.testTag("mark_filter_$mk")
                            )
                        }
                    }
                }
            }

            item(key = "formula_sheet_card") {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Bolt,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "HIGH-YIELD BOARD FORMULAS & RULES",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        chapter.formulas.forEach { formula ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = formula,
                                    fontFamily = FormulaMonoFontFamily,
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                                )
                            }
                        }
                    }
                }
            }

            item(key = "revision_notes_card") {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EditNote,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "Personal Revision Notes",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "Auto-saved",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        OutlinedTextField(
                            value = localNotes,
                            onValueChange = {
                                localNotes = it
                                onUpdateNotes(it)
                            },
                            placeholder = {
                                Text(
                                    text = "Write tricky formulas, mistakes from attempt 1, or board tips…",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            },
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("chapter_notes_input")
                        )
                    }
                }
            }

            items(items = filteredPyqs, key = { it.id }) { pyq ->
                val attempt = uiState.mcqAttempts[pyq.id] ?: McqAttemptState()
                PyqQuestionCard(
                    item = pyq,
                    attempt = attempt,
                    practiceMode = uiState.practiceMode,
                    solutionMode = uiState.solutionMode,
                    onSelectOption = { optIdx -> onSelectMcqOption(pyq.id, optIdx, pyq.correctIndex) },
                    onReset = { onResetSingleMcq(pyq.id) }
                )
            }

            item(key = "chapter_bottom_space") { Spacer(Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun ModeToggleButton(
    selected: Boolean,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
        modifier = modifier.heightIn(min = 48.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(17.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PyqQuestionCard(
    item: PyqItem,
    attempt: McqAttemptState,
    practiceMode: PracticeMode,
    solutionMode: SolutionMode,
    onSelectOption: (Int) -> Unit,
    onReset: () -> Unit
) {
    val letters = listOf("A", "B", "C", "D")
    val remainingTries = (2 - attempt.tries).coerceAtLeast(0)
    val cardBorder = when {
        attempt.unlocked && attempt.solved -> MaterialTheme.colorScheme.secondary
        attempt.unlocked && !attempt.solved -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(if (attempt.unlocked) 1.5.dp else 1.dp, cardBorder),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pyq_card_${item.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    VaultPillBadge(
                        text = "Q.${item.qNum}",
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                    VaultPillBadge(
                        text = item.session,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    VaultPillBadge(
                        text = "${item.marks}M",
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (item.repeat) {
                        VaultPillBadge(
                            text = "★ Repeated",
                            containerColor = MaterialTheme.colorScheme.errorContainer,
                            contentColor = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }

                if (practiceMode == PracticeMode.MCQ) {
                    if (attempt.unlocked) {
                        TextButton(
                            onClick = onReset,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            modifier = Modifier.testTag("retry_mcq_${item.id}")
                        ) {
                            Text("Retry", style = MaterialTheme.typography.labelMedium)
                        }
                    } else {
                        VaultPillBadge(
                            text = if (attempt.tries == 1) "1 Try Left" else "2 Tries",
                            containerColor = if (attempt.tries == 1) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primaryContainer,
                            contentColor = if (attempt.tries == 1) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            Text(
                text = item.question,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )

            if (practiceMode == PracticeMode.MCQ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    item.options.forEachIndexed { oIdx, optionText ->
                        val isWrong = attempt.wrongIndices.contains(oIdx)
                        val isCorrect = attempt.unlocked && oIdx == item.correctIndex
                        val enabled = !attempt.unlocked && !isWrong

                        val bgColor = when {
                            isCorrect -> MaterialTheme.colorScheme.secondaryContainer
                            isWrong -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.85f)
                            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                        }
                        val optBorder = when {
                            isCorrect -> MaterialTheme.colorScheme.secondary
                            isWrong -> MaterialTheme.colorScheme.error
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = bgColor,
                            border = BorderStroke(1.dp, optBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("mcq_opt_${item.id}_$oIdx")
                                .clickable(enabled = enabled) { onSelectOption(oIdx) }
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = when {
                                        isCorrect -> MaterialTheme.colorScheme.secondary
                                        isWrong -> MaterialTheme.colorScheme.error
                                        else -> MaterialTheme.colorScheme.surface
                                    },
                                    border = if (!isCorrect && !isWrong) BorderStroke(1.dp, MaterialTheme.colorScheme.outline) else null,
                                    modifier = Modifier.size(26.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        when {
                                            isCorrect -> Icon(
                                                imageVector = Icons.Filled.Check,
                                                contentDescription = "Correct option",
                                                tint = Color.White,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            isWrong -> Icon(
                                                imageVector = Icons.Filled.Close,
                                                contentDescription = "Incorrect option",
                                                tint = Color.White,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            else -> Text(
                                                text = letters[oIdx],
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                        }
                                    }
                                }
                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (isCorrect) FontWeight.SemiBold else FontWeight.Normal,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                if (!attempt.unlocked) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Lock,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Detailed Board Solution locked — pick the right option ($remainingTries ${if (remainingTries == 1) "try" else "tries"} left) to unlock.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                AnimatedVisibility(
                    visible = attempt.unlocked,
                    enter = fadeIn() + expandVertically(animationSpec = spring(stiffness = Spring.StiffnessMediumLow))
                ) {
                    DetailedBoardSolutionBox(item = item, detailed = true)
                }
            } else if (solutionMode != SolutionMode.HIDDEN) {
                DetailedBoardSolutionBox(
                    item = item,
                    detailed = solutionMode == SolutionMode.DETAILED
                )
            }
        }
    }
}

@Composable
private fun DetailedBoardSolutionBox(
    item: PyqItem,
    detailed: Boolean
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = if (detailed) "DETAILED MAHARASHTRA BOARD SOLUTION" else "BOARD ANSWER KEY",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.secondary
            )
            if (detailed) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Formula: ${item.detailed.formula}",
                        fontFamily = FormulaMonoFontFamily,
                        fontSize = 11.5.sp,
                        lineHeight = 16.sp,
                        modifier = Modifier.padding(10.dp)
                    )
                }
                item.detailed.steps.forEachIndexed { idx, step ->
                    Text(
                        text = "${idx + 1}. $step",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = "Marking Scheme: ${item.detailed.markingScheme}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            } else {
                Text(
                    text = item.answer,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
