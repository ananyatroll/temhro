package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
        val currentLang by viewModel.currentLanguage.collectAsState()
        FreeTrialPaywallDialog(
            packageId = paywallPackageId ?: "freshman_natural",
            currentLang = currentLang,
            viewModel = viewModel,
            onDismiss = { viewModel.showFreeTrialPaywall.value = false },
            onUpgradePremium = {
                viewModel.showFreeTrialPaywall.value = false
                viewModel.showPaymentVerificationScreen.value = true
            }
        )
    }

    if (showPaymentForm) {
        val progress by viewModel.userProgress.collectAsState()
        val pkgId = paywallPackageId ?: progress.activePackageId ?: "euee"
        val pkgName = when(pkgId) {
            "euee" -> "EUEE Prep"
            "freshman_natural" -> "Natural Science Freshman"
            "freshman_social" -> "Social Science Freshman"
            "aau_uat" -> "AAU UAT"
            "uat_aastu_astu" -> "AASTU & ASTU UAT"
            "uat_all", "uat_bundle" -> "All UAT Exams"
            "department" -> "University Department"
            "exit_exam" -> "Exit Exam"
            else -> "Study Package"
        }
        SleekPaymentVerificationScreen(
            packageId = pkgId,
            packageName = pkgName,
            viewModel = viewModel,
            onClose = { viewModel.showPaymentVerificationScreen.value = false }
        )
    }

    // Saved Items Modals (Accessible globally from sidebar or study view)
    val showSavedPicker by viewModel.showSavedMaterialPickerModal.collectAsState()
    val currentLang by viewModel.currentLanguage.collectAsState()
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
    val savedNotesSet by viewModel.savedNotesSet.collectAsState()
    val savedQuestionsSet by viewModel.savedQuestionsSet.collectAsState()
    val savedFlashcardsSet by viewModel.savedFlashcardsSet.collectAsState()
    val savedTextbookBookmarks by viewModel.savedTextbookBookmarksSet.collectAsState()
    val savedTextbookCount = savedTextbookBookmarks.size

    val userProgressState by viewModel.userProgress.collectAsState()
    val activePkg = userProgressState.activePackageId ?: "freshman_natural"
    val isPkgQuestionsOnly = activePkg in listOf("exit_exam", "coc", "aau_uat", "uat_aastu_astu", "uat_all")
            || activePkg.startsWith("uat")
            || activePkg.startsWith("coc")
            || (activeSub?.packageId in listOf("exit_exam", "coc", "aau_uat", "uat_aastu_astu", "uat_all"))
            || (activeSub?.packageId?.startsWith("uat") == true)
            || (activeSub?.packageId?.startsWith("coc") == true)

    val allNotes by viewModel.savedNotes.collectAsState()
    val allQuestions by viewModel.savedQuestions.collectAsState()
    val allFlashcards by viewModel.savedFlashcards.collectAsState()
    val subjectsList by viewModel.subjects.collectAsState()
    
    val scopedNotesCount = remember(savedNotesSet, allNotes, subjectsList) {
        val validSubjectIds = subjectsList.map { it.id }.toSet()
        allNotes.count { savedNotesSet.contains(it.id) && validSubjectIds.contains(it.subjectId) }
    }
    
    val scopedQuestionsCount = remember(savedQuestionsSet, allQuestions, subjectsList) {
        val validSubjectIds = subjectsList.map { it.id }.toSet()
        allQuestions.count { savedQuestionsSet.contains(it.id) && validSubjectIds.contains(it.subjectId) }
    }
    
    val scopedFlashcardsCount = remember(savedFlashcardsSet, allFlashcards, subjectsList) {
        val validSubjectIds = subjectsList.map { it.id }.toSet()
        allFlashcards.count { savedFlashcardsSet.contains(it.id) && validSubjectIds.contains(it.subjectId) }
    }

    if (showSavedPicker) {
        SavedMaterialPickerModal(
            subjectName = activeSub?.name,
            savedNotesCount = scopedNotesCount,
            savedQuestionsCount = scopedQuestionsCount,
            savedFlashcardsCount = scopedFlashcardsCount,
            currentLang = currentLang,
            isDarkTheme = isDarkTheme,
            isQuestionsOnlyPackage = isPkgQuestionsOnly,
            onDismiss = { viewModel.showSavedMaterialPickerModal.value = false },
            onSelectNotes = {
                viewModel.showSavedMaterialPickerModal.value = false
                viewModel.showSavedNotesModal.value = true
            },
            onSelectExams = {
                viewModel.showSavedMaterialPickerModal.value = false
                viewModel.showSavedQuestionsModal.value = true
            },
            onSelectFlashcards = {
                viewModel.showSavedMaterialPickerModal.value = false
                viewModel.showSavedFlashcardsModal.value = true
            },
            savedTextbookBookmarksCount = savedTextbookCount,
            onSelectTextbook = {
                viewModel.showSavedMaterialPickerModal.value = false
                viewModel.startTextbook()
            }
        )
    }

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

    if (activeSub == null) return

    val subject = activeSub!!

    // Root Backdrops / Modals / Active Reading overlays
    Box(modifier = Modifier.fillMaxSize()) {

        // 1. Placeholder in the shape of a question while the questions load
        if (isLoading) {
            Surface(color = ReaderBgDark, modifier = Modifier.fillMaxSize()) {
                QuestionSkeleton(Modifier.windowInsetsPadding(WindowInsets.statusBars))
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
                subjectName = subject.name,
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
                subjectName = subject.name,
                onClose = { viewModel.showTextbookReader.value = false },
                viewModel = viewModel
            )
        }

        // 4. Sleek Dark-Themed Notes Reader View
        if (showNotes && !isLoading) {
            val currentNote = notes.getOrNull(noteIndex)
            DarkThemedNotesReader(
                subjectName = subject.name,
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
                subjectName = subject.name,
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
                onDismiss = {
                    viewModel.showScoreResultModal.value = false
                    viewModel.resetPlayState()
                }
            )
        }

    }
}

@Composable
private fun StudyOptionButton(
    labelKey: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    count: Int?,
    isCounting: Boolean,
    currentLang: String,
    tag: String,
    onClick: () -> Unit
) {
    val isEmpty = count == 0
    Button(
        onClick = onClick,
        enabled = !isEmpty,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .testTag(tag),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = EmeraldButton,
            contentColor = Color.White,
            disabledContainerColor = Color(0xFF1E293B),
            disabledContentColor = TextMuted
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null)
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                TranslationManager.get(labelKey, currentLang),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            if (count != null) {
                Text(
                    if (isEmpty) TranslationManager.get("status_coming_soon", currentLang) else count.toString(),
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(start = 8.dp)
                )
            } else if (isCounting) {
                Spacer(Modifier.padding(start = 8.dp).size(width = 32.dp, height = 14.dp).skeleton(dark = true))
            }
        }
    }
}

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
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .border(
                    width = 1.5.dp,
                    brush = Brush.linearGradient(
                        listOf(Color.White.copy(alpha = 0.5f), if (mode == "exit_exam") Color(0xFFDC2626).copy(alpha = 0.5f) else EmeraldPrimary.copy(alpha = 0.5f))
                    ),
                    shape = ChamferedCardShape
                ),
            shape = ChamferedCardShape,
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A).copy(alpha = 0.96f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Circular duotone icon
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(HexagonChamferShape)
                        .background(if (mode == "exit_exam") Color(0xFFDC2626).copy(alpha = 0.15f) else EmeraldPrimary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    DuotoneIcon(name = subject.icon, isActive = true, modifier = Modifier.size(28.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = subject.name,
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))

                val hasTextbook = remember(subject.name) { OfficialTextbookRegistry.getTextbooksForSubject(subject.name).any { it.downloadUrl != null } }
                val isQuestionsOnlyPackage = subject.packageId in listOf("exit_exam", "coc", "aau_uat", "uat_aastu_astu")
                        || mode in listOf("exit_exam", "coc", "aau_uat", "uat_aastu_astu")
                        || subject.packageId.startsWith("coc")
                        || subject.packageId.startsWith("uat")
                        || mode.startsWith("uat")
                        || mode.startsWith("coc")

                // An option with nothing behind it is shown as "coming soon" instead of opening an empty page
                if (!isQuestionsOnlyPackage) {
                    StudyOptionButton("opt_syllabus_notes", Icons.Default.MenuBook, content?.notes, content == null, currentLang, "study_option_notes", onNotesClick)
                }
                StudyOptionButton(
                    if (isQuestionsOnlyPackage) "opt_exams_only" else "opt_past_exams",
                    Icons.Default.Timer, content?.questions, content == null, currentLang, "study_option_exams", onExamsClick
                )
                if (!isQuestionsOnlyPackage) {
                    StudyOptionButton("opt_flashcards", Icons.Default.Layers, content?.flashcards, content == null, currentLang, "study_option_flashcards", onFlashcardsClick)
                    if (hasTextbook) {
                        StudyOptionButton("opt_official_textbook", Icons.Default.MenuBook, null, false, currentLang, "study_option_textbook", onTextbookClick)
                    }
                }

                // Dismiss Button
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 14.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Text(TranslationManager.get("btn_close_panel", currentLang))
                }
            }
        }
    }
}

@Composable
fun PracticeExamModeSelectionModal(
    subjectName: String,
    onDismiss: () -> Unit,
    onPracticeSelect: () -> Unit,
    onExamSelect: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .border(
                    width = 1.5.dp,
                    brush = Brush.linearGradient(listOf(Color.White.copy(alpha = 0.5f), HolographicAqua.copy(alpha = 0.5f))),
                    shape = ChamferedCardShape
                ),
            shape = ChamferedCardShape,
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A).copy(alpha = 0.96f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Choose Your Mode",
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White
                )
                Text(
                    text = "Assessment style for $subjectName",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMuted,
                    modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
                )

                // Practice Mode Button: calming blue, no timer
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .border(
                            width = 1.dp,
                            brush = Brush.linearGradient(listOf(Color.White.copy(alpha = 0.4f), Color(0xFF3B82F6).copy(alpha = 0.4f))),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .pressBounce()
                        .clickable(onClick = onPracticeSelect)
                        .testTag("practice_mode_select_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E3A8A).copy(alpha = 0.7f)) // Deep blue glass
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF3B82F6).copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.MenuBook, contentDescription = null, tint = Color(0xFF60A5FA))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("Practice Mode", style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                            Text("Quiet, No timer. Great for untimed, focused conceptual learning and review.", style = MaterialTheme.typography.labelSmall, color = Color(0xFF93C5FD))
                        }
                    }
                }

                // Exam Mode Button: intense red, with timer
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .border(
                            width = 1.dp,
                            brush = Brush.linearGradient(listOf(Color.White.copy(alpha = 0.4f), Color(0xFFEF4444).copy(alpha = 0.6f))),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .clickable(onClick = onExamSelect)
                        .testTag("exam_mode_select_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF7F1D1D).copy(alpha = 0.7f)) // Deep red glass
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color.Red.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Timer, contentDescription = null, tint = Color(0xFFFCA5A5))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("Exam Mode", style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                            Text("Online - With timer. 120s countdown. Simulates real EUEE pressure with scoring.", style = MaterialTheme.typography.labelSmall, color = Color(0xFFFCA5A5))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Text("Go Back")
                }
            }
        }
    }
}

@Composable
fun DarkThemedNotesReader(
    subjectName: String,
    note: SubjectNote?,
    index: Int,
    totalNotes: Int,
    viewModel: StudyViewModel,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onClose: () -> Unit,
    onMarkCompleted: () -> Unit
) {
    val selectedGrade by viewModel.selectedGradeFilter.collectAsState()
    val currentLang by viewModel.currentLanguage.collectAsState()
    val isSatCourse = subjectName.contains("SAT", ignoreCase = true) || subjectName.contains("Aptitude", ignoreCase = true)
    val context = LocalContext.current

    // Theme palette switcher: "dark", "warm_sepia", "clean_paper"
    var notesTheme by remember { mutableStateOf("dark") }
    val readerBg = when (notesTheme) {
        "warm_sepia" -> Color(0xFFFBF0D9)
        "clean_paper" -> Color(0xFFFAFAFA)
        else -> ReaderBgDark
    }
    val readerTextColor = when (notesTheme) {
        "warm_sepia" -> Color(0xFF432818)
        "clean_paper" -> Color(0xFF18181B)
        else -> Color.White
    }

    // Date-based locking check
    val isLockedByDate = remember(note?.id) {
        val releaseDate = note?.releaseDate
        if (releaseDate.isNullOrBlank()) {
            false // No release date set, always available
        } else {
            try {
                val today = java.time.LocalDate.now()
                val release = java.time.LocalDate.parse(releaseDate)
                today.isBefore(release)
            } catch (e: Exception) {
                false // Invalid date format, treat as available
            }
        }
    }

    // Access logging
    LaunchedEffect(note?.id) {
        note?.let {
            viewModel.markNoteAsRead(it.id)
            // Log access timestamp
            val prefs = context.getSharedPreferences("note_access_log", android.content.Context.MODE_PRIVATE)
            val logKey = "accessed_${it.id}"
            val currentTime = java.time.LocalDateTime.now().toString()
            val existingLog = prefs.getString(logKey, "")
            val newLog = if (existingLog.isNullOrBlank()) currentTime else "$existingLog|$currentTime"
            prefs.edit().putString(logKey, newLog).apply()
            // Increment access count
            val countKey = "count_${it.id}"
            val currentCount = prefs.getInt(countKey, 0)
            prefs.edit().putInt(countKey, currentCount + 1).apply()
        }
    }

    Surface(
        color = readerBg,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .windowInsetsPadding(WindowInsets.statusBars)
        ) {
            val savedNotesSet by viewModel.savedNotesSet.collectAsState()
            val isSaved = note != null && savedNotesSet.contains(note.id)

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = subjectName.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (notesTheme == "dark") HolographicAqua else EmeraldDark,
                            fontWeight = FontWeight.Black
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = note?.unit ?: "Unit 1",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        ),
                        color = readerTextColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Theme Palette Switcher
                    IconButton(
                        onClick = {
                            notesTheme = when (notesTheme) {
                                "dark" -> "warm_sepia"
                                "warm_sepia" -> "clean_paper"
                                else -> "dark"
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Palette,
                            contentDescription = "Theme palette",
                            tint = readerTextColor
                        )
                    }

                    // Save note button
                    IconButton(
                        onClick = {
                            if (note != null) {
                                viewModel.toggleSaveNote(note.id)
                            }
                        },
                        modifier = Modifier.testTag("note_bookmark_btn_${note?.id ?: "temp"}")
                    ) {
                        Icon(
                            imageVector = if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Save note",
                            tint = if (isSaved) GoldAccent else readerTextColor
                        )
                    }

                    Spacer(modifier = Modifier.width(4.dp))
                    IconButton(onClick = onClose) {
                        Icon(Icons.Default.Close, contentDescription = "Close Note", tint = readerTextColor)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Progress bar
            LinearProgressIndicator(
                progress = if (totalNotes > 0) (index + 1).toFloat() / totalNotes else 0f,
                color = HolographicAqua,
                trackColor = if (notesTheme == "dark") Color.DarkGray else Color(0xFFE2E8F0),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Content space
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                if (note != null) {
                    if (isLockedByDate) {
                        // Date-locked content
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Locked",
                                    tint = GoldAccent,
                                    modifier = Modifier.size(64.dp)
                                )
                                Text(
                                    text = "Content Locked",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = readerTextColor,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "This note will be available on ${note.releaseDate}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (notesTheme == "dark") Color.Gray else Color(0xFF64748B),
                                    textAlign = TextAlign.Center
                                )
                                val daysRemaining = try {
                                    val today = java.time.LocalDate.now()
                                    val release = java.time.LocalDate.parse(note.releaseDate)
                                    java.time.temporal.ChronoUnit.DAYS.between(today, release)
                                } catch (e: Exception) { 0 }
                                if (daysRemaining > 0) {
                                    Surface(
                                        color = GoldAccent.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = "$daysRemaining day${if (daysRemaining > 1) "s" else ""} remaining",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = GoldAccent,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        // Normal Markdown content display
                        Text(
                            text = note.title,
                            style = MaterialTheme.typography.displayMedium,
                            color = readerTextColor,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        com.example.ui.tools.ui.TamheroMarkdownView(
                            text = note.content,
                            isDark = notesTheme == "dark",
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (selectedGrade != "All") "No notes found for $selectedGrade." else "No notes loaded.",
                            color = if (notesTheme == "dark") Color.Gray else Color(0xFF64748B),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Navigation bottom chevrons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    enabled = index > 0,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(if (index > 0) (if (notesTheme == "dark") CardBgDark else Color(0xFFE2E8F0)) else Color.Transparent)
                ) {
                    Icon(
                        Icons.Default.ChevronLeft,
                        contentDescription = "Previous note",
                        tint = if (index > 0) EmeraldPrimary else Color.Gray,
                        modifier = Modifier.size(32.dp)
                    )
                }

                // If on final note unit, show complete subject button!
                if (index == totalNotes - 1) {
                    Button(
                        onClick = onMarkCompleted,
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldButton),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("mark_completed_button")
                    ) {
                        Text("Complete & Exit", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Text(
                        text = "${index + 1} OF $totalNotes UNITS",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (notesTheme == "dark") Color.Gray else Color(0xFF64748B),
                        fontWeight = FontWeight.Bold
                    )
                }

                IconButton(
                    onClick = onNext,
                    enabled = index < totalNotes - 1,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(if (index < totalNotes - 1) (if (notesTheme == "dark") CardBgDark else Color(0xFFE2E8F0)) else Color.Transparent)
                ) {
                    Icon(
                        Icons.Default.ChevronRight,
                        contentDescription = "Next note",
                        tint = if (index < totalNotes - 1) EmeraldPrimary else Color.Gray,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun QuestionsArena(
    subjectName: String,
    question: ExamQuestion?,
    index: Int,
    totalQuestions: Int,
    mode: String,
    timerSeconds: Int,
    isTimerActive: Boolean,
    selectedAnswers: Map<String, String>,
    revealedAnswers: Set<String>,
    viewModel: StudyViewModel,
    onTimerToggle: () -> Unit,
    onSelectOption: (String, String) -> Unit,
    onRevealAnswer: (String) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSubmit: () -> Unit,
    onExit: () -> Unit
) {
    val isExam = mode == "exam"
    val chosenOption = selectedAnswers[question?.id ?: ""]
    val isAnswerRevealed = revealedAnswers.contains(question?.id ?: "")
    val savedQuestionsSet by viewModel.savedQuestionsSet.collectAsState()
    val isCurrentQuestionSaved = question != null && savedQuestionsSet.contains(question.id)

    Surface(
        color = ReaderBgDark,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .windowInsetsPadding(WindowInsets.statusBars)
        ) {
            // Header / Mode Indicator Panel
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = subjectName.uppercase() + " ASSESS",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isExam) Color.Red else HolographicAqua,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = "Question ${index + 1} of $totalQuestions",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {


                    // Save Question Button
                    IconButton(
                        onClick = {
                            if (question != null) {
                                viewModel.toggleSaveQuestion(question.id)
                            }
                        },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = if (isCurrentQuestionSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Save question",
                            tint = if (isCurrentQuestionSaved) GoldAccent else Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    // If exam, count timer active click and blink
                    if (isExam) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF7F1D1D)) // deep red
                                .clickable(onClick = onTimerToggle)
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = if (isTimerActive) Icons.Default.PauseCircle else Icons.Default.PlayCircle,
                                contentDescription = "Pause assessment", 
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${timerSeconds}s",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Black
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF1E3A8A))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("PRACTICE", color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Close X out
                    IconButton(onClick = onExit, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Default.Close, contentDescription = "Exit Quiz", tint = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Body
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                if (question != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 20.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardBgDark)
                    ) {
                        Text(
                            text = question.questionText,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            lineHeight = 26.sp,
                            modifier = Modifier.padding(16.dp)
                        )
                    }

                    // Options Grid Cards
                    val opts = listOf(
                        "A" to question.optionA,
                        "B" to question.optionB,
                        "C" to question.optionC,
                        "D" to question.optionD
                    )

                    opts.forEach { (letter, valText) ->
                        val isSelected = chosenOption == letter
                        
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .clickable { onSelectOption(question.id, letter) }
                                .border(
                                    1.dp,
                                    if (isSelected) EmeraldPrimary else Color.Transparent,
                                    RoundedCornerShape(12.dp)
                                ),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) EmeraldDark.copy(alpha = 0.25f) else Color(0xFF1E293B)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Circular alphabet
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(if (isSelected) EmeraldPrimary else Color.DarkGray),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = letter,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Text(
                                    text = valText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.White
                                )
                            }
                        }
                    }

                    // Reveal Answer button (For Practice Mode)
                    if (!isExam) {
                        Spacer(modifier = Modifier.height(20.dp))
                        if (!isAnswerRevealed) {
                            Button(
                                onClick = { onRevealAnswer(question.id) },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("reveal_answer_button"),
                                colors = ButtonDefaults.buttonColors(containerColor = IndigoActive)
                            ) {
                                Text("Reveal Correct Answer", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            // Revealed layout with holographic shimmering
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, HolographicAqua, RoundedCornerShape(12.dp)),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Verified, contentDescription = null, tint = EmeraldPrimary)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "Correct Option: ${question.correctOption}",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = EmeraldPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = question.explanation,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextLight,
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }
                    }

                } else {
                    Text("No question packets.", color = Color.Gray)
                }
            }

            // Bottom Navigation Chevrons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onPrevious,
                    enabled = index > 0,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, if (index > 0) Color.White else Color.DarkGray)
                ) {
                    Text("Previous", color = if (index > 0) Color.White else Color.DarkGray)
                }

                if (index == totalQuestions - 1) {
                    Button(
                        onClick = onSubmit,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldButton),
                        modifier = Modifier.testTag("submit_exam_button")
                    ) {
                        Text("Finish Exam", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Button(
                        onClick = onNext,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldButton)
                    ) {
                        Text("Next Question")
                    }
                }
            }
        }
    }
}

@Composable
fun ScoreResultModal(
    percent: Int,
    correct: Int,
    total: Int,
    onDismiss: () -> Unit
) {
    val shownPercent = remember { Animatable(0f) }
    LaunchedEffect(Unit) { shownPercent.animateTo(percent.toFloat(), tween(1100, easing = FastOutSlowInEasing)) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .border(
                    width = 1.5.dp,
                    brush = Brush.linearGradient(
                        listOf(Color.White.copy(alpha = 0.5f), GoldAccent.copy(alpha = 0.5f))
                    ),
                    shape = ChamferedCardShape
                ),
            shape = ChamferedCardShape,
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A).copy(alpha = 0.96f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(modifier = Modifier.size(120.dp), contentAlignment = Alignment.Center) {
                    if (percent >= 60) CompletionParticleEffect(Modifier.matchParentSize())
                    CircularProgressIndicator(
                        progress = { shownPercent.value / 100f },
                        modifier = Modifier.fillMaxSize(),
                        color = if (percent >= 50) EmeraldPrimary else GoldAccent,
                        trackColor = Color(0xFF334155),
                        strokeWidth = 10.dp,
                        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                    )
                    Text(
                        "${shownPercent.value.toInt()}%",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black),
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (percent >= 75) "Excellent Work!" else "Keep Practicing!",
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "You scored $percent% on this assessment.",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleLarge,
                    color = GoldAccent,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("${correct}/${total}", style = MaterialTheme.typography.displaySmall, color = Color.White)
                        Text("Answers Correct", style = MaterialTheme.typography.labelSmall, color = Color.LightGray)
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("+${correct * 10}", style = MaterialTheme.typography.displaySmall, color = EmeraldPrimary)
                        Text("Points Accumulated", style = MaterialTheme.typography.labelSmall, color = Color.LightGray)
                    }
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("result_continue_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldButton)
                ) {
                    Text("Continue Studying", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun FreeTrialPaywallDialog(
    packageId: String,
    currentLang: String = "en",
    viewModel: StudyViewModel,
    onDismiss: () -> Unit,
    onUpgradePremium: () -> Unit
) {
    fun t(key: String): String = com.example.ui.TranslationManager.get(key, currentLang)

    var selectedPlan by remember { mutableStateOf("full_year") } // "sem1", "sem2", "full_year"

    val displayedPackageName = when (packageId) {
        "freshman_natural" -> t("pkg_freshman_natural_title")
        "freshman_social" -> t("pkg_freshman_social_title")
        "euee" -> t("pkg_euee_title")
        "aau_uat" -> t("pkg_uat_title")
        "department" -> t("pkg_dept_title")
        "exit_exam" -> t("pkg_exit_title")
        else -> "ተምህሮ / Temhiro Premium"
    }

    val displayDetails = when (packageId) {
        "freshman_natural", "freshman_social" -> t("paywall_freshman_desc")
        "euee", "euee_natural", "euee_social" -> t("paywall_euee_desc")
        "aau_uat" -> t("paywall_uat_desc")
        "department" -> t("paywall_dept_desc")
        "exit_exam" -> t("paywall_exit_desc")
        else -> t("paywall_default_desc")
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .border(
                    width = 1.5.dp,
                    brush = Brush.linearGradient(
                        listOf(Color.White.copy(alpha = 0.5f), HolographicAqua.copy(alpha = 0.5f))
                    ),
                    shape = ChamferedCardShape
                ),
            shape = ChamferedCardShape,
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF0F172A).copy(alpha = 0.96f)
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .holographicShimmer()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(ChamferedCardShape)
                        .background(EmeraldPrimary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.WorkspacePremium,
                        contentDescription = null,
                        tint = GoldAccent,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = t("paywall_title"),
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = displayedPackageName,
                    style = MaterialTheme.typography.titleMedium,
                    color = GoldAccent,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                )

                Text(
                    text = displayDetails,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMuted,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                val hasSemesterPlans = packageId.startsWith("freshman") || packageId == "department" || packageId.startsWith("university")

                if (hasSemesterPlans) {
                    // Plan selection: Semester 1 (300 ETB), Semester 2 (300 ETB), Full Package (500 ETB)
                    Text(
                        text = "CHOOSE YOUR PLAN",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 1.5.sp),
                        color = GoldAccent,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val plans = listOf(
                            "sem1" to ("Semester 1" to "300 ETB"),
                            "sem2" to ("Semester 2" to "300 ETB"),
                            "full_year" to ("Full Package" to "500 ETB")
                        )
                        plans.forEach { (pKey, pInfo) ->
                            val isSel = selectedPlan == pKey
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { selectedPlan = pKey },
                                shape = RoundedCornerShape(10.dp),
                                color = if (isSel) EmeraldPrimary.copy(alpha = 0.25f) else Color(0xFF1E293B),
                                border = BorderStroke(1.2.dp, if (isSel) EmeraldPrimary else Color.Transparent)
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = pInfo.first,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                            fontSize = 11.sp
                                        ),
                                        color = Color.White,
                                        textAlign = TextAlign.Center,
                                        maxLines = 1
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = pInfo.second,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp
                                        ),
                                        color = if (isSel) GoldAccent else TextMuted
                                    )
                                }
                            }
                        }
                    }
                }

                val currentPriceETB = if (hasSemesterPlans) {
                    if (selectedPlan == "full_year") 500 else 300
                } else {
                    300
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            if (hasSemesterPlans) {
                                val isDepartment = !packageId.startsWith("freshman")
                                val stream = if (packageId.contains("social")) "social_science" else "natural_science"
                                val targetProductId = if (isDepartment) {
                                    com.example.data.ProductCatalog.departmentPurchaseId(
                                        viewModel.academicDepartment.value, viewModel.academicYear.value, selectedPlan)
                                } else {
                                    "freshman_${stream}_y1_${selectedPlan}"
                                }
                                val matched = com.example.data.ProductCatalog.get(targetProductId)
                                    ?: com.example.data.Product(
                                        id = targetProductId,
                                        category = if (packageId.startsWith("freshman")) "freshman" else "university",
                                        stream = stream,
                                        academicYear = 1,
                                        plan = selectedPlan,
                                        amount = currentPriceETB,
                                        shortLabel = if (selectedPlan == "full_year") "Full Academic Year" else "Semester ${if (selectedPlan == "sem1") "1" else "2"}"
                                    )
                                viewModel.createPurchaseRequest(matched)
                                val semFilter = when (selectedPlan) {
                                    "sem1" -> "sem1"
                                    "sem2" -> "sem2"
                                    else -> "all"
                                }
                                viewModel.setSemesterFilter(semFilter)
                            } else {
                                val targetProductId = when {
                                    packageId.startsWith("coc") -> packageId
                                    packageId == "euee" || packageId.startsWith("euee") -> "euee_full"
                                    packageId == "aau_uat" -> "aau_uat_full"
                                    packageId == "exit_exam" -> "exit_exam_full"
                                    else -> "${packageId}_full"
                                }
                                val matched = com.example.data.ProductCatalog.get(targetProductId)
                                    ?: com.example.data.Product(
                                        id = targetProductId,
                                        category = packageId,
                                        plan = "full_package",
                                        amount = 300,
                                        shortLabel = displayedPackageName
                                    )
                                viewModel.createPurchaseRequest(matched)
                            }
                            onUpgradePremium()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .pressBounce()
                            .testTag("paywall_ultimate_premium_upgrade"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldAccent,
                            contentColor = Color(0xFF0F172A)
                        )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(imageVector = Icons.Default.WorkspacePremium, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${t("btn_go_premium")} ($currentPriceETB ETB)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                            )
                        }
                    }

                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = t("btn_cancel_back"),
                            color = Color.LightGray,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}
