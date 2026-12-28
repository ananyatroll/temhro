package com.example.ui.screens

import com.example.ui.components.StudyClock
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.flow.first
import com.example.ui.components.bounces
import com.example.ui.components.WaterButton
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import com.example.ui.components.behindGlass
import com.example.ui.components.keepsTaps
import com.example.ui.components.PageTour
import com.example.ui.components.tourSpot
import com.example.ui.components.tourTries
import com.example.ui.components.TourPlay
import com.example.ui.components.glide
import com.example.ui.components.ChoiceLook
import com.example.ui.components.ChoiceButton
import kotlinx.coroutines.delay
import androidx.compose.ui.platform.LocalAccessibilityManager
import com.example.ui.components.LocalThemeWave
import com.example.ui.components.StepSlider
import com.example.ui.components.Crumb
import com.example.ui.components.Reveal
import com.example.ui.components.ValueSlider
import com.example.ui.components.OneLineText
import androidx.compose.foundation.selection.selectableGroup
import com.example.ui.components.pageEnters
import com.example.ui.components.IconAction
import com.example.ui.components.PrimaryButton
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.example.data.StudySubject
import com.example.data.SubjectNote
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.EmptyStudyPage
import com.example.ui.components.TopBar
import com.example.ui.components.withoutCourseCode
import com.example.ui.theme.ReaderBgDark
import com.example.ui.tools.ui.TamheroMarkdownView

private class Paper(val id: String, val labelKey: String, val background: Color, val text: Color, val muted: Color) {
    val isDark = id == "dark"
}

private val papers = listOf(
    Paper("white", "paper_white", Color(0xFFFFFFFF), Color(0xFF0F172A), Color(0xFF475569)),
    Paper("sepia", "paper_sepia", Color(0xFFFBF0D9), Color(0xFF432818), Color(0xFF6B4F3A)),
    Paper("dark", "paper_dark", ReaderBgDark, Color(0xFFF8FAFC), Color(0xFF94A3B8))
)

private const val SETTINGS_STAY_MS = 4_000L
private val TEXT_SCALES = 0.8f..1.8f

@Composable
fun NotesReader(
    subject: StudySubject,
    note: SubjectNote?,
    index: Int,
    totalNotes: Int,
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onClose: () -> Unit,
    onMarkCompleted: () -> Unit
) {
    val lang by viewModel.currentLanguage.collectAsState()
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
    val savedNotes by viewModel.savedNotesSet.collectAsState()
    val paperId by viewModel.readerPaper.collectAsState()
    val ownTextScale by viewModel.readerTextScale.collectAsState()
    var showSettings by remember { mutableStateOf(false) }
    var tourStop by remember { mutableStateOf<String?>(null) }
    // What the tour tries out. It is never saved, and the student's own choice is back when the stop is over.
    var triedScale by remember { mutableStateOf<Float?>(null) }
    var triedPaper by remember { mutableStateOf<String?>(null) }
    var triedSettings by remember { mutableStateOf(false) }
    val textScale = triedScale?.takeIf { tourStop == "note_size" } ?: ownTextScale
    fun t(key: String) = TranslationManager.get(key, lang)

    val ownPaper = papers.firstOrNull { it.id == paperId } ?: papers.first { it.id == if (isDarkTheme) "dark" else "white" }
    val paper = papers.firstOrNull { it.id == triedPaper && tourStop == "note_paper" } ?: ownPaper
    val look = packageLook(subject.packageId)
    val isSaved = note != null && (note.id in savedNotes) != tourTries(tourStop, "note_save")

    val wave = LocalThemeWave.current
    TourPlay(tourStop, "note_settings") {
        triedSettings = true
        delay(1_500)
    }
    TourPlay(tourStop, "note_size") {
        val range = TEXT_SCALES.endInclusive - TEXT_SCALES.start
        val own = (ownTextScale - TEXT_SCALES.start) / range
        try {
            glide(listOf(own, 0.8f, 0f, own)) { triedScale = Math.round((TEXT_SCALES.start + it * range) * 10) / 10f }
        } finally {
            triedScale = null
        }
    }
    TourPlay(tourStop, "note_paper") {
        triedPaper = null
        try {
            for (next in papers.filter { it != ownPaper } + ownPaper) {
                wave { triedPaper = next.id }
                delay(2_000)
            }
        } finally {
            triedPaper = null
        }
    }

    // The settings fold away by themselves once they are left alone. With a screen reader the wait is longer.
    val accessibility = LocalAccessibilityManager.current
    LaunchedEffect(showSettings, textScale, paperId) {
        if (showSettings) {
            delay(accessibility?.calculateRecommendedTimeoutMillis(SETTINGS_STAY_MS, containsIcons = true, containsText = true, containsControls = true) ?: SETTINGS_STAY_MS)
            showSettings = false
        }
    }

    LaunchedEffect(note?.id) {
        if (note != null) {
            viewModel.markNoteAsRead(note.id)
            viewModel.recordNoteStudied(note)
        }
    }
    if (note != null) StudyClock(viewModel, "notes", subject)

    Column(Modifier.fillMaxSize().pageEnters().background(paper.background).then(if (paper.id == "sepia") Modifier else Modifier.behindGlass(paper.isDark, 0.5f, isCalm = true)).keepsTaps()) {
        TopBar(
            surface = paper.background, isClear = true, ink = paper.text, note = paper.muted,
            title = null,
            progress = if (totalNotes > 0) (index + 1f) / totalNotes else null,
            onBack = onClose,
            backLabel = t("btn_back"),
            crumbs = listOf(Crumb(packageCrumb(subject.packageId, ::t), onClose), Crumb(subject.name.withoutCourseCode) { viewModel.backToContents() })
        ) {
            IconAction(Icons.Default.FormatSize, t("reader_settings"), modifier = Modifier.tourSpot("note_settings").testTag("reader_settings")) { showSettings = !showSettings }
            if (note != null) {
                IconAction(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, t(if (isSaved) "btn_unsave" else "btn_save"), modifier = Modifier.tourSpot("note_save").testTag("note_bookmark")) { viewModel.toggleSaveNote(note.id) }
            }
        }

        Reveal(showSettings || (triedSettings && tourStop == "note_settings") || tourStop == "note_size" || tourStop == "note_paper") { ReaderSettings(paper, textScale, viewModel, ::t) }

        if (note == null) {
            EmptyStudyPage(t("notes_empty"), Icons.Default.MenuBook, Modifier.weight(1f), t("browse_courses"), onClose)
        } else StepSlider(index to note, { it.first }, Modifier.weight(1f).testTag("note_page").pointerInput(Unit) {
            // A touch on the note means the student reads again. The touch still scrolls the note.
            awaitPointerEventScope { while (true) if (awaitPointerEvent(PointerEventPass.Initial).type == PointerEventType.Press) showSettings = false }
        }) { (_, note) ->
            val density = LocalDensity.current
            // Every note starts at the top, only the one where the student stopped opens there
            val scroll = rememberScrollState()
            LaunchedEffect(note.id) {
                val share = viewModel.placeInNote(note)
                val length = snapshotFlow { scroll.maxValue }.first { it != Int.MAX_VALUE && it > 0 }
                if (share > 0f && scroll.value == 0) scroll.scrollTo((share * length).toInt())
                snapshotFlow { scroll.isScrollInProgress }.collect { isMoving -> if (!isMoving) viewModel.noteScrolled(note, scroll.value.toFloat() / scroll.maxValue.coerceAtLeast(1)) }
            }
            CompositionLocalProvider(LocalDensity provides Density(density.density, density.fontScale * textScale)) {
                Column(Modifier.fillMaxSize().bounces().verticalScroll(scroll).padding(horizontal = 16.dp, vertical = 16.dp)) {
                    if (note.unitLabel.isNotEmpty()) Text(note.unitLabel, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = paper.muted)
                    Text(
                        note.title,
                        style = MaterialTheme.typography.headlineLarge,
                        color = paper.text,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    val minutes = remember(note.id) { (note.content.split(Regex("\\s+")).size / 180).coerceAtLeast(1) }
                    Text(
                        listOf(t("notes_position").replace("{n}", "${index + 1}"), note.gradeLevel.takeIf { it.startsWith("Grade") }?.let { levelName(it, ::t) }, t("read_minutes").replace("{n}", "$minutes"))
                            .filterNotNull().joinToString(", "),
                        style = MaterialTheme.typography.bodyMedium,
                        color = paper.muted,
                        modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
                    )
                    TamheroMarkdownView(text = note.content, isDark = paper.isDark, tipLabel = t("exam_tip"), modifier = Modifier.fillMaxWidth())
                }
            }
        }

        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (index > 0) {
                WaterButton(onBack, Modifier.weight(1f), face = Color.Transparent, edge = paper.muted, ink = paper.text, light = 0f) { OneLineText(t("btn_previous"), MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)) }
            }
            if (totalNotes > 0) {
                val isLast = index == totalNotes - 1
                PrimaryButton(t(if (isLast) "notes_finish" else "btn_next"), null, if (isLast) "mark_completed_button" else "note_next", Modifier.weight(1f).tourSpot("note_next"), onClick = if (isLast) onMarkCompleted else onNext)
            }
        }
    }
    if (note != null) PageTour(viewModel, "notes", listOf("note_settings", "note_size", "note_paper", "note_save", "note_next")) { tourStop = it }
}

@Composable
private fun ReaderSettings(paper: Paper, textScale: Float, viewModel: StudyViewModel, t: (String) -> String) {
    val wave = LocalThemeWave.current
    Surface(color = paper.background, contentColor = paper.text, border = BorderStroke(1.dp, paper.muted.copy(alpha = 0.3f)), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            ValueSlider(
                t("reader_size"), "${Math.round(textScale * 100)}%", textScale, TEXT_SCALES, steps = 9, tag = "reader_size", Modifier.tourSpot("note_size"), ink = paper.text
            ) { viewModel.setReaderTextScale(it) }
            Row(Modifier.tourSpot("note_paper").selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                papers.forEach { option ->
                    val selected = option.id == paper.id
                    ChoiceButton(
                        selected, "paper_${option.id}", { if (!selected) wave { viewModel.setReaderPaper(option.id) } }, Modifier.weight(1f),
                        look = ChoiceLook(option.background, if (selected) paper.text else paper.muted.copy(alpha = 0.4f), option.text)
                    ) {
                        Box(Modifier.heightIn(min = 48.dp).padding(horizontal = 8.dp), contentAlignment = Alignment.Center) { OneLineText(t(option.labelKey), MaterialTheme.typography.bodyMedium.copy(fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)) }
                    }
                }
            }
        }
    }
}
