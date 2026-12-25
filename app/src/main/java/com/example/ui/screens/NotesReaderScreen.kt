package com.example.ui.screens

import com.example.ui.components.StepSlider
import com.example.ui.components.Crumb
import com.example.ui.components.Reveal
import com.example.ui.components.ValueSlider
import com.example.ui.components.OneLineText
import com.example.ui.components.focusRing
import com.example.ui.theme.EmeraldPrimary
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.ui.semantics.Role
import com.example.ui.components.pageEnters
import com.example.ui.components.IconAction
import com.example.ui.components.PrimaryButton
import com.example.ui.theme.ControlShape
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
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.draw.clip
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
    val textScale by viewModel.readerTextScale.collectAsState()
    var showSettings by remember { mutableStateOf(false) }
    fun t(key: String) = TranslationManager.get(key, lang)

    val paper = papers.firstOrNull { it.id == paperId } ?: papers.first { it.id == if (isDarkTheme) "dark" else "white" }
    val look = packageLook(subject.packageId)
    val isSaved = note != null && note.id in savedNotes

    LaunchedEffect(note?.id) {
        if (note != null) {
            viewModel.markNoteAsRead(note.id)
            viewModel.recordNoteStudied(note)
        }
    }

    Column(Modifier.fillMaxSize().pageEnters().background(paper.background)) {
        TopBar(
            title = subject.name.withoutCourseCode,
            subtitle = if (totalNotes > 0) t("notes_position").replace("{n}", "${index + 1}").replace("{total}", "$totalNotes") else null,
            packageId = subject.packageId,
            courseName = subject.name,
            progress = if (totalNotes > 0) (index + 1f) / totalNotes else null,
            onBack = onClose,
            backLabel = t("btn_back"),
            crumbs = listOf(Crumb(packageCrumb(subject.packageId, ::t), onClose), Crumb(subject.name.withoutCourseCode) { viewModel.backToContents() })
        ) {
            IconAction(Icons.Default.FormatSize, t("reader_settings"), modifier = Modifier.testTag("reader_settings")) { showSettings = !showSettings }
            if (note != null) {
                IconAction(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, t(if (isSaved) "btn_unsave" else "btn_save"), modifier = Modifier.testTag("note_bookmark")) { viewModel.toggleSaveNote(note.id) }
            }
        }

        Reveal(showSettings) { ReaderSettings(paper, textScale, viewModel, ::t) }

        if (note == null) {
            EmptyStudyPage(t("notes_empty"), Icons.Default.MenuBook, Modifier.weight(1f), t("browse_courses"), onClose)
        } else StepSlider(index to note, { it.first }, Modifier.weight(1f)) { (_, note) -> // every note starts at the top
            val density = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(density.density, density.fontScale * textScale)) {
                Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 16.dp)) {
                    Text(note.unit, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = if (paper.isDark) Color(0xFF34D399) else look.color)
                    if (!note.title.equals(note.unit, ignoreCase = true)) {
                        Text(
                            note.title,
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black),
                            color = paper.text,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                    val minutes = remember(note.id) { (note.content.split(Regex("\\s+")).size / 180).coerceAtLeast(1) }
                    Text(
                        listOf(note.gradeLevel.takeIf { it.startsWith("Grade") }, t("read_minutes").replace("{n}", "$minutes"))
                            .filterNotNull().joinToString(" · "),
                        style = MaterialTheme.typography.bodyMedium,
                        color = paper.muted,
                        modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
                    )
                    TamheroMarkdownView(text = note.content, isDark = paper.isDark, modifier = Modifier.fillMaxWidth())
                }
            }
        }

        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (index > 0) {
                OutlinedButton(
                    onClick = onBack, shape = ControlShape, border = BorderStroke(1.dp, paper.muted), colors = ButtonDefaults.outlinedButtonColors(contentColor = paper.text),
                    modifier = Modifier.weight(1f).focusRing().heightIn(min = 48.dp)
                ) { OneLineText(t("btn_previous"), MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)) }
            }
            if (totalNotes > 0) {
                val isLast = index == totalNotes - 1
                PrimaryButton(t(if (isLast) "notes_finish" else "btn_next"), null, if (isLast) "mark_completed_button" else "note_next", Modifier.weight(1f), onClick = if (isLast) onMarkCompleted else onNext)
            }
        }
    }
}

@Composable
private fun ReaderSettings(paper: Paper, textScale: Float, viewModel: StudyViewModel, t: (String) -> String) {
    Surface(color = paper.background, contentColor = paper.text, border = BorderStroke(1.dp, paper.muted.copy(alpha = 0.3f)), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ValueSlider(
                t("reader_size"), "${Math.round(textScale * 100)}%", textScale, 0.8f..1.8f, steps = 9, tag = "reader_size", ink = paper.text
            ) { viewModel.setReaderTextScale(it) }
            Row(Modifier.selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                papers.forEach { option ->
                    val selected = option.id == paper.id
                    Surface(
                        shape = ControlShape, color = option.background, contentColor = option.text,
                        // Same width of space for the chosen and the other ones, so nothing moves
                        border = BorderStroke(if (selected) 3.dp else 1.dp, if (selected) EmeraldPrimary else Color(0xFF94A3B8)),
                        modifier = Modifier.weight(1f).focusRing().clip(ControlShape).selectable(selected, role = Role.RadioButton) { viewModel.setReaderPaper(option.id) }.testTag("paper_${option.id}")
                    ) {
                        Box(Modifier.heightIn(min = 48.dp).padding(horizontal = 8.dp), contentAlignment = Alignment.Center) { OneLineText(t(option.labelKey), MaterialTheme.typography.bodyMedium) }
                    }
                }
            }
        }
    }
}
