package com.example.ui.screens

import com.example.ui.components.StudyClock
import com.example.ui.components.closing
import androidx.activity.compose.BackHandler
import com.example.ui.components.NoScreenshots
import com.example.ui.components.tourSpot
import com.example.ui.components.PageTour
import com.example.ui.components.TourOverlay
import com.example.ui.components.RowIcon
import com.example.ui.components.ListRow
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.data.*
import com.example.ui.StudyViewModel
import com.example.ui.SubjectContent
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun ContentPlayView(viewModel: StudyViewModel) {
    val activeSub by viewModel.activeSubject.collectAsState()
    val showStudyOptions by viewModel.showStudyOptionsModal.collectAsState()
    val showTextbookReader by viewModel.showTextbookReader.collectAsState()
    val showModeSelection by viewModel.showModeSelectionModal.collectAsState()
    val showNotes by viewModel.showNotesView.collectAsState()
    val showQuestionsPlay by viewModel.showContentPlayView.collectAsState()
    val isLoading by viewModel.contentLoading.collectAsState()

    val showNotesTOC by viewModel.showNotesTableOfContents.collectAsState()

    val notes by viewModel.activeNotes.collectAsState()
    val noteIndex by viewModel.activeNoteIndex.collectAsState()

    val questions by viewModel.activeQuestions.collectAsState()
    val currentQuestionIdx by viewModel.currentQuestionIndex.collectAsState()
    val userAnswers by viewModel.userSelectedAnswers.collectAsState()
    val revealedAnswers by viewModel.revealedAnswers.collectAsState()

    val timerRemaining by viewModel.timerRemainingSeconds.collectAsState()
    val activeExamMode by viewModel.activeExamMode.collectAsState()
    val showResultsModal by viewModel.showScoreResultModal.collectAsState()

    val showFreeTrialPaywall by viewModel.showFreeTrialPaywall.collectAsState()
    val paywallPackageId by viewModel.paywallPackageIdForUpgrade.collectAsState()
    val showPaymentForm by viewModel.showPaymentVerificationScreen.collectAsState()

    if (showFreeTrialPaywall) {
        FreeTrialPaywallDialog(
            packageId = paywallPackageId ?: "euee",
            viewModel = viewModel,
            onDismiss = { viewModel.showFreeTrialPaywall.value = false }
        )
    }

    if (showPaymentForm) {
        SleekPaymentVerificationScreen(
            viewModel = viewModel,
            onClose = { viewModel.showPaymentVerificationScreen.value = false }
        )
    }

    // Saved Items Modals (Accessible globally from sidebar or study view)
    val showSavedPicker by viewModel.showSavedMaterialPickerModal.collectAsState()
    val currentLang by viewModel.currentLanguage.collectAsState()
    if (showSavedPicker) SavedMaterialsPage(viewModel) { viewModel.showSavedMaterialPickerModal.value = false }

    val showSavedNotes by viewModel.showSavedNotesModal.collectAsState()
    if (showSavedNotes) {
        SavedNotesDialog(
            viewModel = viewModel,
            onDismiss = { viewModel.showSavedNotesModal.value = false },
            onSelectNote = { selectedNote ->
                viewModel.openSavedNote(selectedNote)
            }
        )
    }

    val showSavedQuestions by viewModel.showSavedQuestionsModal.collectAsState()
    if (showSavedQuestions) {
        SavedQuestionsDialog(
            viewModel = viewModel,
            onDismiss = { viewModel.showSavedQuestionsModal.value = false }
        )
    }

    val showSavedCards by viewModel.showSavedFlashcardsModal.collectAsState()
    if (showSavedCards) {
        SavedFlashcardsDialog(
            viewModel = viewModel,
            onDismiss = { viewModel.showSavedFlashcardsModal.value = false }
        )
    }

    if (viewModel.showSavedTextbooksModal.collectAsState().value) {
        SavedTextbookPages(viewModel) { viewModel.showSavedTextbooksModal.value = false }
    }

    if (activeSub == null) return

    val subject = activeSub!!

    if (showNotes || showNotesTOC || showQuestionsPlay || showResultsModal) NoScreenshots()

    // Root Backdrops / Modals / Active Reading overlays
    Box(modifier = Modifier.fillMaxSize()) {

        // 1. Placeholder in the shape of a question while the questions load
        // Each page has its own back handler: the page that opened last is the one that goes back
        if (isLoading) {
            BackHandler { viewModel.resetPlayState() }
            Box(Modifier.fillMaxSize().studyPage()) {
                QuestionSkeleton()
            }
        }

        // 2. Subject Detail/Study Options Modal
        if (showStudyOptions) {
            val activeMode by viewModel.activeMode.collectAsState()
            SubjectDetailModal(
                subject = subject,
                mode = activeMode,
                currentLang = currentLang,
                content = viewModel.subjectContent.collectAsState().value,
                onDismiss = { viewModel.showStudyOptionsModal.value = false },
                onNotesClick = { viewModel.startNotes() },
                onExamsClick = { viewModel.initiateModeSelection() },
                onFlashcardsClick = { viewModel.startFlashcards() },
                onTextbookClick = { viewModel.startTextbook() },
                overlay = { TourOverlay(viewModel) }
            )
        }

        // 3. Practice / Exam Mode Selection Modal
        if (showModeSelection) {
            PracticeExamModeSelectionModal(
                subject = subject,
                currentLang = currentLang,
                grades = viewModel.questionGrades.collectAsState().value,
                grade = viewModel.studyGrade.collectAsState().value,
                onGrade = viewModel::chooseStudyGrade,
                units = if (subject.packageId == "exit_exam") emptyList() else viewModel.questionUnits.collectAsState().value, // its courses are chosen on the home page
                unit = viewModel.questionUnit.collectAsState().value,
                onUnit = { viewModel.questionUnit.value = it },
                onDismiss = { viewModel.showModeSelectionModal.value = false },
                onPracticeSelect = { viewModel.startSubjectMode("practice") },
                onExamSelect = { viewModel.showModeSelectionModal.value = false; viewModel.showExamStart.value = true },
                course = viewModel.exitCourse.collectAsState().value,
                stoppedAt = viewModel.studyPlaces.collectAsState().value[StudyPlace.keyOf(subject.id, "questions")]?.number,
                onContinue = viewModel::resumePractice,
                overlay = {
                    val hasChoices = viewModel.questionGrades.collectAsState().value.isNotEmpty() || (subject.packageId != "exit_exam" && viewModel.questionUnits.collectAsState().value.isNotEmpty())
                    if (viewModel.subjectContent.collectAsState().value != null) PageTour(viewModel, "mode", listOfNotNull("mode_choose".takeIf { hasChoices }, "mode_practice", "mode_exam"))
                }
            )
        }

        if (viewModel.showExamStart.collectAsState().value) ExamStartPopup(
            subject, viewModel.examSizeChoices.collectAsState().value, currentLang, onDismiss = { viewModel.showExamStart.value = false }
        ) { size -> viewModel.startSubjectMode("exam", size) }

        // 3.5 Syllabus Notes Table of Contents / Unit Navigator
        if (showNotesTOC) {
            BackHandler { viewModel.showNotesTableOfContents.value = false }
            SyllabusNotesTableOfContents(
                viewModel = viewModel,
                onDismiss = { viewModel.showNotesTableOfContents.value = false }
            )
        }

        // 5. Official Textbook Reader
        if (showTextbookReader) {
            BackHandler { viewModel.showTextbookReader.value = false }
            OfficialTextbookScreen(
                subject = subject,
                onClose = { viewModel.showTextbookReader.value = false },
                viewModel = viewModel
            )
        }

        // 4. Notes reader
        if (showNotes) BackHandler { viewModel.resetPlayState() }
        if (showNotes && notes.isEmpty() && viewModel.subjectContent.collectAsState().value?.notes != 0) {
            TextSkeleton(lines = 18, modifier = Modifier.fillMaxSize().studyPage().padding(24.dp))
        } else if (showNotes && !isLoading) {
            val currentNote = notes.getOrNull(noteIndex)
            NotesReader(
                subject = subject,
                note = currentNote,
                index = noteIndex,
                totalNotes = notes.size,
                viewModel = viewModel,
                onBack = {
                    if (noteIndex > 0) {
                        viewModel.activeNoteIndex.value = noteIndex - 1
                    }
                },
                onNext = {
                    if (noteIndex < notes.size - 1) {
                        viewModel.activeNoteIndex.value = noteIndex + 1
                    }
                },
                onClose = {
                    viewModel.resetPlayState()
                },
                onMarkCompleted = {
                    viewModel.toggleCompleteSubject(subject.id)
                    viewModel.resetPlayState()
                    viewModel.successMessage.value = "success_subject_completed"
                }
            )
        }

        // 5. Active Quiz Interactive Arena (Practice or Exam mode)
        if (showQuestionsPlay && !isLoading) {
            if (activeExamMode != "review") StudyClock(viewModel, "questions", subject)
            val currentQuestion = questions.getOrNull(currentQuestionIdx)
            QuestionsArena(
                subject = subject,
                correctSoFar = questions.count { it.id in revealedAnswers && userAnswers[it.id] == it.correctOption },
                question = currentQuestion,
                index = currentQuestionIdx,
                totalQuestions = questions.size,
                mode = activeExamMode ?: "practice",
                timerSeconds = timerRemaining,
                selectedAnswers = userAnswers,
                revealedAnswers = revealedAnswers,
                viewModel = viewModel,
                onSelectOption = { qId, opt -> viewModel.selectAnswer(qId, opt) },
                onPrevious = { viewModel.goToQuestion(currentQuestionIdx - 1) },
                onNext = { viewModel.goToQuestion(currentQuestionIdx + 1) },
                onSubmit = { viewModel.finishExam() },
                onExit = {
                    viewModel.stopTimer()
                    viewModel.resetPlayState()
                }
            )
        }

        // 6. Exam Mode Score Calculation Dialog
        if (showResultsModal) {
            val correctCount by viewModel.correctAnswersCount.collectAsState()
            val totalCount by viewModel.questionsCount.collectAsState()
            val pctScore by viewModel.calculatedScorePercent.collectAsState()

            ScoreResultModal(
                percent = pctScore,
                correct = correctCount,
                total = totalCount,
                name = viewModel.studentName.collectAsState().value,
                currentLang = currentLang,
                isTimeUp = viewModel.examTimeIsUp.collectAsState().value,
                open = viewModel.openQuestionsCount.collectAsState().value,
                answers = questions.map { question -> userAnswers[question.id]?.let { it.equals(question.correctOption, ignoreCase = true) } },
                onReview = viewModel::reviewExam,
                onDismiss = {
                    viewModel.showScoreResultModal.value = false
                    viewModel.resetPlayState()
                }
            )
        }

    }
}

/** What a subject offers: notes, questions, cards and books. */
@Composable
fun SubjectDetailModal(
    subject: StudySubject,
    mode: String,
    content: SubjectContent?,
    currentLang: String = "en",
    onDismiss: () -> Unit,
    onNotesClick: () -> Unit,
    onExamsClick: () -> Unit,
    onFlashcardsClick: () -> Unit,
    onTextbookClick: () -> Unit,
    overlay: @Composable () -> Unit = {}
) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    val questionsOnly = setOf(ProductCatalog.familyOf(subject.packageId), ProductCatalog.familyOf(mode)).any { it in setOf("exit_exam", "coc", "uat") }
    val hasTextbook = remember(subject.name) { OfficialTextbookRegistry.booksFor(subject).isNotEmpty() }

    PopupCard(onDismiss = onDismiss, overlay = overlay) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            CourseIcon(subject.name)
            Text(subject.name.withoutCourseCode, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.weight(1f))
            IconAction(Icons.Default.Close, t("btn_close_panel"), modifier = Modifier.testTag("study_options_close"), tint = mutedText, onClick = closing(onDismiss))
        }
        Column {
        if (!questionsOnly) {
            StudyOption(t("opt_syllabus_notes"), Icons.Default.MenuBook, content?.notes, ::t, "study_option_notes", Modifier.tourSpot("notes"), onNotesClick)
        }
        StudyOption(
            t(if (questionsOnly) "opt_exams_only" else "opt_past_exams"), Icons.Default.Quiz,
            content?.questions, ::t, "study_option_exams", Modifier.tourSpot("exams"), onExamsClick
        )
        if (!questionsOnly) {
            StudyOption(t("opt_flashcards"), Icons.Default.Layers, content?.flashcards, ::t, "study_option_flashcards", Modifier.tourSpot("cards"), onFlashcardsClick)
            if (hasTextbook) {
                StudyOption(t("opt_official_textbook"), Icons.Default.AutoStories, null, ::t, "study_option_textbook", Modifier.tourSpot("book"), onTextbookClick)
            }
        }
        }
    }
}

/** An option with nothing behind it says "coming soon" and cannot be opened. */
@Composable
private fun StudyOption(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    count: Int?,
    t: (String) -> String,
    tag: String,
    modifier: Modifier,
    onClick: () -> Unit
) {
    val isEmpty = count == 0
    ListRow(label, if (isEmpty) t("status_coming_soon") else null, tag, onClick, modifier, enabled = !isEmpty, side = 0.dp, start = { RowIcon(icon, isMuted = isEmpty) })
}
