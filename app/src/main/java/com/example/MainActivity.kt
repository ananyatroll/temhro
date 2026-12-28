package com.example

import com.example.ui.components.behindGlass
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.MutableStateFlow
import androidx.lifecycle.compose.LifecycleResumeEffect
import android.content.Intent
import com.example.ui.components.ConfirmBar
import androidx.core.view.WindowCompat
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.NotificationHelper
import com.example.ui.StudyViewModel
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.tools.ui.ToolMenu

class MainActivity : ComponentActivity() {
    /** The subject of the reminder that was tapped. */
    private val noticeSubject = MutableStateFlow<String?>(null)

    /** What was tapped in a widget on the home screen of the phone. */
    private val widgetTool = MutableStateFlow<String?>(null)

    private fun readNotice(intent: Intent) {
        intent.getStringExtra("tool")?.let { widgetTool.value = it }
        intent.removeExtra("tool")
        noticeSubject.value = intent.getStringExtra("subject") ?: return
        intent.removeExtra("subject") // turning the phone must not open it again
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        readNotice(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        com.example.ui.components.prepareBackdrops(resources, isDark = (resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK) == android.content.res.Configuration.UI_MODE_NIGHT_YES)
        com.example.ui.Effects.prepare(this)
        readNotice(intent)
        if (savedInstanceState == null && android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 101)
        }

        // Daily reminders are scheduled by StudyViewModel
        try {
            NotificationHelper.createNotificationChannel(this)
        } catch (t: Throwable) {
            android.util.Log.e("MainActivity", "Failed to initialize notifications", t)
        }

        setContent {
            val viewModel: StudyViewModel = viewModel()
            val isDarkTheme by viewModel.isDarkTheme.collectAsState()

            LifecycleResumeEffect(Unit) {
                viewModel.countToday()
                com.example.update.Updates.opened(this@MainActivity)
                onPauseOrDispose { com.example.update.Updates.left() }
            }
            LaunchedEffect(Unit) {
                noticeSubject.filterNotNull().collect { noticeSubject.value = null; viewModel.openSubject(it) }
            }

            LaunchedEffect(Unit) { widgetTool.filterNotNull().collect { widgetTool.value = null; viewModel.openFromWidget(it) } }

            // Safety fallback so splash screen never hangs permanently
            LaunchedEffect(Unit) {
                kotlinx.coroutines.delay(com.example.ui.SPLASH_AT_MOST)
                viewModel.isSplashChecking.value = false
            }

            // The clock and battery follow the app's own dark mode, which can differ from the phone's
            LaunchedEffect(isDarkTheme) {
                WindowCompat.getInsetsController(window, window.decorView).apply {
                    isAppearanceLightStatusBars = !isDarkTheme
                    isAppearanceLightNavigationBars = !isDarkTheme
                }
            }

            MyApplicationTheme(darkTheme = isDarkTheme) { androidx.compose.runtime.CompositionLocalProvider(androidx.compose.foundation.LocalIndication provides com.example.ui.components.LiquidIndication()) {
                // Initialize Central ViewModel states
                val progress by viewModel.userProgress.collectAsState()
                val currentTab by viewModel.currentTab.collectAsState()
                val onboardingCompleted by viewModel.isOnboardingCompleted.collectAsState()
                val isSplashChecking by viewModel.isSplashChecking.collectAsState()

                val academicDepartment by viewModel.academicDepartment.collectAsState()

                // Student Tools & Assessment States
                val isToolsSidebarOpen by viewModel.isToolsSidebarOpen.collectAsState()
                val activeToolScreen by viewModel.activeToolScreen.collectAsState()
                val activeSub by viewModel.activeSubject.collectAsState()
                val showContentPlay by viewModel.showContentPlayView.collectAsState()
                val showNotes by viewModel.showNotesView.collectAsState()
                val showNotesTOC by viewModel.showNotesTableOfContents.collectAsState()
                val showTextbookReader by viewModel.showTextbookReader.collectAsState()
                val showStudyOptions by viewModel.showStudyOptionsModal.collectAsState()
                val showModeSelection by viewModel.showModeSelectionModal.collectAsState()
                val showSavedMaterialPicker by viewModel.showSavedMaterialPickerModal.collectAsState()
                val examMode by viewModel.activeExamMode.collectAsState()
                val showScoreResultModal by viewModel.showScoreResultModal.collectAsState()

                val showPaymentForm by viewModel.showPaymentVerificationScreen.collectAsState()
                val showFreeTrialPaywall by viewModel.showFreeTrialPaywall.collectAsState()

                val isPaymentOrVerification = showPaymentForm || showFreeTrialPaywall

                // Check if user is in any active study screen, notes reader, exam arena, or modal
                val isStudyingOrTakingExam = showNotes || showContentPlay || showNotesTOC ||
                        showTextbookReader || showStudyOptions || showModeSelection ||
                        showSavedMaterialPicker || showScoreResultModal || (currentTab == "flashcards") ||
                        (activeToolScreen != null)

                val currentLang by viewModel.currentLanguage.collectAsState()
                val activationState by viewModel.activationState.collectAsState()
                val undoOffer by viewModel.undoOffer.collectAsState()
                val successMessage by viewModel.successMessage.collectAsState()
                val showCelebration by viewModel.showCompletionParticles.collectAsState()

                // Student tools button is strictly locked to the courses selector view only
                val isUserEnrolledInCourses = onboardingCompleted &&
                        progress.activePackageId != null &&
                        !(progress.activePackageId in setOf("department", "exit_exam") && !com.example.data.ProductCatalog.isDepartment(academicDepartment))

                val isCourseSelectorScreen = isUserEnrolledInCourses &&
                        currentTab == "home" &&
                        !isStudyingOrTakingExam

                // Behind a popup the page stays as it is. Only a page that covered it makes it come back
                val isUnderPage = activeToolScreen != null || showPaymentForm || showContentPlay || showScoreResultModal || showSavedMaterialPicker ||
                        currentTab == "flashcards" || (activeSub != null && (showNotes || showNotesTOC || showTextbookReader))

                ThemeWave {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .behindGlass()
                            .padding(innerPadding)
                            .consumeWindowInsets(innerPadding)
                            .imePadding()
                    ) {
                        if (isSplashChecking) {
                            // Splash Screen while validating stored entitlement
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = androidx.compose.ui.Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    androidx.compose.foundation.Image(
                                        painter = androidx.compose.ui.res.painterResource(id = R.drawable.img_app_icon),
                                        contentDescription = "ተምህሮ / Temhiro Logo",
                                        modifier = Modifier
                                            .size(96.dp)
                                            .padding(bottom = 4.dp)
                                    )
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Text(
                                        text = "ተምህሮ / Temhiro",
                                        style = MaterialTheme.typography.headlineLarge.copy(
                                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                                            color = EmeraldPrimary
                                        )
                                    )
                                    Spacer(modifier = Modifier.height(24.dp))
                                    ListSkeleton(rows = 3, modifier = Modifier.padding(horizontal = 32.dp))
                                }
                            }
                        } else {
                            // Root layout: Content area + Persistent bottom banner advertisement
                            Column(modifier = Modifier.fillMaxSize()) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                ) {
                                    // Step 1: Onboarding questions (Name, Language, Theme, Class Level, Goals)
                                    androidx.compose.runtime.CompositionLocalProvider(com.example.ui.components.LocalIsCovered provides (isStudyingOrTakingExam || isPaymentOrVerification || viewModel.streakPage.collectAsState().value != null)) {
                                    Box(Modifier.fillMaxSize().returnsFromLeft(isUnderPage, hides = activeToolScreen != null || showPaymentForm || (activeSub != null && (showNotes || showNotesTOC || showTextbookReader)))) {
                                    if (!onboardingCompleted) {
                                        StudentOnboardingScreen(viewModel = viewModel)
                                    } else if (progress.activePackageId == null) {
                                        // Step 2: Choose Your Tool Page
                                        ChooseToolScreen(viewModel = viewModel)
                                    } else {
                                        if ((progress.activePackageId == "department" || progress.activePackageId == "exit_exam") && !com.example.data.ProductCatalog.isDepartment(academicDepartment)) {
                                            // Dedicated Department Selection Screen
                                            DepartmentSelectionScreen(viewModel = viewModel)
                                        } else {
                                            // Enrolled active views (approved status or free trial model)
                                            when (currentTab) {
                                                "flashcards" -> FlashcardScreen(viewModel = viewModel)
                                                "profile" -> ProfileScreen(viewModel = viewModel)
                                                else -> DashboardScreen(viewModel = viewModel)
                                            }
                                        }
                                    }
                                    }
                                    }

                                    // Core assessment overlay (Notes reader, study choice panel, Exams mode)
                                    ContentPlayView(viewModel = viewModel)

                                    // The calculator floats on the pages of courses with something to work out
                                    val course = activeSub
                                    val studyPage = when {
                                        showScoreResultModal || isPaymentOrVerification || activationState != null -> null
                                        showNotes -> "notes"
                                        showContentPlay -> examMode ?: "practice"
                                        currentTab == "flashcards" -> "cards"
                                        else -> null
                                    }
                                    val toursSeen by viewModel.pageToursSeen.collectAsState()
                                    // The tour of the page itself comes first
                                    if (course != null && studyPage != null && com.example.ui.components.needsCalculator(course.name) && (studyPage == "review" || studyPage in toursSeen)) {
                                        com.example.ui.components.MathBubble(com.example.ui.TranslationManager.get("tool_calculator", currentLang)) { onClose -> MathPopup(viewModel, onClose) }
                                        if (studyPage != "exam") com.example.ui.components.PageTour(viewModel, "bubble", listOf("math_bubble"))
                                    }

                                    ToolMenu(viewModel)

                                    // Student tools
                                    if (activeToolScreen != null) {
                                        val handleToolBack: () -> Unit = { viewModel.closeToolScreen() }
                                        androidx.activity.compose.BackHandler(onBack = handleToolBack)
                                        when (activeToolScreen) {
                                            "timer_tasks" -> StudyTimerScreen(viewModel = viewModel, onBack = handleToolBack)
                                            "calendar" -> AcademicCalendarScreen(viewModel = viewModel, onBack = handleToolBack)
                                            "grades" -> GradePlannerScreen(viewModel = viewModel, onBack = handleToolBack)
                                            "calculator" -> MathScreen(viewModel, handleToolBack)
                                            "history" -> com.example.ui.screens.HistoryScreen(viewModel, handleToolBack)
                                            else -> StudyTimerScreen(viewModel = viewModel, onBack = handleToolBack)
                                        }
                                    }

                                    // Free Trial 72h Confirmation Modal Dialog
                                    val showFreeTrialConfirmation by viewModel.showFreeTrialConfirmationDialog.collectAsState()
                                    val pendingTrialPackageId by viewModel.pendingTrialPackageId.collectAsState()
                                    if (showFreeTrialConfirmation && pendingTrialPackageId != null) {
                                        val context = androidx.compose.ui.platform.LocalContext.current
                                        com.example.ui.screens.FreeTrialConfirmationModal(
                                            currentLang = currentLang,
                                            onDismiss = { viewModel.showFreeTrialConfirmationDialog.value = false },
                                            onConfirm = {
                                                pendingTrialPackageId?.let { pkg ->
                                                    viewModel.activateFreeTrialConfirmed(pkg, context)
                                                }
                                            }
                                        )
                                    }

                                    UndoBar(undoOffer, { key -> com.example.ui.TranslationManager.get(key, currentLang) }, viewModel::undo, viewModel::endUndo, Modifier.align(androidx.compose.ui.Alignment.BottomCenter))
                                }
                            }

                            // The greeting of a new day waits for the home page. Who asks for the page gets it at once
                            val isChecking by com.example.update.Updates.isChecking.collectAsState()
                            if ((isCourseSelectorScreen && !isChecking) || viewModel.isStreakAsked.collectAsState().value) StreakScreen(viewModel)
                            TourGuide(viewModel)
                            // The tour goes first, but it may never come: some packages have nothing to show in it
                            val wantsTour by viewModel.wantsTour.collectAsState()
                            var tourHadItsTurn by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(false) }
                            LaunchedEffect(wantsTour, isCourseSelectorScreen) {
                                tourHadItsTurn = false
                                kotlinx.coroutines.delay(5_000)
                                tourHadItsTurn = true
                            }
                            val streakPage by viewModel.streakPage.collectAsState()
                            val isStreakShown = streakPage != null && ((isCourseSelectorScreen && !isChecking) || viewModel.isStreakAsked.collectAsState().value)
                            // Never in the middle of studying, an exam, a payment or a greeting
                            val isFree = onboardingCompleted && !isStudyingOrTakingExam && !isPaymentOrVerification && !isToolsSidebarOpen && activationState == null &&
                                    viewModel.tour.collectAsState().value == null && (!wantsTour || tourHadItsTurn) && !isStreakShown
                            val isTapped by com.example.update.Updates.isTapped.collectAsState()
                            if (isChecking) {
                                if (examMode == "exam" || isPaymentOrVerification) LaunchedEffect(Unit) { com.example.update.Updates.isChecking.value = false }
                                else com.example.ui.screens.CheckingDialog(currentLang)
                            }
                            if (!isChecking && com.example.update.Updates.isAsking.collectAsState().value && (isFree || (isTapped && examMode != "exam"))) com.example.ui.screens.UpdateDialog(currentLang)
                            if (showCelebration) CompletionParticleEffect()
                            ConfirmBar(viewModel.confirmation.collectAsState().value, currentLang, { viewModel.confirmation.value = null }, Modifier.align(androidx.compose.ui.Alignment.TopCenter))
                            SuccessMessage(successMessage, currentLang, onShown = { viewModel.successMessage.value = null })
                            ActivationOverlay(activationState, currentLang, onDone = { viewModel.activationState.value = null })
                        }
                    }
                }
                }
            } }
        }
    }
}
