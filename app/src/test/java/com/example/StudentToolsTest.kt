package com.example

import android.app.AlarmManager
import android.app.Application
import android.os.Looper
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.GradeAssessment
import com.example.data.GradeCourse
import com.example.data.StudentCalendarEvent
import com.example.data.StudyRepository
import com.example.data.StudyTask
import com.example.data.UserProgress
import com.example.ui.StudyViewModel
import com.example.ui.screens.AcademicCalendarScreen
import com.example.ui.screens.GradePlannerScreen
import com.example.ui.screens.StudyTimerScreen
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.time.LocalDate

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class StudentToolsTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()

  @get:Rule val rule = createComposeRule()

  private val app: Application get() = ApplicationProvider.getApplicationContext()
  private val dao get() = AppDatabase.getDatabase(app).studentToolsDao()
  private val alarms get() = shadowOf(app.getSystemService(AlarmManager::class.java)).scheduledAlarms

  /** The database stays open between tests, so each one starts from empty tables. */
  @Before
  fun emptyTables() = runBlocking {
    dao.getAllTasks().first().forEach { dao.deleteTask(it.id) }
    dao.getAllCalendarEvents().first().forEach { dao.deleteCalendarEvent(it.id) }
    dao.getAllAssessments().first().forEach { dao.deleteAssessment(it.id) }
    dao.getAllGradeCourses().first().forEach { dao.deleteGradeCourse(it.id) }
  }

  private fun viewModel(packageId: String = "euee_natural"): StudyViewModel {
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.seedDatabaseIfEmpty()
      repository.updateProgress(UserProgress(username = "Abebe", activePackageId = packageId))
    }
    return studyViewModel(app).apply { studentName.value = "Abebe" }
  }

  private fun waitFor(what: String, done: () -> Boolean) {
    repeat(500) {
      shadowOf(Looper.getMainLooper()).idle()
      if (done()) return rule.waitForIdle()
      Thread.sleep(20)
    }
    throw AssertionError("Never happened: $what")
  }

  @Test
  fun sampleDataGoesOnceAndTheStudentsOwnStays() = runBlocking {
    dao.insertGradeCourse(GradeCourse(id = "course_math", courseName = "Mathematics"))
    dao.insertAssessment(GradeAssessment(id = "math_a1", courseId = "course_math", assessmentName = "Quiz", weightPercent = 10.0, score = 8.0, maxScore = 10.0))
    dao.insertAssessment(GradeAssessment(id = "mine", courseId = "course_math", assessmentName = "My test", weightPercent = 10.0, score = 9.0, maxScore = 10.0))
    dao.insertGradeCourse(GradeCourse(id = "course_physics", courseName = "Physics"))
    dao.insertTask(StudyTask(id = "task_math_hw", title = "Sample", subject = "Mathematics", dueDateEpochDay = 1))
    dao.insertTask(StudyTask(id = "own_task", title = "Mine", subject = "", dueDateEpochDay = 1))
    dao.insertCalendarEvent(StudentCalendarEvent(id = "evt_math_exam", title = "Sample", subject = "", eventType = "Exam", dateEpochDay = 1))

    viewModel()
    waitFor("samples removed") { runBlocking { dao.getAllTasks().first() }.none { it.id == "task_math_hw" } && runBlocking { dao.getAllGradeCourses().first() }.size == 1 }
    assertEquals(listOf("mine"), dao.getAllAssessments().first().map { it.id })
    assertEquals(listOf("course_math"), dao.getAllGradeCourses().first().map { it.id })
    assertEquals(listOf("own_task"), dao.getAllTasks().first().map { it.id })
    assertTrue(dao.getAllCalendarEvents().first().isEmpty())

    viewModel()
    repeat(20) { shadowOf(Looper.getMainLooper()).idle(); Thread.sleep(20) }
    assertEquals(1, dao.getAllTasks().first().size)
    assertEquals(1, dao.getAllGradeCourses().first().size)
  }

  @Test
  fun timerSurvivesClosingTheAppAndCountsOnce() = runBlocking {
    val first = viewModel()
    first.chooseTimer(15)
    first.chooseTimerSubject("Biology")
    first.startTimerSession()
    val endsAt = first.focusTimer.value.endsAt!!
    assertTrue(alarms.any { it.triggerAtMs == endsAt })

    val reopened = viewModel()
    assertEquals(endsAt, reopened.focusTimer.value.endsAt)
    assertEquals("Biology", reopened.focusTimer.value.subject)
    reopened.pauseTimerSession()
    assertFalse(alarms.any { it.triggerAtMs == endsAt })
    val left = reopened.focusTimer.value.leftMs
    assertTrue(left in 14 * 60_000L..15 * 60_000L)
    assertEquals(left, viewModel().focusTimer.value.leftMs)
  }

  @Test
  fun timerThatEndedWhileTheAppWasClosedIsCountedOnce() = runBlocking {
    val first = viewModel()
    first.chooseTimer(25)
    first.startTimerSession()
    val prefs = File(app.applicationInfo.dataDir, "shared_prefs").listFiles()!!.map { it.nameWithoutExtension }
      .map { app.getSharedPreferences(it, 0) }.first { it.contains("timer_ends_at") }
    val ended = System.currentTimeMillis() - 60_000
    prefs.edit().putLong("timer_ends_at", ended).commit()

    val reopened = viewModel()
    waitFor("timer reset") { !reopened.focusTimer.value.isStarted }
    viewModel()
    repeat(20) { shadowOf(Looper.getMainLooper()).idle(); Thread.sleep(20) }
    val sessions = dao.getAllStudySessions().first()
    assertEquals(1, sessions.size)
    assertEquals(25, sessions.single().durationMinutes)
    assertEquals(ended, sessions.single().timestamp)
  }

  @Test
  fun newWeekPlanReplacesTheOldOneOnly() = runBlocking {
    val today = LocalDate.now().toEpochDay()
    fun event(id: String, day: Long) = StudentCalendarEvent(id = id, title = id, subject = "", eventType = "Study Session", dateEpochDay = day)
    listOf(event("plan_old", today), event("plan_done", today - 1), event("planet", today), event("mine", today)).forEach { dao.insertCalendarEvent(it) }
    dao.replaceWeekPlan(listOf(event("plan_new", today)), today)
    assertEquals(setOf("plan_new", "plan_done", "planet", "mine"), dao.getAllCalendarEvents().first().map { it.id }.toSet())
  }

  @Test
  fun gradesPageShowsWhatIsNeeded() {
    val viewModel = viewModel("freshman_natural")
    rule.setContent { MyApplicationTheme { GradePlannerScreen(viewModel) {} } }
    waitFor("package") { viewModel.userProgress.value.activePackageId == "freshman_natural" }
    rule.onNodeWithTag("empty_action").performClick()
    rule.onNodeWithTag("dialog_save").assertIsNotEnabled()
    rule.onNodeWithTag("course_name").performTextInput("Biology")
    rule.onNodeWithTag("credits_4").performScrollTo().performClick()
    rule.onNodeWithTag("dialog_save").performClick()
    waitFor("page data") { viewModel.gradeCourses.value.size == 1 }
    rule.waitForIdle()
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("grades_advice"))
    rule.onNodeWithTag("grades_advice").assertTextEquals("Abebe, you need 85% on the remaining 100%")

    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("score_add"))
    rule.onNodeWithTag("score_add").performClick()
    rule.onNodeWithTag("dialog_save").assertIsNotEnabled()
    rule.onNodeWithTag("score_kind_quiz").performScrollTo().performClick()
    // Nothing is typed: a quiz that counts 20 has 20 marks, and 15 of them is where the wheel stands
    rule.onNodeWithTag("score_sum").performScrollTo().assertTextEquals("This gives you 15 of 20")
    rule.onNodeWithTag("dialog_save").performClick()
    waitFor("page data") { viewModel.gradeAssessments.value.size == 1 }
    assertEquals(20.0, viewModel.gradeAssessments.value.single().weightPercent, 0.0)
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("grades_advice"))
    rule.onNodeWithTag("grades_advice").assertTextEquals("Abebe, you need 87.5% on the remaining 80%")
  }

  @Test
  fun taskAndExamDateCanBeAdded() {
    val viewModel = viewModel()
    val shown = androidx.compose.runtime.mutableStateOf(true)
    rule.setContent { MyApplicationTheme { if (shown.value) StudyTimerScreen(viewModel) {} else AcademicCalendarScreen(viewModel) {} } }
    rule.onNodeWithTag("timer_clock").assertTextEquals("25:00")
    rule.onNodeWithTag("tab_tasks").performClick()
    rule.onNodeWithTag("empty_action").performClick()
    rule.onNodeWithTag("task_title").performTextInput("Read unit 2")
    rule.onNodeWithTag("dialog_save").performClick()
    waitFor("page data") { viewModel.studyTasks.value.isNotEmpty() }
    assertEquals(LocalDate.now().toEpochDay() + 1, viewModel.studyTasks.value.single().dueDateEpochDay)

    shown.value = false
    rule.waitForIdle()
    rule.onNodeWithTag("event_add").performScrollTo().performClick()
    rule.onNodeWithTag("event_title").performTextInput("Mock exam")
    rule.onNodeWithTag("dialog_save").performClick()
    waitFor("page data") { viewModel.calendarEvents.value.isNotEmpty() }
    assertEquals(LocalDate.now().toEpochDay(), viewModel.calendarEvents.value.single().dateEpochDay)
    rule.onNodeWithText("Abebe, next exam: Mock exam, today").assertExists()

    rule.onNodeWithTag("plan_week").performScrollTo().performClick()
    waitFor("page data") { viewModel.subjects.value.isNotEmpty() }
    rule.waitForIdle()
    rule.onNodeWithTag("week_plan").performScrollToNode(hasTestTag("plan_save"))
    rule.onNodeWithTag("plan_save").performClick()
    waitFor("page data") { viewModel.calendarEvents.value.size > 7 }
    val plan = viewModel.calendarEvents.value.filter { it.id.startsWith("plan_") }
    assertEquals((0L..6L).map { LocalDate.now().toEpochDay() + it }.toSet(), plan.map { it.dateEpochDay }.toSet())
  }

  @Test
  fun somethingDeletedComesBackWithUndo() = runBlocking {
    val viewModel = viewModel()
    val task = StudyTask(id = "one", title = "Read", subject = "", dueDateEpochDay = 1)
    dao.insertTask(task)
    viewModel.deleteTask(task)
    waitFor("task deleted") { runBlocking { dao.getAllTasks().first() }.isEmpty() }
    viewModel.undo()
    waitFor("task restored") { runBlocking { dao.getAllTasks().first() } == listOf(task) }

    viewModel.deleteTask(task)
    viewModel.endUndo(viewModel.undoOffer.value!!)
    assertNull(viewModel.undoOffer.value)
  }
}
