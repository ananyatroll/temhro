package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.border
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
import androidx.compose.ui.platform.LocalContext
import com.example.ads.AdsManager
import com.example.ads.AdsManager.findActivity
import com.example.ui.StudyViewModel
import com.example.ui.SubjectContent
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun ContentPlayView(viewModel: StudyViewModel) {
    val context = LocalContext.current
    val activeSub by viewModel.activeSubject.collectAsState()
    val showStudyOptions by viewModel.showStudyOptionsModal.collectAsState()
    val showTextbookReader by viewModel.showTextbookReader.collectAsState()
    val showModeSelection by viewModel.showModeSelectionModal.collectAsState()
    val showNotes by viewModel.showNotesView.collectAsState()
    val showQuestionsPlay by viewModel.showContentPlayView.collectAsState()
    val isLoading by viewModel.contentLoading.collectAsState()

    androidx.activity.compose.BackHandler(enabled = showQuestionsPlay) {
        viewModel.resetPlayState()
    }
    val showNotesTOC by viewModel.showNotesTableOfContents.collectAsState()
    androidx.activity.compose.BackHandler(enabled = showNotesTOC) {
        viewModel.showNotesTableOfContents.value = false
    }
    androidx.activity.compose.BackHandler(enabled = showNotes) {
        viewModel.showNotesView.value = false
        viewModel.resetPlayState()
    }
    androidx.activity.compose.BackHandler(enabled = showTextbookReader) {
        viewModel.showTextbookReader.value = false
    }

    val notes by viewModel.activeNotes.collectAsState()
    val noteIndex by viewModel.activeNoteIndex.collectAsState()

    val questions by viewModel.activeQuestions.collectAsState()
    val currentQuestionIdx by viewModel.currentQuestionIndex.collectAsState()
    val userAnswers by viewModel.userSelectedAnswers.collectAsState()
    val revealedAnswers by viewModel.revealedAnswers.collectAsState()

    val isTimerActive by viewModel.isTimerActive.collectAsState()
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

    // Root Backdrops / Modals / Active Reading overlays
    Box(modifier = Modifier.fillMaxSize()) {

        // 1. Placeholder in the shape of a question while the questions load
        if (isLoading) {
            Box(Modifier.fillMaxSize().glassPage()) {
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
                onTextbookClick = { viewModel.startTextbook() }
            )
        }

        // 3. Practice / Exam Mode Selection Modal
        if (showModeSelection) {
            PracticeExamModeSelectionModal(
                subject = subject,
                currentLang = currentLang,
                onDismiss = { viewModel.showModeSelectionModal.value = false },
                onPracticeSelect = { viewModel.startSubjectMode("practice") },
                onExamSelect = { viewModel.startSubjectMode("exam") }
            )
        }

        // 3.5 Syllabus Notes Table of Contents / Unit Navigator
        if (showNotesTOC) {
            SyllabusNotesTableOfContents(
                viewModel = viewModel,
                onDismiss = { viewModel.showNotesTableOfContents.value = false }
            )
        }

        // 5. Official Textbook Reader
        if (showTextbookReader) {
            OfficialTextbookScreen(
                subject = subject,
                onClose = { viewModel.showTextbookReader.value = false },
                viewModel = viewModel
            )
        }

        // 4. Notes reader
        if (showNotes && !isLoading) {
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
                    val activity = AdsManager.findActivity(context)
                    if (activity != null) {
                        AdsManager.showInterstitialIfAllowed(activity) {
                            viewModel.resetPlayState()
                        }
                    } else {
                        viewModel.resetPlayState()
                    }
                },
                onMarkCompleted = {
                    viewModel.toggleCompleteSubject(subject.id)
                    val finish = {
                        viewModel.resetPlayState()
                        viewModel.successMessage.value = "success_subject_completed"
                    }
                    val activity = AdsManager.findActivity(context)
                    if (activity != null) AdsManager.showInterstitialIfAllowed(activity) { finish() } else finish()
                }
            )
        }

        // 5. Active Quiz Interactive Arena (Practice or Exam mode)
        if (showQuestionsPlay && !isLoading) {
            val currentQuestion = questions.getOrNull(currentQuestionIdx)
            QuestionsArena(
                subject = subject,
                correctSoFar = questions.count { it.id in revealedAnswers && userAnswers[it.id] == it.correctOption },
                question = currentQuestion,
                index = currentQuestionIdx,
                totalQuestions = questions.size,
                mode = activeExamMode ?: "practice",
                timerSeconds = timerRemaining,
                isTimerActive = isTimerActive,
                selectedAnswers = userAnswers,
                revealedAnswers = revealedAnswers,
                viewModel = viewModel,
                onTimerToggle = { viewModel.togglePauseTimer() },
                onSelectOption = { qId, opt -> viewModel.selectAnswer(qId, opt) },
                onRevealAnswer = { qId -> viewModel.revealAnswer(qId) },
                onPrevious = {
                    if (currentQuestionIdx > 0) {
                        viewModel.currentQuestionIndex.value = currentQuestionIdx - 1
                        viewModel.resetQuestionTimer(120)
                    }
                },
                onNext = {
                    if (currentQuestionIdx < questions.size - 1) {
                        viewModel.currentQuestionIndex.value = currentQuestionIdx + 1
                        viewModel.resetQuestionTimer(120)
                    }
                },
                onSubmit = { viewModel.finishExam() },
                onExit = { viewModel.resetPlayState() }
            )
        }

        // 6. Exam Mode Score Calculation Dialog (Strictly NO Interstitials on Results)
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
    onTextbookClick: () -> Unit
) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    val questionsOnly = setOf(ProductCatalog.familyOf(subject.packageId), ProductCatalog.familyOf(mode)).any { it in setOf("exit_exam", "coc", "uat") }
    val hasTextbook = remember(subject.name) { OfficialTextbookRegistry.getTextbooksForSubject(subject.name).any { it.downloadUrl != null } }

    GlassDialog(onDismiss = onDismiss, growsFrom = remember { TappedCard.bounds }) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            CourseIcon(subject.name)
            Text(subject.name.withoutCourseCode, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black), modifier = Modifier.weight(1f))
            IconAction(Icons.Default.Close, t("btn_close_panel"), modifier = Modifier.testTag("study_options_close"), tint = mutedText, onClick = onDismiss)
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (!questionsOnly) {
            StudyOption(t("opt_syllabus_notes"), Icons.Default.MenuBook, content?.notes, content == null, ::t, "study_option_notes", onNotesClick)
        }
        StudyOption(
            t(if (questionsOnly) "opt_exams_only" else "opt_past_exams"), Icons.Default.Quiz,
            content?.questions, content == null, ::t, "study_option_exams", onExamsClick
        )
        if (!questionsOnly) {
            StudyOption(t("opt_flashcards"), Icons.Default.Layers, content?.flashcards, content == null, ::t, "study_option_flashcards", onFlashcardsClick)
            if (hasTextbook) {
                StudyOption(t("opt_official_textbook"), Icons.Default.AutoStories, null, false, ::t, "study_option_textbook", onTextbookClick)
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
    isCounting: Boolean,
    t: (String) -> String,
    tag: String,
    onClick: () -> Unit
) {
    val isEmpty = count == 0
    Surface(
        onClick = onClick,
        enabled = !isEmpty,
        shape = ControlShape,
        color = glassColor,
        border = glassBorder,
        modifier = Modifier.fillMaxWidth().testTag(tag)
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            IconTile(icon, isMuted = isEmpty)
            Text(
                label,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = if (isEmpty) mutedText else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            when {
                isCounting -> Box(Modifier.size(width = 32.dp, height = 14.dp).skeleton(dark = isDarkSurface))
                isEmpty -> Text(t("status_coming_soon"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                count != null -> Text("$count", style = MaterialTheme.typography.titleMedium, color = mutedText)
            }
        }
    }
}
