package com.example.ui

import android.content.SharedPreferences
import com.example.ui.tools.TimerStore
import com.example.ui.widgets.StudyWidgets
import kotlinx.coroutines.ensureActive
import com.example.ui.screens.partOfBook
import java.io.File
import com.example.ui.screens.downloadTextbookToCache
import com.example.ui.screens.TextbookEdition
import com.example.ui.screens.OfficialBookLinks
import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.ui.api.ActivateRequest
import com.example.ui.api.TinatApiClient
import com.example.ui.tools.FocusTimer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.TemporalAdjusters

private const val DAILY_BONUS_XP = 50

/** What the full-screen activation animation shows; null while it is hidden. */
sealed interface ActivationState {
    data object Checking : ActivationState
    data class Unlocked(val packageName: String?, val phone: String) : ActivationState
    data object TrialStarted : ActivationState
}

// Long enough to see that the code is being checked, even on a very fast connection
private const val MIN_CHECKING_MS = 400L

data class SubjectContent(val notes: Int, val questions: Int, val flashcards: Int)

/** The guided tour: which stop it is on, and the subject it opens on the way. */
data class Tour(val subject: StudySubject, val step: String = "welcome")

/** Not a data class: saving twice in a row must show the tick twice. */
class Confirmation(val messageKey: String)

class UndoOffer(val messageKey: String, val restore: () -> Unit)

/** Why the streak page is open: a new day was counted, or the student wants to look at it. */
enum class StreakPage { NewDay, Look }

/** [percent] of [book] is on the phone. */
/** [rest] are the books that come after this one. */
data class BookDownload(val book: TextbookEdition, val percent: Int, val isPaused: Boolean = false, val rest: List<TextbookEdition> = emptyList())

/** A slow phone needs its time, but the logo never stays for good. */
const val SPLASH_AT_MOST = 8_000L

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository: DataRepository = StudyRepository(database.educationDao(), application)
    val studentToolsRepo = StudentToolsRepository(database.studentToolsDao())
    private val sharedPrefs = application.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)

    val studyDays = MutableStateFlow(StudyDays.read(sharedPrefs))
    val streakPage = MutableStateFlow<StreakPage?>(null)
    /** From a widget the streak opens over any page, and closing it brings the student back there. */
    val isStreakAsked = MutableStateFlow(false)

    // Student Tools UI State
    val isToolsSidebarOpen = MutableStateFlow(false)
    val activeToolScreen = MutableStateFlow<String?>(null) // "timer_tasks", "calendar", "grades", "calculator"

    // Student Tools Reactive Flows
    val calendarEvents = studentToolsRepo.allCalendarEvents.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )
    val studyTasks = studentToolsRepo.allTasks.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )
    val gradeCourses = studentToolsRepo.allGradeCourses.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )
    val gradeAssessments = studentToolsRepo.allAssessments.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )
    /** Minutes studied with the timer since Monday. */
    val weekMinutes = studentToolsRepo.allStudySessions.map { sessions ->
        val monday = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
            .atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        sessions.filter { it.timestamp >= monday }.sumOf { it.durationMinutes }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
    val weekGoalHours = MutableStateFlow(sharedPrefs.getInt("week_goal_hours", 7))

    val focusTimer = MutableStateFlow(TimerStore.read(sharedPrefs))
    // The widget on the home screen can start and stop the same timer while the app is open
    private val timerWatcher = SharedPreferences.OnSharedPreferenceChangeListener { prefs, key ->
        if (key != null && key.startsWith("timer_")) TimerStore.read(prefs).takeIf { it != focusTimer.value }?.let { focusTimer.value = it; watchTimer() }
    }
    private var focusTimerJob: Job? = null

    init {
        watchTimer()
        sharedPrefs.registerOnSharedPreferenceChangeListener(timerWatcher)
        viewModelScope.launch {
            if (!sharedPrefs.getBoolean("tool_samples_removed", false)) {
                studentToolsRepo.removeSampleData()
                sharedPrefs.edit().putBoolean("tool_samples_removed", true).apply()
            }
        }
        try {
            countToday()
            val activatedTrial = sharedPrefs.getLong("free_trial_activated_at", 0L)
            if (activatedTrial > 0L) {
                NotificationHelper.scheduleFreeTrialNotifications(application, activatedTrial)
            }
            NotificationHelper.scheduleDailyStudyReminders(application)
        } catch (t: Throwable) {
            android.util.Log.e("StudyViewModel", "Error initializing streak/reminders: ${t.message}", t)
        }
    }

    override fun onCleared() {
        sharedPrefs.unregisterOnSharedPreferenceChangeListener(timerWatcher)
    }

    val isChangingSemester = MutableStateFlow(false)

    /** Opens the packages where a student of a department buys more courses. */
    fun addCourses() {
        paywallPackageIdForUpgrade.value = "department"
        showFreeTrialPaywall.value = true
    }

    // What the student did, for the history, the study map and the way back to where they stopped

    private val log = StudyLog(application)
    val results = MutableStateFlow<List<StudyResult>>(emptyList())
    val studyPlaces = MutableStateFlow(log.places())
    val modelExams = MutableStateFlow(log.modelExams())
    val courseTerms = MutableStateFlow(log.terms())
    private val loggedDays = MutableStateFlow<Map<Long, StudyDay>>(emptyMap())
    val studyMap: StateFlow<Map<Long, StudyDay>> = combine(loggedDays, studentToolsRepo.allStudySessions, StudyLog::withTimer)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    // One after the other, so nothing is written over something newer
    private val logging = Dispatchers.IO.limitedParallelism(1)

    private fun write(work: () -> Unit) {
        viewModelScope.launch(logging) {
            work()
            results.value = log.results()
            loggedDays.value = log.days()
            StudyWidgets.refreshMap(getApplication())
        }
    }

    init { write { } }

    private fun shortName(subject: StudySubject) = subject.name.substringBefore(" – ")

    private fun addToToday(kind: String, subject: StudySubject, right: Int = 0, total: Int = 0, seconds: Int = 0) {
        val today = StudyDays.today()
        val zone = ZoneId.systemDefault()
        log.addToDay(StudyResult(at = System.currentTimeMillis(), kind = kind, subjectId = subject.id, subject = shortName(subject), right = right, total = total, seconds = seconds)) {
            java.time.Instant.ofEpochMilli(it).atZone(zone).toLocalDate().toEpochDay() == today
        }
    }

    /** Time that was really spent on a page: [kind] is "notes", "cards" or "questions". */
    fun studied(kind: String, subject: StudySubject, seconds: Int) {
        if (seconds <= 0) return
        write {
            log.count(StudyDays.today(), seconds = seconds)
            if (kind != "questions") addToToday(kind, subject, seconds = seconds) // an exam or a practice has its own time
        }
    }

    private fun stopAt(place: StudyPlace) {
        val now = place.copy(at = System.currentTimeMillis())
        log.stopAt(now)
        studyPlaces.value += place.key to now
    }

    private fun placeOf(subjectId: String, kind: String) = studyPlaces.value[StudyPlace.keyOf(subjectId, kind)]

    private fun forgetPractice(subjectId: String) {
        val key = StudyPlace.keyOf(subjectId, "questions")
        log.forgetPlace(key)
        studyPlaces.value -= key
    }

    /** How far down the open note is, from 0 to 1. */
    fun noteScrolled(note: SubjectNote, share: Float) {
        val place = placeOf(note.subjectId, "notes")?.takeIf { it.itemId == note.id } ?: return
        if (kotlin.math.abs(place.scroll - share) > 0.01f) stopAt(place.copy(scroll = share))
    }

    fun placeInNote(note: SubjectNote): Float = placeOf(note.subjectId, "notes")?.takeIf { it.itemId == note.id }?.scroll ?: 0f

    /** Only in the full pile: the others get shorter with every card, so a number there says nothing later. */
    fun cardShown(subject: StudySubject, position: Int, isLast: Boolean = false) =
        stopAt(StudyPlace(subject.id, "cards", if (isLast) 1 else position + 1, // after the last card a new round begins
             unit = selectedFlashcardUnit.value, grade = studyGrade.value, order = cardOrder.value))

    /** The practice the student left before its end, with its answers. */
    fun resumePractice() {
        val subject = activeSubject.value ?: return
        val place = placeOf(subject.id, "questions") ?: return
        if (!checkFreeTrialAccess(subject)) return
        showModeSelectionModal.value = false
        sittingJob?.cancel()
        sittingJob = viewModelScope.launch {
            contentLoading.value = true
            val saved = withContext(logging) { log.practiceOf(subject.id) }
            val questions = saved?.let { questionsOf(subject.id, it.questionIds) }.orEmpty()
            contentLoading.value = false
            // The questions changed with an update
            if (saved == null || questions.isEmpty()) {
                forgetPractice(subject.id)
                return@launch initiateModeSelection(place.unit)
            }
            forgetSavedExam()
            sittingId = place.itemId.ifEmpty { java.util.UUID.randomUUID().toString() }
            sittingSeconds = results.value.firstOrNull { it.id == sittingId }?.seconds ?: 0
            sittingSince = System.currentTimeMillis()
            questionUnit.value = place.unit
            activeQuestions.value = questions
            userSelectedAnswers.value = saved.answers
            revealedAnswers.value = saved.answers.keys
            examFlags.value = emptySet()
            examTimeIsUp.value = false
            currentQuestionIndex.value = saved.index.coerceIn(questions.indices)
            activeExamMode.value = "practice"
            showContentPlayView.value = true
        }
    }

    /** These questions in this order; none when one of them is no longer in the app. */
    private suspend fun questionsOf(subjectId: String, ids: List<String>): List<ExamQuestion> {
        val byId = withTimeoutOrNull(20_000L) { repository.getQuestionsBySubject(subjectId).first { it.isNotEmpty() } }.orEmpty().associateBy { it.id }
        return ids.mapNotNull(byId::get).takeIf { it.size == ids.size }.orEmpty()
    }

    // The exam or practice that is open now
    private var sittingId = ""
    private var sittingSince = 0L
    private var sittingSeconds = 0

    private fun secondsOfSitting() = if (sittingSince == 0L) 0 else sittingSeconds + ((System.currentTimeMillis() - sittingSince) / 1000).toInt().coerceIn(0, 6 * 3600)

    private fun logSitting(questions: List<ExamQuestion>, mode: String) {
        val subject = activeSubject.value ?: return
        if (questions.isEmpty() || sittingId.isEmpty()) return
        val answers = userSelectedAnswers.value.filterKeys { id -> questions.any { it.id == id } }
        val result = StudyResult(
            sittingId, System.currentTimeMillis(), mode, subject.id, shortName(subject), right = questions.count { isRight(it, answers) }, total = questions.size,
            open = questions.count { it.id !in answers }, seconds = secondsOfSitting()
        )
        write { log.add(result, AnswerSheet(questions.map { it.id }, answers)) }
    }

    private fun isRight(question: ExamQuestion, answers: Map<String, String>) = answers[question.id].equals(question.correctOption, ignoreCase = true)

    private var isPracticeSaving = false

    /** Kept while the student practises, so it also comes back after the phone went off. */
    private fun savePractice() {
        val subject = activeSubject.value ?: return
        val index = currentQuestionIndex.value
        if (activeQuestions.value.isEmpty() || userSelectedAnswers.value.isEmpty()) return
        stopAt(StudyPlace(subject.id, "questions", index + 1, itemId = sittingId, unit = questionUnit.value, grade = studyGrade.value))
        if (isPracticeSaving) return // the one that is waiting takes the newest answers along
        isPracticeSaving = true
        viewModelScope.launch {
            delay(400)
            isPracticeSaving = false
            if (activeExamMode.value == "practice" && activeSubject.value?.id == subject.id) writePractice(subject)
        }
    }

    private fun writePractice(subject: StudySubject) {
        val practice = SavedExam(subject.id, 0L, activeQuestions.value.map { it.id }, userSelectedAnswers.value, emptySet(), currentQuestionIndex.value)
        viewModelScope.launch(logging) { log.savePractice(practice) }
    }

    /** Left before the end: what was answered counts, and the student can go on later. */
    private fun leavePractice() {
        val subject = activeSubject.value ?: return
        if (activeExamMode.value != "practice" || sittingId.isEmpty() || showScoreResultModal.value || !showContentPlayView.value || userSelectedAnswers.value.isEmpty()) return
        writePractice(subject)
        logSitting(activeQuestions.value.filter { it.id in userSelectedAnswers.value }, "practice")
    }

    val isReopening = MutableStateFlow(false)

    fun hasAnswers(result: StudyResult): Boolean = log.hasSheet(result.id)

    /** The answers of an exam or practice from the history once more. */
    fun reopen(result: StudyResult) {
        if (isReopening.value) return
        viewModelScope.launch {
            isReopening.value = true
            val sheet = withContext(logging) { log.sheet(result.id) }
            val subject = findCourse(result.subjectId)
            val questions = sheet?.let { questionsOf(result.subjectId, it.questionIds) }.orEmpty()
            isReopening.value = false
            if (sheet == null || subject == null || questions.isEmpty()) return@launch confirm("history_no_answers")
            if (!checkFreeTrialAccess(subject)) return@launch
            resetPlayState()
            closeToolScreen()
            activeSubject.value = subject
            activeQuestions.value = questions
            userSelectedAnswers.value = sheet.answers
            revealedAnswers.value = sheet.questionIds.toSet()
            examFlags.value = emptySet()
            currentQuestionIndex.value = 0
            activeExamMode.value = "review"
            showContentPlayView.value = true
        }
    }

    private suspend fun findCourse(id: String): StudySubject? {
        val all = withTimeoutOrNull(10_000L) { repository.subjects.first { it.isNotEmpty() } }.orEmpty()
        return all.firstOrNull { it.id == id } ?: com.example.data.departmentCurriculum(academicDepartment.value).flatMap { it.second }.flatMap { it.second }.firstOrNull { it.id == id }
    }

    /** A new model exam, or an old one with other marks. */
    fun saveModelExam(exam: ModelExam) {
        modelExams.value = (modelExams.value.filter { it.id != exam.id } + exam).sortedBy { it.day }
        log.saveModelExams(modelExams.value)
        confirm("done_score")
    }

    /** One sum that is kept while the wheel turns, so it is not told each time. */
    fun saveUat(sum: ModelExam) {
        modelExams.value = modelExams.value.filter { it.id != sum.id } + sum
        log.saveModelExams(modelExams.value)
    }

    fun deleteModelExam(exam: ModelExam) {
        modelExams.value = modelExams.value.filter { it.id != exam.id }
        log.saveModelExams(modelExams.value)
        offerUndo { saveModelExam(exam) }
    }

    fun setCourseTerm(courseId: String, term: CourseTerm?) {
        courseTerms.value = if (term == null) courseTerms.value - courseId else courseTerms.value + (courseId to term)
        log.saveTerms(courseTerms.value)
    }

    fun openToolsSidebar() {
        isToolsSidebarOpen.value = true
    }

    fun closeToolsSidebar() {
        isToolsSidebarOpen.value = false
    }

    fun openToolScreen(screenId: String) {
        activeToolScreen.value = screenId
        isToolsSidebarOpen.value = false
    }

    fun closeToolScreen() {
        activeToolScreen.value = null
    }

    fun addCalendarEvent(event: StudentCalendarEvent) {
        viewModelScope.launch {
            studentToolsRepo.insertCalendarEvent(event)
            StudyWidgets.refresh(getApplication())
        }
        confirm("done_date")
    }

    fun deleteCalendarEvent(event: StudentCalendarEvent) {
        viewModelScope.launch { studentToolsRepo.deleteCalendarEvent(event.id); StudyWidgets.refresh(getApplication()) }
        offerUndo { addCalendarEvent(event) }
    }

    fun addTask(task: StudyTask) {
        viewModelScope.launch {
            studentToolsRepo.insertTask(task)
            StudyWidgets.refresh(getApplication())
        }
        confirm("done_task")
    }

    fun toggleTaskCompletion(id: String, completed: Boolean) {
        viewModelScope.launch {
            studentToolsRepo.updateTaskCompletion(id, completed)
            StudyWidgets.refresh(getApplication())
        }
        if (completed) confirm("done_ticked")
    }

    fun deleteTask(task: StudyTask) {
        viewModelScope.launch { studentToolsRepo.deleteTask(task.id); StudyWidgets.refresh(getApplication()) }
        offerUndo { addTask(task) }
    }

    fun addGradeCourse(course: GradeCourse) {
        viewModelScope.launch {
            studentToolsRepo.insertGradeCourse(course)
        }
        confirm("done_course")
    }

    fun deleteGradeCourse(courseId: String) {
        viewModelScope.launch {
            studentToolsRepo.deleteGradeCourse(courseId)
        }
        setCourseTerm(courseId, null)
        confirm("undo_deleted")
    }

    fun addGradeAssessment(assessment: GradeAssessment) {
        viewModelScope.launch {
            studentToolsRepo.insertAssessment(assessment)
        }
        confirm("done_score")
    }

    fun deleteGradeAssessment(assessment: GradeAssessment) {
        viewModelScope.launch { studentToolsRepo.deleteAssessment(assessment.id) }
        offerUndo { addGradeAssessment(assessment) }
    }

    fun setWeekGoal(hours: Int) {
        weekGoalHours.value = hours.coerceIn(1, 60)
        sharedPrefs.edit().putInt("week_goal_hours", weekGoalHours.value).apply()
        StudyWidgets.refreshTimer(getApplication())
    }

    private fun show(timer: FocusTimer) {
        focusTimer.value = timer
        watchTimer()
    }

    private fun setTimer(timer: FocusTimer) = show(TimerStore.write(getApplication(), timer))

    fun chooseTimer(minutes: Int) = setTimer(FocusTimer(focusTimer.value.subject, minutes)).also { NotificationHelper.cancelTimerEnd(getApplication()) }

    fun chooseTimerSubject(subject: String) = setTimer(focusTimer.value.copy(subject = subject))

    fun startTimerSession() = show(TimerStore.start(getApplication()))

    fun pauseTimerSession() = show(TimerStore.pause(getApplication()))

    fun resetTimerSession() = show(TimerStore.reset(getApplication()))

    /** Waits for a running timer, also one that was started before the app was closed. */
    private fun watchTimer() {
        focusTimerJob?.cancel()
        val timer = focusTimer.value
        val endsAt = timer.endsAt ?: return
        // Not Main.immediate: this can be called while the view model is still being built
        focusTimerJob = viewModelScope.launch(Dispatchers.Main) {
            while (!timer.isDone(System.currentTimeMillis())) delay(timer.leftAt(System.currentTimeMillis()).coerceIn(1L, 1000L))
            studentToolsRepo.logStudySession(timer.subject, timer.minutes, endsAt)
            // When the app was asleep the phone's alarm has already told the student
            if (System.currentTimeMillis() - endsAt < 5_000L) {
                NotificationHelper.endTimerNow(getApplication())
                successMessage.value = "timer_done"
            }
            focusTimerJob = null
            setTimer(timer.reset())
        }
    }

    /** Something small that just worked. The page shows a tick and a few words, then it goes away by itself. */
    val confirmation = MutableStateFlow<Confirmation?>(null)

    fun confirm(messageKey: String) {
        confirmation.value = Confirmation(messageKey)
    }

    /** What was just removed and can still come back. */
    val undoOffer = MutableStateFlow<UndoOffer?>(null)

    fun offerUndo(messageKey: String = "undo_deleted", restore: () -> Unit) {
        confirmation.value = null // the undo bar says it already
        undoOffer.value = UndoOffer(messageKey, restore)
    }

    /** Takes something off the saved list, and puts it back when the student changes their mind. */
    fun unsave(toggle: () -> Unit) {
        toggle()
        offerUndo("undo_unsaved") { toggle() }
    }

    /** From an empty saved page straight to the courses. */
    fun browseCourses() {
        listOf(showSavedMaterialPickerModal, showSavedNotesModal, showSavedQuestionsModal, showSavedFlashcardsModal, showSavedTextbooksModal).forEach { it.value = false }
        currentTab.value = "home"
    }

    /** One level up from a note: the contents of its course. */
    fun backToContents() {
        showNotesView.value = false
        showNotesTableOfContents.value = true
    }

    fun undo() {
        val offer = undoOffer.value ?: return
        undoOffer.value = null
        offer.restore()
        confirm("undo_done")
    }

    fun endUndo(offer: UndoOffer) {
        undoOffer.compareAndSet(offer, null)
    }

    /** Puts a week plan in the calendar in place of the plan that was there. */
    fun saveWeekPlan(events: List<StudentCalendarEvent>) {
        viewModelScope.launch { studentToolsRepo.replaceWeekPlan(events, LocalDate.now().toEpochDay()) }
    }

    val tour = MutableStateFlow<Tour?>(null)
    val wantsTour = MutableStateFlow(!sharedPrefs.getBoolean("tour_seen", false))

    fun startTour(subject: StudySubject) {
        val isBusy = showStudyOptionsModal.value || isToolsSidebarOpen.value || activeToolScreen.value != null ||
            showFreeTrialPaywall.value || showPaymentVerificationScreen.value || showContentPlayView.value || currentTab.value != "home"
        if (isBusy || tour.value != null) return
        activeSubject.value = subject // so its notes and questions are counted before the tour gets to them
        tour.value = Tour(subject)
    }

    fun goToTourStep(step: String) {
        tour.value = tour.value?.copy(step = step)
    }

    fun endTour() {
        tour.value = null
        wantsTour.value = false
        sharedPrefs.edit().putBoolean("tour_seen", true).apply()
        showStudyOptionsModal.value = false
        closeToolsSidebar()
    }

    /** The pages whose own short tour the student has had. */
    val pageToursSeen = MutableStateFlow(sharedPrefs.getStringSet("page_tours_seen", null).orEmpty().toSet())

    fun endPageTour(page: String) {
        pageToursSeen.value += page
        sharedPrefs.edit().putStringSet("page_tours_seen", pageToursSeen.value).apply()
    }

    fun showTourAgain() {
        pageToursSeen.value = emptySet()
        sharedPrefs.edit().remove("page_tours_seen").apply()
        com.example.ui.screens.ReaderTour.forget(getApplication())
        currentTab.value = "home"
        wantsTour.value = true
    }

    // Translation Language state flow ("en", "am", "om", "so", "ti")
    val currentLanguage = MutableStateFlow(sharedPrefs.getString("user_selected_lang", "en") ?: "en")

    // Dark/Light Theme state flow
    val isDarkTheme = MutableStateFlow(sharedPrefs.getBoolean("user_is_dark_theme", false))

    fun setLanguage(lang: String) {
        currentLanguage.value = lang
        sharedPrefs.edit().putString("user_selected_lang", lang).apply()
        NotificationHelper.createNotificationChannel(getApplication()) // its name is in the student's language too
        StudyWidgets.refresh(getApplication())
    }

    fun setDarkTheme(enabled: Boolean) {
        isDarkTheme.value = enabled
        sharedPrefs.edit().putBoolean("user_is_dark_theme", enabled).apply()
        StudyWidgets.refresh(getApplication())
    }

    val hasSound = MutableStateFlow(sharedPrefs.getBoolean("effects_sound", true))
    val hasTouch = MutableStateFlow(sharedPrefs.getBoolean("effects_touch", true))

    fun setSound(isOn: Boolean) {
        hasSound.value = isOn
        Effects.hasSound = isOn
        sharedPrefs.edit().putBoolean("effects_sound", isOn).apply()
    }

    fun setTouch(isOn: Boolean) {
        hasTouch.value = isOn
        Effects.hasTouch = isOn
        sharedPrefs.edit().putBoolean("effects_touch", isOn).apply()
    }

    fun toggleDarkTheme() {
        setDarkTheme(!isDarkTheme.value)
    }

    /** Runs every time the app comes to the front, also when it was only asleep over midnight. */
    fun countToday() {
        StudyDays.open(sharedPrefs)
        studyDays.value = StudyDays.read(sharedPrefs)
        StudyWidgets.refresh(getApplication())
    }

    private fun countStudied(what: String) {
        StudyDays.count(sharedPrefs, what)
        val subject = activeSubject.value
        write {
            log.count(StudyDays.today(), notes = if (what == "notes") 1 else 0, questions = if (what == "questions") 1 else 0)
            if (what == "notes" && subject != null) addToToday("notes", subject, total = 1)
        }
        studyDays.value = StudyDays.read(sharedPrefs)
        StudyWidgets.refresh(getApplication())
    }

    // Selected Semester Filter state flow ("all", "sem1", "sem2")
    val selectedSemesterFilter = MutableStateFlow(sharedPrefs.getString("user_selected_semester", "all") ?: "all")

    fun setSemesterFilter(sem: String) {
        selectedSemesterFilter.value = sem
        sharedPrefs.edit().putString("user_selected_semester", sem).apply()
    }

    // Study Modes: "department" (University Department) or "exit_exam" (EXIT EXAM)
    val activeMode: StateFlow<String> = repository.userProgress
        .map { progress ->
            val pkg = progress?.activePackageId
            if (pkg == "exit_exam") {
                "exit_exam"
            } else {
                "department"
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "department")

    // Paywall & Free Trial State Flows
    val showFreeTrialPaywall = MutableStateFlow(false)
    val paywallPackageIdForUpgrade = MutableStateFlow<String?>(null)
    val showFreeTrialConfirmationDialog = MutableStateFlow(false)
    val pendingTrialPackageId = MutableStateFlow<String?>(null)

    val freeTrialActivatedAtMillis = MutableStateFlow(sharedPrefs.getLong("free_trial_activated_at", 0L))

    fun isFreeTrialExpired(): Boolean {
        val activatedAt = freeTrialActivatedAtMillis.value
        if (activatedAt == 0L) return false
        val durationMillis = 72L * 3600L * 1000L
        return System.currentTimeMillis() > (activatedAt + durationMillis)
    }

    fun getFreeTrialRemainingMillis(): Long {
        val activatedAt = freeTrialActivatedAtMillis.value
        if (activatedAt == 0L) return 72L * 3600L * 1000L
        val expiresAt = activatedAt + (72L * 3600L * 1000L)
        val remaining = expiresAt - System.currentTimeMillis()
        return if (remaining > 0) remaining else 0L
    }

    fun requestFreeTrialActivation(packageId: String) {
        if (freeTrialActivatedAtMillis.value == 0L) {
            pendingTrialPackageId.value = packageId
            showFreeTrialConfirmationDialog.value = true
        } else {
            activateFreeTrialConfirmed(packageId)
        }
    }

    fun activateFreeTrialConfirmed(packageId: String, context: android.content.Context? = null) {
        val now = System.currentTimeMillis()
        val firstActivation = freeTrialActivatedAtMillis.value == 0L
        if (firstActivation) {
            freeTrialActivatedAtMillis.value = now
            sharedPrefs.edit().putLong("free_trial_activated_at", now).apply()
            val ctx = context ?: getApplication<Application>()
            NotificationHelper.scheduleFreeTrialNotifications(ctx, now)
        }
        showFreeTrialConfirmationDialog.value = false
        pendingTrialPackageId.value = null
        viewModelScope.launch {
            repository.enrollPackage(packageId)
            if (firstActivation) activationState.value = ActivationState.TrialStarted
        }
    }

    val academicYear = MutableStateFlow(sharedPrefs.getString("academic_year", "") ?: "")
    val academicDepartment = MutableStateFlow(ProductCatalog.fullDepartmentName(sharedPrefs.getString("academic_department", "") ?: ""))

    /** 1 or 2; 0 for who has not been asked yet. */
    val academicSemester = MutableStateFlow(sharedPrefs.getInt("academic_semester", 0))

    /** Older versions could save a product id here, which no screen recognises. */
    private fun known(progress: UserProgress) = progress.copy(activePackageId = progress.activePackageId?.let(ProductCatalog::homePackageFor))

    // UI state flows
    val userProgress: StateFlow<UserProgress> = repository.userProgress
        .map { saved -> known(saved ?: UserProgress()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProgress())

    val subjects: StateFlow<List<StudySubject>> = combine(
        repository.subjects,
        userProgress,
        academicDepartment
    ) { list, progress, department ->
        // Nobody studies or takes the exam of another department
        fun ofDepartment(packageId: String, name: String) = list.filter { it.packageId == packageId }.filter { it.name == name }
        val pkg = progress.activePackageId ?: "euee_natural"
        val filtered = when {
            pkg == "euee_social" -> list.filter { it.packageId == "euee_social" }
            pkg == "euee_natural" -> list.filter { it.packageId == "euee_natural" }
            pkg == "euee" -> {
                val preferredStream = sharedPrefs.getString("user_euee_stream", "natural") ?: "natural"
                if (preferredStream == "social") {
                    list.filter { it.packageId == "euee_social" }
                } else {
                    list.filter { it.packageId == "euee_natural" }
                }
            }
            pkg.startsWith("euee_") -> list.filter { it.packageId == pkg }
            pkg == "freshman_natural" || pkg == "freshman_social" -> list.filter { it.packageId == pkg }
            pkg == "aau_uat" -> list.filter { it.packageId == "aau_uat" }
            pkg == "uat_aastu_astu" -> list.filter { it.packageId == "uat_aastu_astu" }
            pkg == "uat_all" || pkg == "uat_bundle" -> list.filter { it.packageId == "aau_uat" || it.packageId == "uat_aastu_astu" }
            pkg.startsWith("uat") -> list.filter { it.packageId == "aau_uat" || it.packageId == "uat_aastu_astu" }
            // A COC student who has not chosen a field yet sees every field, never an empty page
            pkg == "coc" -> list.filter { it.packageId.startsWith("coc_") }
            pkg == "department" || pkg.startsWith("dept") -> ofDepartment("department", department)
            pkg == "exit_exam" || pkg.startsWith("exit") -> ofDepartment("exit_exam", exitExamOf(department))
            pkg == "grade12" || pkg == "grade11" || pkg == "grade10" || pkg == "grade9" -> {
                val preferredStream = sharedPrefs.getString("user_euee_stream", "natural") ?: "natural"
                if (preferredStream == "social") {
                    list.filter { it.packageId == "euee_social" }
                } else {
                    list.filter { it.packageId == "euee_natural" }
                }
            }
            else -> list.filter { it.packageId == pkg }
        }
        // Never the courses of another package: the home page says so when there are none
        filtered
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Navigation and screen management flows
    val currentTab = MutableStateFlow("home") // "home", "flashcards", "rank", "profile"

    // Tool package picker
    val enrollmentConfirmationPackage = MutableStateFlow<String?>(null) // Contains package ID like "euee", "grade12"

    // Subject operations
    val activeSubject = MutableStateFlow<StudySubject?>(null)
    val showStudyOptionsModal = MutableStateFlow(false)

    val selectedGradeFilter = MutableStateFlow("All") // "All", "Grade 9", "Grade 10", "Grade 11", "Grade 12"

    // Notes reading view
    /** The rows of the open subject. Nothing at first, so those of the subject before never stand in for them. */
    private fun <T> ofOpenSubject(rows: (String) -> Flow<List<T>>): Flow<List<T>> {
        var shown: String? = null
        return activeSubject.flatMapLatest { subject ->
            val isOther = subject?.id != shown
            shown = subject?.id
            val own = if (subject == null) flowOf(emptyList()) else rows(subject.id)
            if (isOther) own.onStart { emit(emptyList()) } else own
        }
    }

    private val rawNotes = ofOpenSubject(repository::getNotesBySubject)

    val activeNotes = combine(rawNotes, selectedGradeFilter, ::notesInReadingOrder)
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** The grade choices of the open subject's notes, before the chosen grade narrows [activeNotes] to that grade only. */
    val activeNoteGrades: StateFlow<List<String>> = rawNotes
        .map(::gradeLevelsOf)
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** What the contents page and the reader show, so a place in the one is the same place in the other. */
    private fun notesInReadingOrder(notes: List<SubjectNote>, grade: String): List<SubjectNote> =
        sortNotesByUnit(notesForGrade(notes, grade))

    val activeNoteIndex = MutableStateFlow(0)

    /** "white", "sepia" or "dark"; empty follows the app theme. */
    val readerPaper = MutableStateFlow(sharedPrefs.getString("reader_paper", "") ?: "")
    val readerTextScale = MutableStateFlow(sharedPrefs.getFloat("reader_text_scale", 1f))

    fun setReaderPaper(paper: String) {
        readerPaper.value = paper
        sharedPrefs.edit().putString("reader_paper", paper).apply()
    }

    fun setReaderTextScale(scale: Float) {
        readerTextScale.value = (Math.round(scale * 10) / 10f).coerceIn(0.8f, 1.8f)
        sharedPrefs.edit().putFloat("reader_text_scale", readerTextScale.value).apply()
    }
    val showNotesView = MutableStateFlow(false)
    val showNotesTableOfContents = MutableStateFlow(false)

    // Last studied note tracking for "Continue where you left off"
    val lastStudiedNoteId = MutableStateFlow<String?>(sharedPrefs.getString("last_studied_note_id", null))
    val lastStudiedSubjectId = MutableStateFlow<String?>(sharedPrefs.getString("last_studied_subject_id", null))

    // Smart Flashcards: Unit filtering and spaced review status
    val selectedFlashcardUnit = MutableStateFlow("All")

    /** "EUEE", "Grade 9" and so on, or "All": the grade a student practises, for questions and flashcards of every subject. Theirs to begin with, kept once they choose. */
    val studyGrade = MutableStateFlow(sharedPrefs.getString("study_grade", null) ?: gradeOf(sharedPrefs.getString("student_class_level", null)))

    /** The chapter to practise; "All" for the whole subject. */
    val questionUnit = MutableStateFlow("All")

    fun chooseStudyGrade(grade: String) {
        studyGrade.value = grade
        questionUnit.value = "All"
        selectedFlashcardUnit.value = "All"
        sharedPrefs.edit().putString("study_grade", grade).apply()
    }

    private fun gradeOf(classLevel: String?): String =
        listOf("EUEE", "Grade 9", "Grade 10", "Grade 11", "Grade 12").firstOrNull { it in (classLevel ?: "Grade 12 EUEE Prep") } ?: "All"

    private fun rawQuestions() = ofOpenSubject(repository::getQuestionsBySubject)

    private val gradeQuestions = combine(rawQuestions(), studyGrade) { questions, grade -> questionsOfGrade(questions, gradeToPractise(questions, grade)) }
        .flowOn(Dispatchers.Default).shareIn(viewModelScope, SharingStarted.WhileSubscribed(5000), replay = 1)

    /** The questions of this sitting. They stay as they are until the student leaves. */
    val activeQuestions = MutableStateFlow<List<ExamQuestion>>(emptyList())

    // Which questions the student has had, for each subject
    private val roundPrefs by lazy { application.getSharedPreferences("question_rounds", Context.MODE_PRIVATE) }
    private var seenSubject: String? = null
    private var seenQuestions: Set<String> = emptySet()
    private var lastSeenQuestion: String? = null

    private suspend fun questionsForSitting(subject: StudySubject, isExam: Boolean): List<ExamQuestion> {
        // Nothing is called empty while the lessons are still being put in the database
        val all = withTimeoutOrNull(60_000L) {
            combine(repository.getQuestionsBySubject(subject.id), isLibraryLoading) { questions, isLoading -> questions.takeIf { it.isNotEmpty() || !isLoading } }.first { it != null }
        }.orEmpty()
        return withContext(Dispatchers.Default) {
            // There is one exit exam, and it is always about all courses of the department
            val isExitExam = isExam && subject.packageId == "exit_exam"
            val fitting = if (isExitExam) all else questionsOfUnit(questionsOfGrade(all, gradeToPractise(all, studyGrade.value)), questionUnit.value)
            val seen = seenIn(subject.id)
            // All had their turn. The very last one waits, so it is not the first of the new round
            val left = if (fitting.all { it.id in seen }) seen - fitting.mapTo(HashSet()) { it.id } + fitting.filter { it.id == lastSeenQuestion }.map { it.id } else seen
            seenSubject = subject.id
            seenQuestions = left
            if (isExitExam) examOfAllCourses(all, ExitCourses.of(subject.id), EXIT_EXAM_QUESTIONS, left) else newFirst(fitting, left)
        }
    }

    private fun seenIn(subjectId: String): Set<String> = roundPrefs.getStringSet(subjectId, null).orEmpty().toSet()

    fun questionShown(question: ExamQuestion) {
        lastSeenQuestion = question.id
        if (question.subjectId != seenSubject) { // an exam that goes on after a restart
            seenSubject = question.subjectId
            seenQuestions = seenIn(question.subjectId)
        }
        if (question.id in seenQuestions) return
        seenQuestions = seenQuestions + question.id
        roundPrefs.edit().putStringSet(question.subjectId, seenQuestions).apply()
    }

    /** Every card of the open subject; null while they load. */
    val subjectFlashcards: StateFlow<List<Flashcard>?> = activeSubject.flatMapLatest { subject ->
        if (subject == null) flowOf(null)
        else repository.getFlashcardsBySubject(subject.id).map<List<Flashcard>, List<Flashcard>?> { it }.onStart { emit(null) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    /** The subjects that have cards; null while they are looked up. */
    val subjectsWithFlashcards: StateFlow<Set<String>?> = repository.getSubjectsWithFlashcards()
        // The cards of a subject come into the database when it is first opened
        .map<List<String>, Set<String>?> { repository.subjectsWithLessonFiles + it }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    /** True until the lessons are in the database, so screens show placeholders and not "nothing here". */
    val isLibraryLoading = MutableStateFlow(true)

    /** What the chosen subject really contains; null while it is being counted. */
    val subjectContent: StateFlow<SubjectContent?> = activeSubject.flatMapLatest { subject ->
        if (subject == null) flowOf(null)
        else combine(
            repository.getNotesBySubject(subject.id),
            repository.getQuestionsBySubject(subject.id),
            repository.getFlashcardsBySubject(subject.id),
            isLibraryLoading
        ) { notes, questions, cards, isLoading ->
            // Nothing is called missing while the lessons are still being put in the database
            SubjectContent(notes.size, questions.size, cards.size).takeUnless { isLoading && 0 in listOf(it.notes, it.questions, it.flashcards) }
        }
            .onStart { emit(null) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun showAllFlashcardSubjects() {
        showFlashcardSubjectDetailId.value = null
        activeSubject.value = null
        currentFlashcardIndex.value = 0
        isFlashcardFlipped.value = false
    }

    val showFlashcardSubjectDetailId = MutableStateFlow<String?>(null) // subjectId of currently expanded flashcard details
    val currentFlashcardIndex = MutableStateFlow(0)
    val isFlashcardFlipped = MutableStateFlow(false)

    val cardMasteredSet = MutableStateFlow<Set<String>>(sharedPrefs.getStringSet("card_mastered_ids", emptySet()) ?: emptySet())
    val cardDifficultSet = MutableStateFlow<Set<String>>(sharedPrefs.getStringSet("card_difficult_ids", emptySet()) ?: emptySet())

    // Practice / Exam Selection & Play
    val showModeSelectionModal = MutableStateFlow(false)
    val activeExamMode = MutableStateFlow<String?>(null) // "practice", "exam" or "review" of the answers afterwards
    val showExamStart = MutableStateFlow(false)
    val examFlags = MutableStateFlow<Set<String>>(emptySet())
    val examTimeIsUp = MutableStateFlow(false)
    val showContentPlayView = MutableStateFlow(false) // Whether notes, questions, or practice is being actively read/taken
    val contentLoading = MutableStateFlow(false)

    val currentQuestionIndex = MutableStateFlow(0)
    val userSelectedAnswers = MutableStateFlow<Map<String, String>>(emptyMap()) // QuestionId -> Selected Option "A", "B"...
    val revealedAnswers = MutableStateFlow<Set<String>>(emptySet()) // Revealed question IDs (for Exams / Practice modes)

    // One clock for the whole exam
    val timerRemainingSeconds = MutableStateFlow(0)
    private var examEndsAt = 0L
    private var timerJob: Job? = null

    // Score evaluation flow
    val showScoreResultModal = MutableStateFlow(false)
    val calculatedScorePercent = MutableStateFlow(0)
    val questionsCount = MutableStateFlow(0)
    val correctAnswersCount = MutableStateFlow(0)
    val openQuestionsCount = MutableStateFlow(0)

    // Material usage & progress tracking flows
    val readNotesSet = MutableStateFlow<Set<String>>(sharedPrefs.getStringSet("read_notes_ids", emptySet()) ?: emptySet())
    val answeredQuestionsSet = MutableStateFlow<Set<String>>(sharedPrefs.getStringSet("answered_questions_ids", emptySet()) ?: emptySet())

    // Saved / Bookmarked items
    val savedNotesSet = MutableStateFlow<Set<String>>(sharedPrefs.getStringSet("saved_notes_ids", emptySet()) ?: emptySet())
    val savedFlashcardsSet = MutableStateFlow<Set<String>>(sharedPrefs.getStringSet("saved_flashcards_ids", emptySet()) ?: emptySet())
    val savedQuestionsSet = MutableStateFlow<Set<String>>(sharedPrefs.getStringSet("saved_questions_ids", emptySet()) ?: emptySet())
    val savedTextbookBookmarksSet = MutableStateFlow<Set<String>>(sharedPrefs.getStringSet("saved_textbook_bookmarks", emptySet()) ?: emptySet())

    val showSavedNotesModal = MutableStateFlow(false)
    val showSavedFlashcardsModal = MutableStateFlow(false)
    val showSavedQuestionsModal = MutableStateFlow(false)
    val showSavedMaterialPickerModal = MutableStateFlow(false)
    val showSavedTextbooksModal = MutableStateFlow(false)

    // Full content of the items the student saved, across all subjects
    val savedNotes: StateFlow<List<SubjectNote>> = savedNotesSet
        .flatMapLatest { repository.getNotesByIds(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedQuestions: StateFlow<List<ExamQuestion>> = savedQuestionsSet
        .flatMapLatest { repository.getQuestionsByIds(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedFlashcards: StateFlow<List<Flashcard>> = savedFlashcardsSet
        .flatMapLatest { repository.getFlashcardsByIds(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Completion particles trigger
    val showCompletionParticles = MutableStateFlow(false)

    private val dailyBonusXp = MutableStateFlow(sharedPrefs.getInt("daily_bonus_xp", 0))

    /** The one XP total, shown on the dashboard, the profile and the sidebar. */
    val totalXp: StateFlow<Int> by lazy {
        combine(answeredQuestionsSet, readNotesSet, userProgress, dailyBonusXp) { answered, read, progress, bonus ->
            answered.size * 15 + read.size * 25 + progress.scoreCount * 10 + bonus
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
    }

    fun checkAndClaimDailyLoginBonus(): Boolean {
        val currentEpochDay = StudyDays.today()
        val lastClaimDay = sharedPrefs.getLong("last_daily_bonus_epoch_day", 0L)
        if (currentEpochDay > lastClaimDay) {
            dailyBonusXp.value += DAILY_BONUS_XP
            sharedPrefs.edit()
                .putLong("last_daily_bonus_epoch_day", currentEpochDay)
                .putInt("daily_bonus_xp", dailyBonusXp.value)
                .apply()
            // On the very first day there is nothing to welcome the student back to
            return lastClaimDay != 0L
        }
        return false
    }

    fun triggerCompletionCelebration() {
        viewModelScope.launch {
            showCompletionParticles.value = true
            delay(3500)
            showCompletionParticles.value = false
        }
    }

    private fun toggleIdInSet(flow: MutableStateFlow<Set<String>>, prefKey: String, id: String) {
        val current = flow.value.toMutableSet()
        val isAdded = current.add(id)
        if (!isAdded) current.remove(id)
        flow.value = current
        sharedPrefs.edit().putStringSet(prefKey, current).apply()
        confirm(if (isAdded) "done_saved" else "undo_unsaved")
    }

    fun toggleSaveNote(noteId: String) = toggleIdInSet(savedNotesSet, "saved_notes_ids", noteId)
    fun toggleSaveFlashcard(cardId: String) = toggleIdInSet(savedFlashcardsSet, "saved_flashcards_ids", cardId)
    fun toggleSaveQuestion(questionId: String) = toggleIdInSet(savedQuestionsSet, "saved_questions_ids", questionId)
    fun toggleSaveTextbookBookmark(editionFileName: String, pageNumber: Int) =
        toggleIdInSet(savedTextbookBookmarksSet, "saved_textbook_bookmarks", "${editionFileName}_$pageNumber")

    val subjectProgressMap: StateFlow<Map<String, Float>> = combine(
        combine(repository.getNoteKeys(), repository.getQuestionKeys(), repository.getFlashcardKeys(), ::Triple),
        combine(userProgress, readNotesSet, answeredQuestionsSet, ::Triple),
        cardMasteredSet
    ) { (notes, questions, flashcards), (progress, readNotes, answeredQuestions), knownCards ->
        computeSubjectProgress(
            notes = notes,
            questions = questions,
            flashcards = flashcards,
            completedSubjects = progress.completedSubjects.split(",").filter { it.isNotEmpty() }.toSet(),
            readNotes = readNotes,
            answeredQuestions = answeredQuestions,
            knownCards = knownCards
        )
    }.flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    fun markNoteAsRead(noteId: String) {
        if (readNotesSet.value.contains(noteId)) return
        val updated = readNotesSet.value + noteId
        readNotesSet.value = updated
        countStudied("notes")
        sharedPrefs.edit().putStringSet("read_notes_ids", updated).apply()
    }

    fun recordAnsweredQuestion(questionId: String) {
        if (answeredQuestionsSet.value.contains(questionId)) return
        val updated = answeredQuestionsSet.value + questionId
        answeredQuestionsSet.value = updated
        sharedPrefs.edit().putStringSet("answered_questions_ids", updated).apply()
    }

    // Payment Verification & Entitlement Overhaul State
    val purchaseRequest = MutableStateFlow<PurchaseRequest?>(null)
    val entitlements = repository.getEntitlements().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    /** The subjects, and with them the courses of the department that are open to the student and have lessons. */
    val subjectsAndCourses: StateFlow<List<StudySubject>> = combine(subjects, userProgress, entitlements, academicDepartment) { own, progress, _, department ->
        if (progress.activePackageId != "department") own
        else {
            val courses = com.example.data.departmentCurriculum(department).flatMap { it.second }.flatMap { it.second } + boughtCourses(progress)
            own + courses.distinctBy { it.id }.filter { it.id in repository.subjectsWithLessonFiles && !isSubjectLocked(it) }
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    enum class OrderCheck { Fine, Asking, NoAnswer, Refused }

    /** Only the bot can take the money for an order. An order of several courses shows where to pay after the bot said that it knows it. */
    val orderCheck = MutableStateFlow(OrderCheck.Fine)

    fun checkOrderAgain() {
        val order = purchaseRequest.value ?: return
        orderCheck.value = OrderCheck.Asking
        askServerForPrice(order)
    }

    /** Makes the order for exactly this product and opens its payment page. [department]: whose exit exam it is for. */
    fun placeOrder(product: Product, department: String? = null) {
        val amount = product.amount ?: return
        when (product.plan) {
            "sem1", "sem2" -> setSemesterFilter(product.plan)
            "full_year" -> setSemesterFilter("all")
        }
        val order = PurchaseRequest(
            reference = product.id,
            productId = product.id,
            category = product.category,
            stream = product.stream,
            academicYear = product.academicYear,
            department = product.department ?: department?.ifEmpty { null },
            plan = product.plan,
            amount = amount,
            currency = product.currency,
            language = currentLanguage.value
        )
        // Set right away, so the page can never show the price of an earlier order
        purchaseRequest.value = order
        orderCheck.value = if (product.courses.isEmpty()) OrderCheck.Fine else OrderCheck.Asking
        activationErrorMessage.value = null
        showFreeTrialPaywall.value = false
        enrollmentConfirmationPackage.value = null
        showPaymentVerificationScreen.value = true
        askServerForPrice(order)
    }

    /**
     * What the payment bot opens with: the product and the language, so nothing has to be chosen there again.
     * Telegram allows 64 characters, so university_ is written u_; the bot reads it back.
     */
    fun botLinkOf(order: PurchaseRequest): String = "${order.productId.replaceFirst(Regex("^university_"), "u_")}-${currentLanguage.value}"

    /** Without internet the price that came with the app stays. */
    private fun askServerForPrice(order: PurchaseRequest) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.savePurchaseRequest(order)
            // An order that was made in the meantime has its own answer
            fun answer(check: OrderCheck) { if (purchaseRequest.value?.productId == order.productId) orderCheck.compareAndSet(OrderCheck.Asking, check) }
            try {
                val response = TinatApiClient.apiService.getPrice(order.productId)
                if (TinatApiClient.isUnknownProduct(response.code(), response.errorBody()?.string())) {
                    if (purchaseRequest.value?.productId == order.productId) orderCheck.value = OrderCheck.Refused
                    return@launch
                }
                val serverPrice = response.body()?.takeIf { response.isSuccessful && it.success }?.amount ?: return@launch answer(OrderCheck.NoAnswer)
                if (serverPrice != order.amount && purchaseRequest.compareAndSet(order, order.copy(amount = serverPrice))) {
                    repository.savePurchaseRequest(order.copy(amount = serverPrice))
                }
                answer(OrderCheck.Fine)
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (e: Exception) {
                android.util.Log.w("StudyViewModel", "Price not checked: ${e.message}")
                answer(OrderCheck.NoAnswer)
            }
        }
    }

    enum class CourseRequestState { Writing, Sending, Sent, Failed, TooMany }

    val courseRequest = MutableStateFlow(CourseRequestState.Writing)

    fun requestCourse(wish: com.example.ui.api.CourseRequest) {
        if (courseRequest.value == CourseRequestState.Sending) return
        courseRequest.value = CourseRequestState.Sending
        viewModelScope.launch(Dispatchers.IO) {
            val answer = try {
                val response = TinatApiClient.apiService.requestCourse(wish)
                when {
                    response.isSuccessful && response.body()?.success == true -> CourseRequestState.Sent
                    response.code() == 429 -> CourseRequestState.TooMany
                    else -> CourseRequestState.Failed
                }
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (e: Exception) {
                android.util.Log.w("StudyViewModel", "Course request not sent: ${e.javaClass.simpleName}")
                CourseRequestState.Failed
            }
            // A form that was closed in the meantime starts empty next time
            courseRequest.compareAndSet(CourseRequestState.Sending, answer)
        }
    }

    /** Subjects that have notes or questions. A single course is sold only when it is one of them. */
    val subjectIdsWithLessons: StateFlow<Set<String>> =
        combine(repository.getNoteKeys(), repository.getQuestionKeys()) { notes, questions ->
            notes.mapTo(HashSet(repository.subjectsWithLessonFiles)) { it.subjectId }.apply { questions.mapTo(this) { it.subjectId } }
        }.flowOn(Dispatchers.Default).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    /** The subjects [product] opens, leaving out those that have no notes or questions yet. [department]: whose exit exam it is for. */
    fun subjectsWithLessons(product: Product, department: String? = null): kotlinx.coroutines.flow.Flow<List<String>> =
        combine(repository.subjects, subjectIdsWithLessons) { subjects, filled ->
            // EUEE opens both streams, but the student ordered one of them
            val packages = if (product.category == "euee") setOf(product.id)
                else product.entitlementIds().flatMapTo(HashSet()) { ProductCatalog.packagesUnlockedBy(it) }
            subjects.filter { subject ->
                val opened = when (product.category) {
                    "freshman" -> ProductCatalog.requiredProductForSubject(subject.id, subject.packageId) in product.entitlementIds()
                    // The lessons are for the department as a whole, and come with every course
                    "university" -> subject.id.startsWith("dept_") && subject.name == ProductCatalog.departmentNames[product.department]
                    "exit_exam" -> subject.packageId in packages && (department == null || subject.name == exitExamOf(department))
                    else -> subject.packageId in packages
                }
                opened && subject.id in filled
            }.map { it.name.substringBefore(" – ") }
        }

    val isSplashChecking = MutableStateFlow(true)

    val showPaymentVerificationScreen = MutableStateFlow(false)

    // User editing state
    val profileUsernameEditInput = MutableStateFlow(com.example.data.DEFAULT_USERNAME)
    val isProfileEditing = MutableStateFlow(false)

    init {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Seed database at startup if empty in background IO
                repository.seedDatabaseIfEmpty()
            } catch (t: Throwable) {
                android.util.Log.e("StudyViewModel", "Error seeding database: ${t.message}", t)
            }
            withTimeoutOrNull(3000L) { subjects.first { it.isNotEmpty() } }
            isLibraryLoading.value = false
        }

        // Keep username input in sync with loaded profile
        viewModelScope.launch {
            try {
                userProgress.collect { progress ->
                    profileUsernameEditInput.value = progress.username
                }
            } catch (t: Throwable) {
                android.util.Log.e("StudyViewModel", "Error collecting userProgress: ${t.message}", t)
            }
        }

        // Check entitlement on app launch if accessToken exists
        try {
            checkSavedEntitlementOnLaunch()
        } catch (t: Throwable) {
            android.util.Log.e("StudyViewModel", "Error initiating entitlement check: ${t.message}", t)
            isSplashChecking.value = false
        }
    }

    private fun checkSavedEntitlementOnLaunch() {
        viewModelScope.launch(Dispatchers.IO) {
            // Purchases are stored on the device, so the splash only waits for the local profile
            try {
                // Until the pages have it too, they would take the student for a new one and show the packages for a moment
                withTimeoutOrNull(SPLASH_AT_MOST) { combine(repository.userProgress.filterNotNull(), userProgress) { saved, shown -> known(saved) == shown }.first { it } }
            } finally {
                isSplashChecking.value = false
            }

            val savedToken = sharedPrefs.getString("access_token", null)
            if (savedToken.isNullOrEmpty()) return@launch
            try {
                val response = TinatApiClient.apiService.getEntitlement("Bearer $savedToken")
                val body = response.body()
                if (response.isSuccessful && body?.success == true) {
                    val pkgId = body.`package`?.productId ?: body.`package`?.id ?: body.entitlement?.packageKey ?: "euee_natural"
                    val normalizedPkg = when (pkgId) {
                        "euee", "euee_prep", "grade12" -> "euee_natural"
                        else -> pkgId
                    }
                    // Already unlocked: leave the package the student is currently using selected
                    val current = repository.userProgress.first()
                    val alreadyUnlocked = current?.paymentStatus == "approved" &&
                        normalizedPkg in current.purchasedPackageId.split(",").map { it.trim() }
                    if (!alreadyUnlocked) repository.approvePayment(packageId = normalizedPkg)
                    repository.grantEntitlement(productId = normalizedPkg)
                } else if (TinatApiClient.isAnswerFromOurServer(response.errorBody()?.string()) &&
                    (response.code() == 401 || response.code() == 404)
                ) {
                    // Clear invalid or revoked token. While the server is down its host also answers 404,
                    // and that must never cost a student their purchase.
                    sharedPrefs.edit().remove("access_token").apply()
                }
            } catch (t: Throwable) {
                // Offline or network glitch: retain offline functionality
            }
        }
    }

    /** Follows the clock on the wall, so it goes on while the app is closed, as in a real exam. */
    private fun runExamClock(endsAt: Long) {
        examEndsAt = endsAt
        fun left() = ((endsAt - System.currentTimeMillis() + 999) / 1000).toInt().coerceAtLeast(0)
        timerRemainingSeconds.value = left()
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (left() > 0) {
                timerRemainingSeconds.value = left()
                delay(500)
            }
            timerRemainingSeconds.value = 0
            examTimeIsUp.value = true
            finishExam()
        }
    }

    /** The explanation of the exam page does not cost the student time. */
    fun restartExamClock() {
        if (activeExamMode.value != "exam") return
        runExamClock(System.currentTimeMillis() + examSeconds(activeQuestions.value.size) * 1000L)
        saveExam()
    }

    fun stopTimer() {
        timerJob?.cancel()
    }

    fun goToQuestion(index: Int) {
        currentQuestionIndex.value = index.coerceIn(0, activeQuestions.value.lastIndex.coerceAtLeast(0))
        saveExam()
    }

    fun toggleExamFlag(questionId: String) {
        examFlags.value = examFlags.value.let { if (questionId in it) it - questionId else it + questionId }
        saveExam()
    }

    private fun saveExam() {
        if (activeExamMode.value == "practice" && !showScoreResultModal.value) return savePractice()
        val subject = activeSubject.value ?: return
        if (activeExamMode.value != "exam" || showScoreResultModal.value) return
        val exam = SavedExam(subject.id, examEndsAt, activeQuestions.value.map { it.id }, userSelectedAnswers.value, examFlags.value, currentQuestionIndex.value)
        sharedPrefs.edit().putString("exam_in_progress", exam.toJson()).apply()
    }

    private fun forgetSavedExam() = sharedPrefs.edit().remove("exam_in_progress").apply()

    /** The app was closed during an exam: the student goes on where they were, with the time that is left. */
    private var isExamComingBack = sharedPrefs.contains("exam_in_progress")

    private suspend fun continueSavedExam() {
        try {
            openSavedExam()
        } finally {
            isExamComingBack = false
        }
    }

    private suspend fun openSavedExam() {
        val exam = SavedExam.from(sharedPrefs.getString("exam_in_progress", null) ?: return) ?: return forgetSavedExam()
        isLibraryLoading.first { !it }
        val questions = withTimeoutOrNull(20_000L) {
            val byId = repository.getQuestionsBySubject(exam.subjectId).first { it.isNotEmpty() }.associateBy { it.id }
            exam.questionIds.mapNotNull(byId::get).takeIf { it.size == exam.questionIds.size }
        }
        // What the student bought is read from the database first; until then every subject looks locked
        val subject = withTimeoutOrNull(5_000L) {
            combine(subjects, userProgress, entitlements) { all, _, _ -> all.firstOrNull { it.id == exam.subjectId && !isSubjectLocked(it) } }.first { it != null }
        }
        // The questions changed with an update, or the subject is locked by now
        if (questions.isNullOrEmpty() || subject == null) return forgetSavedExam()
        if (showContentPlayView.value) return
        resetPlayState()
        activeSubject.value = subject
        activeQuestions.value = questions
        userSelectedAnswers.value = exam.answers
        revealedAnswers.value = emptySet()
        examFlags.value = exam.flags
        currentQuestionIndex.value = exam.index
        examTimeIsUp.value = false
        activeExamMode.value = "exam"
        sittingId = java.util.UUID.randomUUID().toString()
        sittingSeconds = 0
        sittingSince = exam.endsAt - examSeconds(questions.size) * 1000L
        showContentPlayView.value = true
        runExamClock(exam.endsAt)
    }

    fun finishExam() {
        if (activeExamMode.value == "review" || showScoreResultModal.value) return // it has its result already
        stopTimer()
        forgetSavedExam()
        val answers = userSelectedAnswers.value
        val all = activeQuestions.value
        // In an exam a question without an answer is wrong. In practice only the questions the student reached count
        val questions = if (activeExamMode.value == "exam") all
            else all.take(maxOf(currentQuestionIndex.value, all.indexOfLast { it.id in answers }) + 1)
        val correct = questions.count { isRight(it, answers) }
        correctAnswersCount.value = correct
        openQuestionsCount.value = questions.count { it.id !in answers }
        questionsCount.value = questions.size
        calculatedScorePercent.value = if (questions.isNotEmpty()) (correct * 100) / questions.size else 0
        activeSubject.value?.takeIf { questions.isNotEmpty() }?.let { subject ->
            sharedPrefs.edit().putInt("last_score_percent", calculatedScorePercent.value).putLong("last_score_day", StudyDays.today())
                .putString("last_score_subject_id", subject.id).putString("last_score_subject", subject.name.substringBefore(" – ")).apply()
        }
        logSitting(questions, activeExamMode.value ?: "practice")
        sittingId = "" // it has its result, so leaving it adds nothing
        activeSubject.value?.takeIf { activeExamMode.value == "practice" }?.let { subject ->
            forgetPractice(subject.id)
            viewModelScope.launch(logging) { log.forgetPractice(subject.id) }
            activeQuestions.value = questions // the answers afterwards are about what was reached
        }
        showScoreResultModal.value = true
        viewModelScope.launch { repository.incrementExamScore(correct * 10) }
    }

    /** After an exam: every question again, with the right answer and why. */
    fun reviewExam(from: Int = 0) {
        activeExamMode.value = "review"
        showScoreResultModal.value = false
        revealedAnswers.value = activeQuestions.value.map { it.id }.toSet()
        currentQuestionIndex.value = from.coerceIn(0, activeQuestions.value.lastIndex.coerceAtLeast(0))
    }

    // Free Trial Limitation Checking Logic
    fun checkFreeTrialAccess(subject: StudySubject): Boolean {
        if (isSubjectLocked(subject)) {
            // Block access and show custom upgrade premium dialogue!
            paywallPackageIdForUpgrade.value = offerFor(subject)
            showFreeTrialPaywall.value = true
            return false
        }

        return true
    }

    /** What the paywall opens with: a department course can be bought alone, other lessons come with their package. */
    private fun offerFor(subject: StudySubject): String =
        ProductCatalog.courseProduct(ProductCatalog.departmentKeyFor(academicDepartment.value), subject.id)?.id ?: subject.packageId

    /** The department courses the student bought one by one. */
    fun boughtCourses(progress: UserProgress): List<StudySubject> =
        if (progress.paymentStatus != "approved") emptyList() else progress.purchasedPackageId.split(",").flatMap { ProductCatalog.coursesOf(it.trim()) }.distinctBy { it.id }

    /** The shared lessons of a department come with any of its courses, because most courses have no lessons of their own yet. */
    private fun comesWithACourse(progress: UserProgress, subject: StudySubject): Boolean =
        subject.packageId == "department" && progress.paymentStatus == "approved" &&
            progress.purchasedPackageId.split(",").any { ProductCatalog.departmentOfCourses(it.trim()) == subject.name }

    /** True when anything of this kind was bought: one semester, one stream or one course is enough to open its page. */
    fun ownsPackage(progress: UserProgress, packageId: String): Boolean =
        progress.paymentStatus == "approved" && progress.purchasedPackageId.ifEmpty { progress.activePackageId ?: "euee_natural" }.split(",").map { it.trim() }
            .any { it.isNotEmpty() && ProductCatalog.familyOf(it) == ProductCatalog.familyOf(packageId) }

    /** The home page of what the student bought of this kind; null when they did not buy any. */
    fun ownHomeOf(packageId: String): String? =
        userProgress.value.purchasedPackageId.split(",").filter { it.isNotBlank() }.map { ProductCatalog.homePackageFor(it.trim()) }
            .firstOrNull { ProductCatalog.familyOf(it) == ProductCatalog.familyOf(packageId) }

    fun isPackagePurchased(purchasedPkgString: String, targetPackageId: String): Boolean {
        val target = if (targetPackageId == "euee") "euee_natural" else targetPackageId
        return purchasedPkgString.split(",").map { it.trim() }.filter { it.isNotEmpty() }
            .any { it == target || target in ProductCatalog.packagesUnlockedBy(it) }
    }

    // Helper to check lock status for UI icons
    fun isSubjectLocked(subject: StudySubject): Boolean {
        // 1. Check fine-grained ProductCatalog entitlement requirement
        val requiredProduct = ProductCatalog.requiredProductForSubject(subject.id, subject.packageId)
        val userEntitlements = entitlements.value.map { it.productId }.toSet()

        if (requiredProduct != null) {
            // Unlocked if user holds exact requirement or bundle granting it
            if (userEntitlements.any { granted -> ProductCatalog.grants(granted, requiredProduct) }) {
                return false
            }
        }

        // 2. Check legacy package purchase fallback
        val progress = userProgress.value
        val isApproved = progress.paymentStatus == "approved"

        val effectivePurchased = if (progress.purchasedPackageId.isNotEmpty()) {
            progress.purchasedPackageId
        } else if (isApproved) {
            progress.activePackageId ?: "euee_natural"
        } else {
            ""
        }

        if (boughtCourses(progress).any { it.id == subject.id } || comesWithACourse(progress, subject)) return false

        val isPurchased = isPackagePurchased(effectivePurchased, subject.packageId)

        if (isApproved && isPurchased) {
            return false // Unlocked for purchased package
        }

        // If 72h free trial has expired, lock all trial subjects
        if (isFreeTrialExpired()) {
            return true
        }

        val id = subject.id
        // Free trial rules for each package: exactly 2 selected subjects are open, all others locked
        return when (subject.packageId) {
            "freshman_natural" -> {
                // Exactly one subject free trial per semester: English 1 (Sem 1) and Anthropology (Sem 2)
                !(id == "freshman_nat_english_1" || id == "freshman_nat_anthropology")
            }
            "freshman_social" -> {
                // Exactly one subject free trial per semester: English 1 (Sem 1) and Geography (Sem 2)
                !(id == "freshman_soc_english_1" || id == "freshman_soc_geography")
            }
            "euee_natural" -> {
                // Biology and English are open for free trial
                !(id == "biology" || id == "euee_nat_english")
            }
            "euee_social" -> {
                // Geography and English are open for free trial
                !(id == "euee_soc_geography" || id == "euee_soc_english")
            }
            // The same two subjects as in EUEE prep
            "remedial_natural" -> {
                !(id == "remedial_nat_biology" || id == "remedial_nat_english")
            }
            "remedial_social" -> {
                !(id == "remedial_soc_geography" || id == "remedial_soc_english")
            }
            "aau_uat" -> {
                !(id == "uat_verbal" || id == "uat_quantitative")
            }
            "uat_aastu_astu" -> {
                !(id == "uat_tech_maths" || id == "uat_tech_verbal")
            }
            "uat_all", "uat_bundle" -> {
                !(id == "uat_verbal" || id == "uat_tech_maths")
            }
            // Department courses are paid one by one, so none of them is in the free trial
            "department" -> true
            // The trial opens the exit exam of the student's own department
            "exit_exam" -> {
                !(subject.name == exitExamOf(academicDepartment.value) ||
                    (academicDepartment.value.isBlank() && (id == "exit_cs" || id == "exit_management")))
            }
            // All COC packages have NO free trial (100% locked)
            else -> true
        }
    }

    // Selection routines
    fun selectSubject(subject: StudySubject) {
        if (!checkFreeTrialAccess(subject)) {
            return
        }

        activeSubject.value = subject
        showStudyOptionsModal.value = true
    }

    /** The part of the timer page that a widget asked for: "timer", "tasks" or "add_task". */
    val toolRequest = MutableStateFlow<String?>(null)

    /** Every widget opens its own page: "streak", "calendar", "timer", "tasks" or "add_task". */
    fun openFromWidget(what: String) {
        if (activeExamMode.value == "exam" || isExamComingBack || !isOnboardingCompleted.value) return
        // These are windows of their own and would lie on top of the page
        showStudyOptionsModal.value = false
        showModeSelectionModal.value = false
        showSavedMaterialPickerModal.value = false
        showFreeTrialPaywall.value = false
        streakPage.value = null
        isStreakAsked.value = what == "streak"
        when (what) {
            "streak" -> {
                isToolsSidebarOpen.value = false
                streakPage.value = if (checkAndClaimDailyLoginBonus()) StreakPage.NewDay else StreakPage.Look
            }
            "calendar" -> openToolScreen("calendar")
            "history" -> openToolScreen("history")
            else -> {
                toolRequest.value = what
                openToolScreen("timer_tasks")
            }
        }
    }

    /** From a reminder or the streak page straight to the subject. */
    fun openSubject(subjectId: String) {
        // Another subject would end the exam the student is in, or is about to go on with
        if (activeExamMode.value == "exam" || isExamComingBack) return
        viewModelScope.launch {
            val course = findCourse(subjectId)
            if (course == null || !isOnboardingCompleted.value) return@launch
            // Whatever was open belongs to another subject
            resetPlayState()
            closeToolScreen()
            currentTab.value = "home"
            selectSubject(course)
        }
    }

    fun startNotes() {
        val sub = activeSubject.value ?: subjects.value.firstOrNull()
        if (sub == null) return
        if (isSubjectLocked(sub)) {
            showStudyOptionsModal.value = false
            paywallPackageIdForUpgrade.value = offerFor(sub)
            showFreeTrialPaywall.value = true
            return
        }
        // The contents page chooses the grade; a filter from another subject must not narrow this one first
        selectedGradeFilter.value = "All"
        activeSubject.value = sub
        showStudyOptionsModal.value = false
        showNotesTableOfContents.value = true
    }

    fun openNoteUnit(index: Int) {
        activeNoteIndex.value = index.coerceAtLeast(0)
        showNotesTableOfContents.value = false
        showNotesView.value = true
    }

    fun recordNoteStudied(note: SubjectNote) {
        lastStudiedNoteId.value = note.id
        lastStudiedSubjectId.value = note.subjectId
        stopAt(StudyPlace(note.subjectId, "notes", activeNoteIndex.value + 1, itemId = note.id, grade = selectedGradeFilter.value, scroll = placeInNote(note)))
        sharedPrefs.edit()
            .putString("last_studied_note_id", note.id)
            .putString("last_studied_subject_id", note.subjectId)
            .apply()
    }

    /** The student said if they knew the card. Known and still learning both count as studied. */
    fun cardRated(subject: StudySubject, isKnown: Boolean) = write {
        log.count(StudyDays.today(), cards = 1)
        addToToday("cards", subject, right = if (isKnown) 1 else 0, total = 1)
    }

    fun markFlashcardMastered(cardId: String) {
        val wasMastered = cardMasteredSet.value.contains(cardId)
        val updatedMastered = if (wasMastered) {
            cardMasteredSet.value - cardId
        } else {
            cardMasteredSet.value + cardId
        }
        val diffUpdated = cardDifficultSet.value - cardId
        cardMasteredSet.value = updatedMastered
        cardDifficultSet.value = diffUpdated
        sharedPrefs.edit()
            .putStringSet("card_mastered_ids", updatedMastered)
            .putStringSet("card_difficult_ids", diffUpdated)
            .apply()
    }

    fun markFlashcardDifficult(cardId: String) {
        val wasDifficult = cardDifficultSet.value.contains(cardId)
        val updatedDifficult = if (wasDifficult) {
            cardDifficultSet.value - cardId
        } else {
            cardDifficultSet.value + cardId
        }
        val mastUpdated = cardMasteredSet.value - cardId
        cardDifficultSet.value = updatedDifficult
        cardMasteredSet.value = mastUpdated
        sharedPrefs.edit()
            .putStringSet("card_difficult_ids", updatedDifficult)
            .putStringSet("card_mastered_ids", mastUpdated)
            .apply()
    }

    fun navigateToSourceNote(subjectId: String, grade: String, unit: String) {
        viewModelScope.launch {
            val sub = subjectsAndCourses.value.find { it.id == subjectId } ?: activeSubject.value ?: return@launch
            val unitNumber = Regex("""(?:Unit|Chapter)\s*(\d+)""", RegexOption.IGNORE_CASE).find(unit)?.groupValues?.get(1)
                ?: unit.filter(Char::isDigit)
            // EUEE cards name their topic, other cards the unit of their grade
            val topic = unit.replace(Regex("""^(?:Unit|Chapter)\s*\d+\s*[-:–—]?\s*""", RegexOption.IGNORE_CASE), "")
            openNote(
                sub, grade,
                { topic.length > 3 && (it.unit.contains(topic, ignoreCase = true) || it.title.contains(topic, ignoreCase = true)) },
                { unitNumber.isNotEmpty() && Regex("""(?:Unit|Chapter)\s*(\d+)""", RegexOption.IGNORE_CASE).find("${it.unit} ${it.title}")?.groupValues?.get(1) == unitNumber }
            )
        }
    }

    /** Opens the first note that fits; the next test counts only when no note passes the one before it. */
    private suspend fun openNote(subject: StudySubject, grade: String = "All", vararg fits: (SubjectNote) -> Boolean) {
        activeSubject.value = subject
        selectedGradeFilter.value = grade.ifBlank { "All" }
        val notes = notesInReadingOrder(repository.getNotesBySubject(subject.id).firstOrNull().orEmpty(), selectedGradeFilter.value)
        activeNoteIndex.value = fits.firstNotNullOfOrNull { fit -> notes.indexOfFirst(fit).takeIf { it >= 0 } } ?: 0
        showNotesTableOfContents.value = false
        showStudyOptionsModal.value = false
        showNotesView.value = true
    }

    /** The grades a student can practise in this subject; empty when it is not split into grades. */
    val questionGrades: StateFlow<List<String>> = rawQuestions()
        .map { questions -> questions.mapTo(HashSet()) { it.grade }.sortedBy { it.filter(Char::isDigit).toIntOrNull() ?: 0 }.takeIf { it.size > 1 }.orEmpty() }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** The chapters to choose from. Unit 1 is something else in every grade, so a mix of grades has none. */
    val questionUnits: StateFlow<List<String>> = gradeQuestions
        .map { questions -> if (questions.distinctBy { it.grade }.size > 1) emptyList() else unitsInOrder(questions.map { it.unit }).takeIf { it.size > 1 }.orEmpty() }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** How long an exam with the chosen grade and chapter can be. */
    val examSizeChoices: StateFlow<List<Int>> = combine(gradeQuestions, questionUnit) { questions, unit ->
        if (questions.isNotEmpty() && activeSubject.value?.packageId == "exit_exam") listOf(minOf(EXIT_EXAM_QUESTIONS, questions.size))
        else examSizes(questionsOfUnit(questions, unit).size)
    }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** [unit]: the unit that is chosen when the page opens. */
    /** The course of the exit exam that was tapped; the subject itself is the whole exam. */
    val exitCourse = MutableStateFlow<String?>(null)

    fun initiateModeSelection(unit: String = "All", course: String? = null) {
        exitCourse.value = course
        val sub = activeSubject.value ?: subjects.value.firstOrNull()
        if (sub == null) return
        if (isSubjectLocked(sub)) {
            showStudyOptionsModal.value = false
            paywallPackageIdForUpgrade.value = offerFor(sub)
            showFreeTrialPaywall.value = true
            return
        }
        activeSubject.value = sub
        questionUnit.value = unit
        showStudyOptionsModal.value = false
        showModeSelectionModal.value = true
    }

    val showTextbookReader = MutableStateFlow(false)

    /** The book that is coming in now. It goes on when the page is closed or the phone is turned. */
    val bookDownload = MutableStateFlow<BookDownload?>(null)
    val bookDownloadFailed = MutableStateFlow(false)

    /** Goes up with every book that came in, so pages look again at what is on the phone. */
    val booksChanged = MutableStateFlow(0)

    private var bookJob: Job? = null

    private fun bookFile(book: TextbookEdition) = File(File(getApplication<Application>().filesDir, "official_textbooks"), book.fileName)

    fun downloadBooks(books: List<TextbookEdition>) {
        if (bookDownload.value != null || books.isEmpty()) return
        startDownload(BookDownload(books.first(), 0, rest = books.drop(1)))
    }

    private fun startDownload(first: BookDownload) {
        bookDownloadFailed.value = false
        bookDownload.value = first
        val before = bookJob
        bookJob = viewModelScope.launch {
            before?.join() // two downloads must never write in the same file
            withContext(Dispatchers.IO) { bookFile(first.book).parentFile?.mkdirs() }
            val books = listOf(first.book) + first.rest
            books.forEachIndexed { i, book ->
                if (i > 0) bookDownload.value = BookDownload(book, 0, rest = books.drop(i + 1))
                val url = book.downloadUrl ?: OfficialBookLinks.urls[book.fileName]
                val isHere = url != null && downloadTextbookToCache(url, bookFile(book)) { percent ->
                    bookDownload.update { if (it == null || it.isPaused || it.book != book) it else it.copy(percent = percent) }
                }
                ensureActive()
                if (!isHere) bookDownloadFailed.value = true
                booksChanged.value += 1
            }
            bookDownload.value = null
            if (!bookDownloadFailed.value) confirm("done_book")
        }
    }

    /** Takes the book off the phone. The saved pages stay marked for when it is downloaded again. */
    fun deleteBook(book: TextbookEdition) {
        if (bookDownload.value?.book == book) return
        viewModelScope.launch {
            withContext(Dispatchers.IO) { bookFile(book).delete(); partOfBook(bookFile(book)).delete() }
            booksChanged.value += 1
        }
    }

    fun pauseBookDownload() {
        bookDownload.value = bookDownload.value?.copy(isPaused = true) ?: return
        bookJob?.cancel()
    }

    fun resumeBookDownload() {
        val paused = bookDownload.value?.takeIf { it.isPaused } ?: return
        startDownload(paused.copy(isPaused = false))
    }

    fun stopBookDownload() {
        val stopped = bookDownload.value ?: return
        val before = bookJob
        before?.cancel()
        bookDownload.value = null
        bookJob = viewModelScope.launch(Dispatchers.IO) {
            before?.join()
            partOfBook(bookFile(stopped.book)).delete()
        }
    }

    fun startTextbook() {
        showStudyOptionsModal.value = false
        showTextbookReader.value = true
    }

    /** Decides the order of the cards. A new one for every visit, so a deck does not always open on the same card. */
    val cardOrder = MutableStateFlow(kotlin.random.Random.nextInt())

    fun shuffleCards() {
        cardOrder.value = kotlin.random.Random.nextInt()
        currentFlashcardIndex.value = 0
        isFlashcardFlipped.value = false
    }

    fun startFlashcards() {
        val subject = activeSubject.value ?: subjects.value.firstOrNull()
        if (subject != null) {
            if (isSubjectLocked(subject)) {
                showStudyOptionsModal.value = false
                paywallPackageIdForUpgrade.value = offerFor(subject)
                showFreeTrialPaywall.value = true
                return
            }
            showFlashcardSubjectDetailId.value = subject.id
            val place = placeOf(subject.id, "cards")?.takeIf { it.number > 1 }
            selectedFlashcardUnit.value = place?.unit ?: "All"
            shuffleCards()
            // The same pile in the same order, at the card where the student stopped
            if (place != null) {
                studyGrade.value = place.grade
                cardOrder.value = place.order
                currentFlashcardIndex.value = place.number - 1
            }
        }
        showStudyOptionsModal.value = false
        currentTab.value = "flashcards"
    }

    fun startSubjectMode(mode: String, size: Int = Int.MAX_VALUE) { // "practice" or "exam"
        val sub = activeSubject.value ?: return
        showModeSelectionModal.value = false
        showExamStart.value = false
        if (isSubjectLocked(sub)) {
            paywallPackageIdForUpgrade.value = offerFor(sub)
            showFreeTrialPaywall.value = true
            return
        }
        forgetSavedExam()
        activeExamMode.value = mode
        sittingId = java.util.UUID.randomUUID().toString()
        sittingSeconds = 0
        sittingSince = 0L
        activeQuestions.value = emptyList()
        currentQuestionIndex.value = 0
        userSelectedAnswers.value = emptyMap()
        revealedAnswers.value = emptySet()
        examFlags.value = emptySet()
        examTimeIsUp.value = false

        sittingJob?.cancel()
        sittingJob = viewModelScope.launch {
            contentLoading.value = true
            activeQuestions.value = questionsForSitting(sub, mode == "exam").take(size)
            contentLoading.value = false
            sittingSince = System.currentTimeMillis()
            showContentPlayView.value = true
            if (mode == "exam" && activeQuestions.value.isNotEmpty()) restartExamClock()
        }
    }

    private var sittingJob: Job? = null

    fun resetPlayState() {
        leavePractice()
        sittingJob?.cancel() // left while the questions were still loading
        stopTimer()
        if (activeExamMode.value == "exam") forgetSavedExam()
        showContentPlayView.value = false
        showNotesView.value = false
        showNotesTableOfContents.value = false
        showTextbookReader.value = false
        showStudyOptionsModal.value = false
        showModeSelectionModal.value = false
        showExamStart.value = false
        showSavedMaterialPickerModal.value = false
        showScoreResultModal.value = false
        contentLoading.value = false
        activeExamMode.value = null
    }

    fun openSavedNote(note: SubjectNote) {
        val sub = subjectsAndCourses.value.find { it.id == note.subjectId } ?: activeSubject.value ?: return
        showSavedNotesModal.value = false
        showSavedMaterialPickerModal.value = false
        viewModelScope.launch { openNote(sub, "All", { it.id == note.id }) }
    }

    /** A saved book page to open first, as file name and page. */
    val textbookPageToOpen = MutableStateFlow<Pair<String, Int>?>(null)

    fun openSavedTextbookPage(subject: StudySubject, fileName: String, page: Int) {
        activeSubject.value = subject
        textbookPageToOpen.value = fileName to page
        showSavedTextbooksModal.value = false
        showTextbookReader.value = true
    }

    /** In practice the first tap is the answer. In an exam it can be changed until the exam is handed in. */
    fun selectAnswer(questionId: String, option: String) {
        val current = userSelectedAnswers.value.toMutableMap()
        if (questionId !in current) countStudied("questions")
        current[questionId] = option
        userSelectedAnswers.value = current
        if (activeExamMode.value != "exam") revealedAnswers.value += questionId
        saveExam()
        recordAnsweredQuestion(questionId)
    }

    fun enrollInPackage(packageId: String) {
        viewModelScope.launch {
            if (packageId == "euee_social") {
                sharedPrefs.edit().putString("user_euee_stream", "social").apply()
            } else if (packageId == "euee_natural") {
                sharedPrefs.edit().putString("user_euee_stream", "natural").apply()
            }
            repository.enrollPackage(packageId)
            enrollmentConfirmationPackage.value = null
        }
    }

    fun resetEnrollment() {
        viewModelScope.launch {
            repository.resetEnrollment()
            currentTab.value = "home"
            // Reset trial accessed subjects tracking
            sharedPrefs.edit().apply {
                remove("accessed_freshman_subjects")
                remove("accessed_freshman_natural_subjects")
                remove("accessed_freshman_social_subjects")
                remove("accessed_euee_subjects")
                remove("accessed_uat_subjects")
                remove("accessed_trial_subjects")
                apply()
            }
        }
    }

    fun submitUsername() {
        viewModelScope.launch {
            val typed = profileUsernameEditInput.value.trim()
            val opensAll = OwnerCode.matches(typed)
            val newName = if (opensAll) OwnerCode.nameIn(typed) else typed
            repository.updateUsername(newName)
            studentName.value = newName
            sharedPrefs.edit().putString("student_name", newName).apply()
            isProfileEditing.value = false
            if (opensAll) repository.unlockEverything()
            successMessage.value = if (opensAll) "success_all_unlocked" else "success_name_saved"
        }
    }

    fun toggleCompleteSubject(subjectId: String) {
        viewModelScope.launch {
            repository.completeSubject(subjectId)
        }
    }

    val activationErrorMessage = MutableStateFlow<String?>(null)
    val activationState = MutableStateFlow<ActivationState?>(null)

    /** Translation key of a short "done" message shown over any screen. */
    val successMessage = MutableStateFlow<String?>(null)

    fun activatePremiumWithRedeemCode(phoneNumber: String, redeemCode: String, packageId: String): Boolean {
        activationErrorMessage.value = null
        val phoneToSend = phoneNumberOrNull(phoneNumber)
        val code = redeemCodeOf(redeemCode)
        if (phoneToSend == null || code.isEmpty()) {
            activationErrorMessage.value = TranslationManager.get(if (phoneToSend == null) "error_phone" else "error_code_missing", currentLanguage.value)
            return false
        }

        if (activationState.value != null) return false
        activationState.value = ActivationState.Checking
        viewModelScope.launch {
            val startedAt = System.currentTimeMillis()
            var result: ActivationState? = null
            var error: String? = null
            try {
                val response = TinatApiClient.apiService.activatePurchase(ActivateRequest(phone = phoneToSend, code = code))
                val body = response.body()
                if (response.isSuccessful && body?.success == true) {
                    if (!body.accessToken.isNullOrEmpty()) {
                        sharedPrefs.edit().putString("access_token", body.accessToken).apply()
                    }
                    val returnedPkg = body.`package`?.productId ?: body.`package`?.id
                    unlockPackage(if (!returnedPkg.isNullOrEmpty()) returnedPkg else packageId.ifEmpty { "euee_natural" })
                    result = ActivationState.Unlocked(body.`package`?.name?.takeIf { it.isNotBlank() }, phoneToSend)
                } else {
                    val errorCode = TinatApiClient.parseErrorCode(response.errorBody()?.string())
                    error = TinatApiClient.mapErrorCodeToUserMessage(errorCode, response.code(), currentLanguage.value)
                }
            } catch (e: java.io.IOException) {
                error = TranslationManager.get("error_no_connection", currentLanguage.value)
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (e: Exception) {
                android.util.Log.e("StudyViewModel", "Activation failed", e)
                error = TranslationManager.get("error_server_busy", currentLanguage.value)
            }
            delay((MIN_CHECKING_MS - (System.currentTimeMillis() - startedAt)).coerceAtLeast(0L))
            activationErrorMessage.value = error
            activationState.value = result
        }
        return true
    }

    private suspend fun unlockPackage(productId: String) {
        val normalizedPkg = when (productId) {
            "euee", "euee_prep", "grade12" -> "euee_natural"
            else -> productId
        }
        repository.approvePayment(packageId = normalizedPkg)
        repository.grantEntitlement(productId = normalizedPkg)
        ProductCatalog.get(normalizedPkg)?.takeIf { it.category == "university" }?.let {
            val semester = when (it.field ?: it.plan) { "sem1" -> 1; "sem2" -> 2; else -> null }
            saveDepartmentSetup(ProductCatalog.departmentNames[it.department].orEmpty(), "Year ${it.academicYear}", semester)
        }
        if (ProductCatalog.familyOf(normalizedPkg) == "exit_exam") purchaseRequest.value?.takeIf { it.category == "exit_exam" }?.department?.let { saveDepartmentSetup(it, academicYear.value) }

        isOnboardingCompleted.value = true
        showPaymentVerificationScreen.value = false
        showFreeTrialPaywall.value = false
        resetPlayState()
        enrollmentConfirmationPackage.value = null
        activeSubject.value = null
        currentTab.value = "home"
        isSplashChecking.value = false
    }

    val studentName = MutableStateFlow(sharedPrefs.getString("student_name", "") ?: "")
    val studentEmail = MutableStateFlow(sharedPrefs.getString("student_email", "") ?: "")
    val studentClassLevel = MutableStateFlow(sharedPrefs.getString("student_class_level", "Grade 12 EUEE Prep") ?: "Grade 12 EUEE Prep")
    val studentGoal = MutableStateFlow(sharedPrefs.getString("student_goal", "") ?: "")
    val isOnboardingCompleted = MutableStateFlow(sharedPrefs.getBoolean("is_student_onboarded", false))

    /** [semester] is 1 or 2; null leaves it as it is. */
    fun saveDepartmentSetup(department: String, year: String, semester: Int? = null) {
        val dept = ProductCatalog.fullDepartmentName(department)
        academicDepartment.value = dept
        academicYear.value = year
        if (semester != null) academicSemester.value = semester
        sharedPrefs.edit()
            .putString("academic_department", dept)
            .putString("academic_year", year)
            .putInt("academic_semester", academicSemester.value)
            .apply()
    }

    fun saveStudentProfile(
        name: String,
        email: String = "",
        goal: String = "",
        language: String = "en",
        isDark: Boolean = false,
        classLevel: String = "Grade 12 EUEE Prep"
    ) {
        val opensAll = OwnerCode.matches(name)
        val trimmedName = if (opensAll) OwnerCode.nameIn(name) else name.trim()
        val trimmedEmail = email.trim()
        val trimmedGoal = goal.trim()
        val trimmedLevel = classLevel.trim()

        studentName.value = if (trimmedName.isNotEmpty()) trimmedName else com.example.data.DEFAULT_USERNAME
        studentEmail.value = trimmedEmail
        studentGoal.value = trimmedGoal
        studentClassLevel.value = trimmedLevel
        // The grade chosen earlier stays, unless the student is in another class now
        if (!sharedPrefs.contains("study_grade") || sharedPrefs.getString("student_class_level", null) != trimmedLevel) {
            studyGrade.value = gradeOf(trimmedLevel)
            sharedPrefs.edit().remove("study_grade").apply()
        }

        setLanguage(language)
        setDarkTheme(isDark)

        isOnboardingCompleted.value = true

        sharedPrefs.edit()
            .putString("student_name", studentName.value)
            .putString("student_email", trimmedEmail)
            .putString("student_class_level", trimmedLevel)
            .putString("student_goal", studentGoal.value)
            .putBoolean("is_student_onboarded", true)
            .apply()

        viewModelScope.launch {
            repository.updateUsername(studentName.value)
            repository.resetEnrollment()
            if (opensAll) repository.unlockEverything()
            isOnboardingCompleted.value = true
            confirm(if (opensAll) "success_all_unlocked" else "done_answers")
        }
    }

    /** The answers can be looked at and left alone; only saving them starts over with the package. */
    fun restartOnboarding() {
        currentTab.value = "home"
        isOnboardingCompleted.value = false
    }

    fun leaveOnboarding() {
        isOnboardingCompleted.value = true
    }

    // Last in the class, because it uses values from all over it
    init {
        viewModelScope.launch { continueSavedExam() }
        viewModelScope.launch(Dispatchers.Default) {
            isLibraryLoading.first { !it }
            // Has the lessons a student can open ready before they are asked for
            combine(subjects, entitlements, userProgress, academicDepartment) { all, _, _, department ->
                all.filter { !isSubjectLocked(it) && (it.packageId != "department" || it.name == department) }.map { it.id }
            }.distinctUntilChanged().collectLatest { ids -> ids.forEach { repository.prepareLessons(it) } }
        }
    }
}

/** "Economics Exit Exam" for "Economics", and for a name with its short form behind it. */
fun exitExamOf(department: String): String = department.substringBefore(" (") + " Exit Exam"
