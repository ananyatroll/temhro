package com.example.ui.screens

import com.example.ui.components.Crumb
import com.example.ui.components.Reveal
import com.example.ui.components.SearchBar
import com.example.ui.components.TitleAndNote
import com.example.ui.components.focusRing
import com.example.ui.components.softShadow
import com.example.ui.theme.onBrand
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.ui.theme.CardShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.SubjectNote
import com.example.ui.components.glassBorder
import com.example.ui.components.glassColor
import com.example.ui.components.glassPage
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.ChipRow
import com.example.ui.components.EmptyStudyPage
import com.example.ui.components.ListSkeleton
import com.example.ui.components.ChoiceChip
import com.example.ui.components.TopBar
import com.example.ui.components.personal
import com.example.ui.components.withoutCourseCode
import com.example.ui.theme.accentText
import com.example.ui.theme.mutedText

private val chapterPattern = Regex("""(?:Unit|Chapter)\s*(\d+)\s*[-:]?\s*""", RegexOption.IGNORE_CASE)
private val numberPairPattern = Regex("""\b(\d+)\.\d+""")

internal class NoteChapter(val grade: String, val number: Int, val title: String, val notes: List<SubjectNote>)

/** Notes come in reading order; "Unit 1" of Grade 9 and of Grade 12 are different chapters. */
internal fun chaptersOf(notes: List<SubjectNote>): List<NoteChapter> = notes
    .groupBy { note ->
        val number = chapterPattern.find(note.unit) ?: numberPairPattern.find(note.title) ?: numberPairPattern.find(note.unit) ?: chapterPattern.find(note.title)
        note.gradeLevel to (number?.groupValues?.get(1)?.toIntOrNull() ?: 1)
    }
    .map { (key, inChapter) ->
        val name = inChapter.map { it.unit.replace(chapterPattern, "").trim() }.firstOrNull { it.isNotEmpty() }
        NoteChapter(key.first, key.second, name ?: inChapter.first().title, inChapter)
    }

/** The contents page of a subject's notes. */
@Composable
fun SyllabusNotesTableOfContents(viewModel: StudyViewModel, onDismiss: () -> Unit) {
    val subject = viewModel.activeSubject.collectAsState().value ?: return
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val classLevel by viewModel.studentClassLevel.collectAsState()
    val notes by viewModel.activeNotes.collectAsState()
    val content by viewModel.subjectContent.collectAsState()
    val readIds by viewModel.readNotesSet.collectAsState()
    val lastNoteId by viewModel.lastStudiedNoteId.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)

    // The reader counts notes across all grades, so the shared filter stays open and grades are chosen here
    LaunchedEffect(Unit) { viewModel.selectedGradeFilter.value = "All" }

    val look = packageLook(subject.packageId)
    val chapters = remember(notes) { chaptersOf(notes) }
    val grades = remember(chapters) { chapters.map { it.grade }.distinct() }
    var chosenGrade by remember(subject.id) { mutableStateOf<String?>(null) }
    val grade = chosenGrade ?: grades.firstOrNull { it.isNotBlank() && it in classLevel } ?: grades.firstOrNull()
    val shown = if (grades.size > 1) chapters.filter { it.grade == grade } else chapters
    var openChapter by remember(subject.id, grade) { mutableStateOf<Int?>(null) }
    var search by rememberSaveable(subject.id) { mutableStateOf("") }
    val found = remember(notes, search) { if (search.isBlank()) emptyList() else notes.filter { matchesSearch("${it.title} ${it.unit}", search) } }
    val readCount = notes.count { it.id in readIds }
    fun open(note: SubjectNote) = viewModel.openNoteUnit(notes.indexOf(note))

    Column(Modifier.fillMaxSize().glassPage().testTag("syllabus_notes_toc_screen")) {
        TopBar(
            title = subject.name.withoutCourseCode,
            subtitle = if (notes.isEmpty()) null
                else personal(t("notes_progress"), name).replace("{done}", "$readCount").replace("{total}", "${notes.size}"),
            packageId = subject.packageId,
            courseName = subject.name,
            progress = if (notes.isEmpty()) null else readCount.toFloat() / notes.size,
            onBack = onDismiss,
            backLabel = t("btn_back"),
            crumbs = listOf(Crumb(packageCrumb(subject.packageId, ::t), onDismiss))
        )
        if (notes.isEmpty()) {
            if (content == null || content!!.notes > 0) ListSkeleton(rows = 7, modifier = Modifier.padding(16.dp))
            else EmptyStudyPage(t("notes_empty"), Icons.Default.MenuBook, action = t("browse_courses"), onAction = onDismiss)
            return@Column
        }
        if (notes.size > 8) SearchBar(search, { search = it }, t("notes_search"), t("notes_search_example"), t("btn_clear_search"), "notes_search", Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp))
        if (search.isNotBlank()) {
            if (found.isEmpty()) EmptyStudyPage(t("books_no_match"), Icons.Default.Search, action = t("btn_clear_search")) { search = "" }
            else LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(found, key = { it.id }) { note ->
                    Surface(onClick = { open(note) }, shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.animateItem().fillMaxWidth().focusRing(CardShape)) {
                        TitleAndNote(note.title, note.unit.takeIf { !it.equals(note.title, true) }, Modifier.padding(16.dp))
                    }
                }
            }
            return@Column
        }
        if (grades.size > 1) {
            ChipRow(Modifier.padding(top = 12.dp)) {
                grades.forEach { option -> ChoiceChip(option, option == grade, look.color) { chosenGrade = option } }
            }
        }
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            notes.firstOrNull { it.id == lastNoteId }?.let { last ->
                item {
                    Surface(onClick = { open(last) }, shape = CardShape, color = look.color, contentColor = onBrand, modifier = Modifier.softShadow(CardShape).focusRing(CardShape).testTag("notes_resume")) {
                        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(32.dp))
                            Column(Modifier.weight(1f)) {
                                Text(t("notes_resume"), style = MaterialTheme.typography.bodyMedium)
                                Text(last.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), maxLines = 2, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }
            items(shown, key = { "${it.grade}_${it.number}" }) { chapter ->
                val single = chapter.notes.size == 1
                val isOpen = openChapter == chapter.number
                val readHere = chapter.notes.count { it.id in readIds }
                Surface(shape = CardShape, color = glassColor, border = if (isOpen) BorderStroke(1.dp, look.color) else glassBorder) {
                    Column {
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .clickable { if (single) open(chapter.notes.first()) else openChapter = if (isOpen) null else chapter.number }
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            val done = readHere == chapter.notes.size
                            Box(
                                Modifier.size(44.dp).clip(CircleShape).background(if (done) Color(0xFF047857) else look.color),
                                contentAlignment = Alignment.Center
                            ) {
                                if (done) Icon(Icons.Default.Check, contentDescription = t("notes_read"), tint = Color.White)
                                else Text("${chapter.number}", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black), color = Color.White)
                            }
                            Column(Modifier.weight(1f)) {
                                Text(chapter.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                                if (!single) {
                                    Text(
                                        t("notes_chapter_read").replace("{done}", "$readHere").replace("{total}", "${chapter.notes.size}"),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = mutedText
                                    )
                                }
                            }
                            Icon(
                                if (single) Icons.AutoMirrored.Filled.KeyboardArrowRight else if (isOpen) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = null,
                                tint = mutedText
                            )
                        }
                        Reveal(isOpen && !single) { Column {
                            chapter.notes.forEach { note ->
                                Row(
                                    Modifier.fillMaxWidth().clickable { open(note) }.heightIn(min = 48.dp).padding(start = 72.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(note.title, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f))
                                    if (note.id in readIds) Icon(Icons.Default.Check, contentDescription = t("notes_read"), tint = accentText)
                                }
                            }
                        } }
                    }
                }
            }
        }
    }
}
