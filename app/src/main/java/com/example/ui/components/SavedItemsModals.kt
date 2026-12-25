package com.example.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.material.icons.filled.DeleteOutline
import com.example.ui.theme.CardShape
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.ProductCatalog
import com.example.data.StudySubject
import com.example.data.SubjectNote
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.screens.OfficialTextbookRegistry
import com.example.ui.screens.TextbookEdition
import com.example.ui.theme.accentText
import com.example.ui.theme.mutedText

private class SavedBookPage(val subject: StudySubject, val edition: TextbookEdition, val page: Int)

/** Saved pages of the books that belong to the student's own subjects. */
@Composable
private fun savedBookPages(viewModel: StudyViewModel): List<SavedBookPage> {
    val subjects by viewModel.subjects.collectAsState()
    val saved by viewModel.savedTextbookBookmarksSet.collectAsState()
    return remember(subjects, saved) {
        if (saved.isEmpty()) emptyList()
        else subjects.flatMap { subject ->
            OfficialTextbookRegistry.getTextbooksForSubject(subject.name).flatMap { book ->
                saved.filter { it.startsWith(book.fileName + "_") }
                    .mapNotNull { it.removePrefix(book.fileName + "_").toIntOrNull() }
                    .sorted()
                    .map { SavedBookPage(subject, book, it) }
            }
        }
    }
}

/** Items of the student's own subjects, together with their subject. */
@Composable
private fun <T> ofMySubjects(viewModel: StudyViewModel, items: List<T>, subjectId: (T) -> String): List<Pair<StudySubject, T>> {
    val subjects by viewModel.subjects.collectAsState()
    return remember(subjects, items) {
        val byId = subjects.associateBy { it.id }
        items.mapNotNull { item -> byId[subjectId(item)]?.let { it to item } }.sortedBy { it.first.name }
    }
}

@Composable
private fun SavedPage(
    viewModel: StudyViewModel,
    tag: String,
    title: String,
    count: Int,
    icon: ImageVector,
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val packageId = viewModel.userProgress.collectAsState().value.activePackageId ?: "euee"
    fun t(key: String) = TranslationManager.get(key, lang)
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box {
        Column(Modifier.fillMaxSize().glassPage().testTag(tag)) {
            TopBar(
                title = title,
                subtitle = personal(t(if (count == 0) "saved_none" else "saved_count"), name).replace("{total}", "$count"),
                packageId = packageId,
                icon = icon,
                onBack = onDismiss,
                backLabel = t("btn_back")
            )
            content()
        }
        UndoBar(viewModel.undoOffer.collectAsState().value, ::t, viewModel::undo, viewModel::endUndo, Modifier.align(Alignment.BottomCenter))
        }
    }
}

@Composable
private fun <T> SavedList(rows: List<Pair<StudySubject, T>>, emptyText: String, emptyIcon: ImageVector, emptyAction: String, onEmpty: () -> Unit, key: (T) -> Any, row: @Composable (StudySubject, T) -> Unit) {
    if (rows.isEmpty()) {
        EmptyStudyPage(emptyText, emptyIcon, action = emptyAction, onAction = onEmpty)
        return
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        rows.groupBy { it.first }.forEach { (subject, inSubject) ->
            item(key = "title_${subject.id}") {
                Row(
                    Modifier.animateItem().padding(top = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CourseIcon(subject.name, size = 36.dp)
                    Text(
                        subject.name.withoutCourseCode,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            items(inSubject, key = { key(it.second) }) { (_, item) -> Box(Modifier.animateItem()) { row(subject, item) } }
        }
    }
}

/** A saved thing: tap opens it, holding shows the same actions in words. */
@Composable
private fun HoldCard(t: (String) -> String, onTap: () -> Unit, onRemove: () -> Unit, content: @Composable () -> Unit) {
    var holds by remember { mutableStateOf(false) }
    Surface(shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.focusRing(CardShape).clip(CardShape).tapOrHold(t("more_actions"), onHold = { holds = true }, onTap = onTap)) {
        content()
        ContextMenu(
            holds, { holds = false },
            listOf(MenuAction(Icons.Default.MenuBook, t("btn_open"), "menu_open", onClick = onTap), MenuAction(Icons.Default.DeleteOutline, t("btn_unsave"), "menu_remove", isDanger = true, onClick = onRemove))
        )
    }
}

@Composable
private fun UnsaveButton(label: String, onClick: () -> Unit) {
    IconAction(Icons.Default.Bookmark, label, tint = Color(0xFFD97706), onClick = onClick)
}

@Composable
fun SavedNotesDialog(viewModel: StudyViewModel, onDismiss: () -> Unit, onSelectNote: (SubjectNote) -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val notes by viewModel.savedNotes.collectAsState()
    val rows = ofMySubjects(viewModel, notes) { it.subjectId }
    fun t(key: String) = TranslationManager.get(key, lang)
    SavedPage(viewModel, "saved_notes_dialog", t("saved_notes_title"), rows.size, Icons.Default.MenuBook, onDismiss) {
        SavedList(rows, t("no_saved_notes"), Icons.Default.MenuBook, t("browse_courses"), { viewModel.browseCourses() }, { it.id }) { _, note ->
            fun open() { onSelectNote(note); onDismiss() }
            fun unsave() = viewModel.unsave { viewModel.toggleSaveNote(note.id) }
            HoldCard(::t, onTap = ::open, onRemove = ::unsave) {
                Row(Modifier.fillMaxWidth().padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(note.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                        Text(
                            listOfNotNull(note.gradeLevel.takeIf { it.startsWith("Grade") }, note.unit.takeIf { !it.equals(note.title, true) }).joinToString(" · "),
                            style = MaterialTheme.typography.bodyMedium,
                            color = mutedText,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    UnsaveButton(t("btn_unsave")) { unsave() }
                }
            }
        }
    }
}

@Composable
fun SavedFlashcardsDialog(viewModel: StudyViewModel, onDismiss: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val cards by viewModel.savedFlashcards.collectAsState()
    val rows = ofMySubjects(viewModel, cards) { it.subjectId }
    fun t(key: String) = TranslationManager.get(key, lang)
    SavedPage(viewModel, "saved_flashcards_dialog", t("saved_flashcards_title"), rows.size, Icons.Default.Layers, onDismiss) {
        SavedList(rows, t("no_saved_flashcards"), Icons.Default.Layers, t("browse_courses"), { viewModel.browseCourses() }, { it.id }) { _, card ->
            var showAnswer by remember(card.id) { mutableStateOf(false) }
            SavedAnswerCard(
                question = card.questionText,
                isOpen = showAnswer,
                openLabel = t("btn_show_answer"),
                closeLabel = t("btn_hide_answer"),
                unsaveLabel = t("btn_unsave"),
                onToggle = { showAnswer = !showAnswer },
                onUnsave = { viewModel.unsave { viewModel.toggleSaveFlashcard(card.id) } }
            ) {
                if (showAnswer) Text(card.back, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}

@Composable
fun SavedQuestionsDialog(viewModel: StudyViewModel, onDismiss: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val questions by viewModel.savedQuestions.collectAsState()
    val rows = ofMySubjects(viewModel, questions) { it.subjectId }
    fun t(key: String) = TranslationManager.get(key, lang)
    SavedPage(viewModel, "saved_questions_dialog", t("saved_questions_title"), rows.size, Icons.Default.Quiz, onDismiss) {
        SavedList(rows, t("no_saved_questions"), Icons.Default.Quiz, t("browse_courses"), { viewModel.browseCourses() }, { it.id }) { _, question ->
            var showAnswer by remember(question.id) { mutableStateOf(false) }
            SavedAnswerCard(
                question = question.questionText,
                isOpen = showAnswer,
                openLabel = t("btn_show_answer"),
                closeLabel = t("btn_hide_answer"),
                unsaveLabel = t("btn_unsave"),
                onToggle = { showAnswer = !showAnswer },
                onUnsave = { viewModel.unsave { viewModel.toggleSaveQuestion(question.id) } }
            ) {
                Column(Modifier.padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("A" to question.optionA, "B" to question.optionB, "C" to question.optionC, "D" to question.optionD)
                        .filter { it.second.isNotBlank() }
                        .forEach { (letter, text) ->
                            val isRight = showAnswer && question.correctOption.equals(letter, ignoreCase = true)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    "$letter. $text",
                                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = if (isRight) FontWeight.Bold else FontWeight.Normal),
                                    color = if (isRight) accentText else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                if (isRight) Icon(Icons.Default.Check, contentDescription = null, tint = accentText)
                            }
                        }
                    if (showAnswer && question.explanation.isNotBlank()) {
                        Text(question.explanation, style = MaterialTheme.typography.bodyMedium, color = mutedText)
                    }
                }
            }
        }
    }
}

@Composable
private fun SavedAnswerCard(
    question: String,
    isOpen: Boolean,
    openLabel: String,
    closeLabel: String,
    unsaveLabel: String,
    onToggle: () -> Unit,
    onUnsave: () -> Unit,
    content: @Composable () -> Unit
) {
    Surface(onClick = onToggle, shape = CardShape, color = glassColor, border = glassBorder) {
        Column(Modifier.fillMaxWidth().padding(start = 16.dp, top = 8.dp, bottom = 16.dp, end = 4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    question,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                UnsaveButton(unsaveLabel, onUnsave)
            }
            Column(Modifier.padding(end = 12.dp).animateContentSize(tween(200))) {
                content()
                Text(
                    if (isOpen) closeLabel else openLabel,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = accentText,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
fun SavedTextbookPages(viewModel: StudyViewModel, onDismiss: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val pages = savedBookPages(viewModel)
    fun t(key: String) = TranslationManager.get(key, lang)
    SavedPage(viewModel, "saved_textbooks_dialog", t("saved_books_label"), pages.size, Icons.Default.AutoStories, onDismiss) {
        SavedList(pages.map { it.subject to it }, t("no_saved_books"), Icons.Default.AutoStories, t("browse_courses"), { viewModel.browseCourses() }, { "${it.edition.fileName}_${it.page}" }) { subject, saved ->
            fun open() = viewModel.openSavedTextbookPage(subject, saved.edition.fileName, saved.page)
            fun unsave() = viewModel.unsave { viewModel.toggleSaveTextbookBookmark(saved.edition.fileName, saved.page) }
            HoldCard(::t, onTap = ::open, onRemove = ::unsave) {
                Row(Modifier.fillMaxWidth().padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            t("book_page").replace("{n}", "${saved.page}"),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text("${saved.edition.grade} · ${saved.edition.title}", style = MaterialTheme.typography.bodyMedium, color = mutedText)
                    }
                    UnsaveButton(t("btn_unsave")) { unsave() }
                }
            }
        }
    }
}

/** The student's saved things, by kind. Exam packages only have questions to save. */
@Composable
fun SavedMaterialsPage(viewModel: StudyViewModel, onDismiss: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)
    val packageId = viewModel.userProgress.collectAsState().value.activePackageId ?: "euee"
    val questionsOnly = ProductCatalog.familyOf(packageId) in setOf("exit_exam", "coc", "uat")

    val notes = ofMySubjects(viewModel, viewModel.savedNotes.collectAsState().value) { it.subjectId }.size
    val questions = ofMySubjects(viewModel, viewModel.savedQuestions.collectAsState().value) { it.subjectId }.size
    val cards = ofMySubjects(viewModel, viewModel.savedFlashcards.collectAsState().value) { it.subjectId }.size
    val books = savedBookPages(viewModel).size

    fun open(page: kotlinx.coroutines.flow.MutableStateFlow<Boolean>) {
        viewModel.showSavedMaterialPickerModal.value = false
        page.value = true
    }

    val total = if (questionsOnly) questions else notes + questions + cards + books
    SavedPage(viewModel, "saved_materials_picker_dialog", t("prompt_saved_materials_title"), total, Icons.Default.Bookmark, onDismiss) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (!questionsOnly) SavedKind(t("saved_notes_label"), notes, Icons.Default.MenuBook, "picker_saved_notes") { open(viewModel.showSavedNotesModal) }
            SavedKind(t("saved_exams_label"), questions, Icons.Default.Quiz, "picker_saved_exams") { open(viewModel.showSavedQuestionsModal) }
            if (!questionsOnly) {
                SavedKind(t("saved_flashcards_label"), cards, Icons.Default.Layers, "picker_saved_flashcards") { open(viewModel.showSavedFlashcardsModal) }
                SavedKind(t("saved_books_label"), books, Icons.Default.AutoStories, "picker_saved_textbooks") { open(viewModel.showSavedTextbooksModal) }
            }
        }
    }
}

@Composable
private fun SavedKind(label: String, count: Int, icon: ImageVector, tag: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = CardShape,
        color = glassColor,
        border = glassBorder,
        modifier = Modifier.testTag(tag)
    ) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            IconTile(icon)
            Text(
                label,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Text("$count", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = mutedText)
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = mutedText)
        }
    }
}
