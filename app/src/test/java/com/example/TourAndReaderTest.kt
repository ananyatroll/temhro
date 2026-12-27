package com.example

import androidx.compose.ui.test.performScrollTo
import com.example.ui.screens.StreakScreen
import com.example.ui.StreakPage
import com.example.ui.StudyDays
import com.example.ui.Notice
import com.example.ui.LastLesson
import android.app.Application
import android.app.NotificationManager
import android.content.Intent
import android.os.Looper
import androidx.compose.ui.test.assertHasNoClickAction
import com.example.data.StudentCalendarEvent
import com.example.ui.FreeTrialReceiver
import com.example.ui.NoticeFacts
import com.example.ui.NoticeTime
import com.example.ui.dailyNotice
import com.example.ui.noticeFacts
import com.example.ui.screens.recommendedPackageFor
import org.robolectric.Shadows.shadowOf
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.IntSize
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.StudyRepository
import com.example.data.StudySubject
import com.example.ui.SubjectContent
import com.example.data.UserProgress
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.LocalThemeWave
import com.example.ui.components.ThemeWave
import com.example.ui.components.TourGuide
import com.example.ui.screens.ChooseToolScreen
import com.example.ui.screens.ContentPlayView
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.PageZoom
import com.example.ui.screens.SubjectDetailModal
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.tools.ui.StudentToolsSidebar
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class TourAndReaderTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()

  @get:Rule val rule = createComposeRule()

  private val app: Application get() = ApplicationProvider.getApplicationContext()
  private val biology = StudySubject("biology", "Biology", "biology", "euee_natural")

  private fun viewModel(packageId: String? = "euee_natural", bought: String = ""): StudyViewModel {
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.seedDatabaseIfEmpty()
      repository.updateProgress(UserProgress(username = "Abebe", activePackageId = packageId, purchasedPackageId = bought))
    }
    return studyViewModel(app).apply { studentName.value = "Abebe" }
  }

  /** The lessons come from the database on another thread, while the pages wait on the clock of the test. */
  private fun waitFor(done: () -> Boolean) {
    repeat(400) {
      if (done()) return rule.waitForIdle()
      Thread.sleep(10)
      shadowOf(Looper.getMainLooper()).idle()
      rule.mainClock.advanceTimeBy(50)
    }
    throw AssertionError("Still waiting")
  }

  private fun top(tag: String) = rule.onNodeWithTag(tag, useUnmergedTree = true).fetchSemanticsNode().boundsInRoot.top

  @Test
  fun theTourVisitsEveryToolOnceAndCanBeWatchedAgain() {
    val viewModel = viewModel()
    rule.setContent {
      MyApplicationTheme {
        Box {
          DashboardScreen(viewModel)
          ContentPlayView(viewModel)
          StudentToolsSidebar(viewModel, viewModel.isToolsSidebarOpen.collectAsState().value, viewModel::closeToolsSidebar)
          TourGuide(viewModel)
        }
      }
    }
    waitFor { viewModel.successMessage.value = null; viewModel.tour.value != null } // the daily points come first
    waitFor { viewModel.subjectContent.value != null }

    val visited = mutableListOf<String>()
    while (viewModel.tour.value != null && visited.size < 30) {
      rule.waitForIdle()
      val step = viewModel.tour.value!!.step
      visited += step
      if (step in setOf("notes", "exams", "cards", "book")) assertTrue(step, viewModel.showStudyOptionsModal.value)
      if (step in setOf("timer", "calendar", "grades", "calculator", "graph", "documents", "scanner", "saved", "profile")) assertTrue(step, viewModel.isToolsSidebarOpen.value)
      if (step == "theme") { waitFor { viewModel.isDarkTheme.value }; waitFor { !viewModel.isDarkTheme.value } }
      if (step == "language") waitFor { viewModel.currentLanguage.value == "am" } // and on to the next stop before it is back
      rule.onNodeWithTag("tour_next").performClick()
    }
    rule.waitForIdle()
    assertEquals("en", viewModel.currentLanguage.value)
    assertFalse(app.getSharedPreferences("offline_study_local_cache", 0).run { contains("user_selected_lang") || contains("user_is_dark_theme") })
    assertEquals(listOf("welcome", "next", "subject", "notes", "exams", "cards", "book", "timer", "calendar", "grades", "calculator", "graph", "documents", "scanner", "saved", "profile", "streak", "theme", "language", "menu"), visited)
    assertFalse(viewModel.showStudyOptionsModal.value || viewModel.isToolsSidebarOpen.value || viewModel.wantsTour.value)
    assertFalse("The tour comes back after a restart", studyViewModel(app).wantsTour.value)

    rule.waitForIdle()
    viewModel.showTourAgain()
    waitFor { viewModel.tour.value != null }
    rule.onNodeWithTag("tour_skip").performClick()
    assertNull(viewModel.tour.value)
    for (lang in listOf("en", "am", "om", "ti", "so")) for (step in visited) for (key in listOf("tour_$step", "tour_${step}_text"))
      assertFalse("$key $lang", TranslationManager.get(key, lang) == key)
  }

  @Test
  fun theSidebarOpensEveryTool() {
    val viewModel = viewModel()
    rule.setContent { MyApplicationTheme { StudentToolsSidebar(viewModel, viewModel.isToolsSidebarOpen.collectAsState().value, viewModel::closeToolsSidebar) } }
    fun tap(id: String) {
      viewModel.openToolsSidebar()
      rule.waitForIdle()
      rule.onNodeWithTag("tool_$id").performScrollTo().performClick()
      rule.waitForIdle()
      assertFalse(viewModel.isToolsSidebarOpen.value)
    }
    for ((id, screen) in listOf("timer" to "timer_tasks", "calendar" to "calendar", "grades" to "grades", "calculator" to "calculator", "graph" to "graph", "units" to "units")) {
      tap(id)
      assertEquals(screen, viewModel.activeToolScreen.value)
    }
    tap("saved")
    assertTrue(viewModel.showSavedMaterialPickerModal.value)
    tap("profile")
    assertEquals("profile", viewModel.currentTab.value)
    tap("package")
    waitFor { viewModel.userProgress.value?.activePackageId == null }
  }

  @Test
  fun whereTheStudentIsNowComesBeforeWhatTheyBought() {
    val viewModel = viewModel(packageId = null, bought = "euee_natural").apply { studentClassLevel.value = "University Freshman" }
    rule.setContent { MyApplicationTheme { ChooseToolScreen(viewModel) } }
    rule.waitForIdle()
    assertTrue(top("enroll_button_freshman") < top("enroll_button_euee"))
    assertTrue(top("enroll_button_euee") < top("enroll_button_aau_uat"))
  }

  @Test
  fun aCocStudentIsToldThereAreNoLessonsYet() {
    val viewModel = viewModel(packageId = null).apply { studentClassLevel.value = "COC Exam Prep" }
    rule.setContent { MyApplicationTheme { ChooseToolScreen(viewModel) } }
    rule.waitForIdle()
    assertTrue(top("package_coc") < top("enroll_button_freshman"))
    rule.onNodeWithTag("package_coc").assertHasNoClickAction()
    assertEquals("aau_uat", recommendedPackageFor("UAT Exam Prep"))
    assertEquals("exit_exam", recommendedPackageFor("National Exit Exam Prep"))
  }

  @Test
  fun remindersFitTheStudentInEveryLanguage() {
    val exam = StudentCalendarEvent(title = "Physics final", subject = "Physics", eventType = "Exam", dateEpochDay = 103)
    fun days(streak: Int, notes: Int = 0, questions: Int = 0) = StudyDays(0, streak, streak, emptySet(), notes, questions)
    val lesson = LastLesson("biology", "Biology", "The cell", "Tissues")
    for (lang in listOf("en", "am", "om", "ti", "so")) {
      val t = { key: String -> TranslationManager.get(key, lang) }
      for (name in listOf("Abebe", "")) for (goal in listOf("My goal", "")) for (streak in listOf(0, 1, 5)) for (away in listOf(0, 1, 3, 12)) for (notes in 0..1)
        for (last in listOf(null, lesson, LastLesson("biology", "Biology", "The cell", null))) for (score in listOf(null, Triple("biology", "Biology", 40)))
          for (left in listOf(null, 0, 1, 4)) for (time in NoticeTime.entries) for (day in 0L..3L) {
            val notice = dailyNotice(time, day, NoticeFacts(name, goal, days(streak, notes), away, last, score, left?.let { "Physics final" to it }), t) ?: continue
            assertFalse("$lang $notice", (notice.title + notice.text).contains(Regex("[{}]|notice_")) || notice.title.isBlank() || notice.text.isBlank())
          }
    }
    val en = { key: String -> TranslationManager.get(key, "en") }
    fun words(time: NoticeTime, facts: NoticeFacts, day: Long = 0) = dailyNotice(time, day, facts, en)
    assertEquals(Notice("Abebe, next in Biology", "Tissues. A few minutes are enough for it.", "biology"), words(NoticeTime.Morning, NoticeFacts("Abebe", "", days(1), 1, lesson)))
    assertEquals("Abebe, your 5-day streak ends tonight", words(NoticeTime.Evening, NoticeFacts("Abebe", "", days(5), 1, lesson))?.title)
    assertEquals("Abebe, Biology is waiting for you", words(NoticeTime.Evening, NoticeFacts("Abebe", "", days(0), 4, lesson))?.title)
    assertEquals("Biology: 40% last time", words(NoticeTime.Afternoon, NoticeFacts("Abebe", "", days(1), 0, lesson, Triple("biology", "Biology", 40)))?.title)
    assertEquals("Notes read: 1. Questions answered: 7. Rest well and go on tomorrow.", words(NoticeTime.Evening, NoticeFacts("Abebe", "", days(1, 1, 7)))?.text)
    assertNull("Who studied today is left alone in the afternoon", words(NoticeTime.Afternoon, NoticeFacts("Abebe", "", days(1, 1))))
    assertNull("Who is away gets one reminder a day", words(NoticeTime.Morning, NoticeFacts("Abebe", "", days(0), 4, lesson)))
    val week = (0L..3L).map { words(NoticeTime.Morning, NoticeFacts("Abebe", "Pass", days(1)), it) }
    assertEquals("The same words every day", 4, week.toSet().size)

    val saved = app.getSharedPreferences("offline_study_local_cache", 0)
    val dao = AppDatabase.getDatabase(app).educationDao()
    val facts = runBlocking {
      StudyRepository(dao, app).run { seedDatabaseIfEmpty(); getNotesBySubject("biology").first() }
      val notes = com.example.data.sortNotesByUnit(dao.getNotesBySubjectDirect("biology"))
      saved.edit().putLong("user_last_active_epoch_day", 90).putInt("user_daily_streak_count", 9).putString("user_selected_lang", "am").putString("student_goal", "Pass the COC for medicine")
        .putString("last_studied_subject_id", "biology").putString("last_studied_note_id", notes[2].id).putStringSet("read_notes_ids", setOf(notes[2].id, notes[3].id))
        .putInt("last_score_percent", 30).putLong("last_score_day", 98).putString("last_score_subject", "Biology").commit()
      noticeFacts(app, 100, listOf(exam, exam.copy(id = "past", dateEpochDay = 99), exam.copy(id = "far", dateEpochDay = 200)), dao).also {
        assertEquals("The first unread note after the last one", notes[4].title.take(59), it.lesson?.next?.removeSuffix("…")?.take(59))
      }
    }
    assertEquals("Physics final" to 3, facts.exam)
    assertEquals("A broken streak is not praised", 0, facts.days.streak)
    assertEquals(10, facts.daysAway)
    assertEquals(30, facts.weakScore?.third)
    assertEquals("The goal follows the language", TranslationManager.get("goal_coc_medicine", "am"), facts.goal)
  }

  @Test
  fun theStreakCountsDaysAndStartsAgainAfterAMissedOne() {
    val prefs = app.getSharedPreferences("streak_test", 0)
    StudyDays.open(prefs, 100); StudyDays.open(prefs, 100); StudyDays.open(prefs, 101); StudyDays.open(prefs, 102)
    StudyDays.read(prefs, 102).let {
      assertEquals(3, it.streak)
      assertEquals(setOf(100L, 101L, 102L), it.opened)
      assertTrue(it.isStep)
      assertEquals(7, it.nextStep)
    }
    assertEquals("Not lost before the day is over", 3, StudyDays.read(prefs, 103).streak)
    assertEquals(0, StudyDays.read(prefs, 104).streak)
    StudyDays.open(prefs, 104)
    StudyDays.read(prefs, 104).let { assertEquals(1, it.streak); assertEquals(3, it.longest) }
  }

  @Test
  fun aPhoneThatWasAsleepOverMidnightStillCountsTheNewDay() {
    val viewModel = viewModel("euee_natural")
    val prefs = app.getSharedPreferences("offline_study_local_cache", 0)
    prefs.edit().putLong("user_last_active_epoch_day", StudyDays.today() - 1).putInt("user_daily_streak_count", 6).putLong("last_daily_bonus_epoch_day", StudyDays.today() - 1).commit()
    viewModel.countToday()
    assertEquals(7, viewModel.studyDays.value.streak)
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel); StreakScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.streakPage.value == StreakPage.NewDay }
    rule.waitFor(10_000) { rule.onAllNodesWithText("7").fetchSemanticsNodes().isNotEmpty() }
    rule.onNodeWithTag("streak_page").assertExists()
    rule.onNodeWithTag("streak_study").performScrollTo().performClick()
    rule.waitForIdle()
    assertNull(viewModel.streakPage.value)
  }

  @Test
  fun aDailyReminderIsShownWithItsWords() {
    FreeTrialReceiver().onReceive(app, Intent().putExtra("id", 8000).putExtra("time", "Morning"))
    val manager = shadowOf(app.getSystemService(NotificationManager::class.java))
    repeat(100) { if (manager.size() == 0) { shadowOf(Looper.getMainLooper()).idle(); Thread.sleep(50) } }
    val notice = manager.getNotification(8000)
    assertTrue(notice.extras.getString("android.title").orEmpty().isNotBlank())
    assertTrue(notice.extras.getString("android.text").orEmpty().isNotBlank())
  }

  @Test
  fun noteSettingsFoldAwayByThemselves() {
    val viewModel = viewModel().apply { activeSubject.value = biology; activeNoteIndex.value = 0; showNotesView.value = true }
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    rule.waitFor(20_000) { viewModel.activeNotes.value.isNotEmpty() }
    rule.waitForIdle()
    rule.mainClock.autoAdvance = false
    rule.onNodeWithTag("reader_settings").performClick()
    rule.mainClock.advanceTimeBy(3_000)
    rule.onNodeWithTag("paper_sepia").performClick() // still in use, so the wait starts again
    rule.mainClock.advanceTimeBy(3_000)
    rule.onNodeWithTag("paper_sepia").assertExists()
    rule.mainClock.advanceTimeBy(2_000)
    rule.onNodeWithTag("paper_sepia").assertDoesNotExist()
    assertEquals("sepia", viewModel.readerPaper.value)
  }

  @Test
  fun aTouchOnTheNoteFoldsTheSettingsAway() {
    val viewModel = viewModel().apply { activeSubject.value = biology; activeNoteIndex.value = 0; showNotesView.value = true }
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    rule.waitFor(20_000) { viewModel.activeNotes.value.isNotEmpty() }
    rule.waitForIdle()
    rule.mainClock.autoAdvance = false
    rule.onNodeWithTag("reader_settings").performClick()
    rule.mainClock.advanceTimeBy(1_000)
    rule.onNodeWithTag("paper_sepia").assertExists()
    rule.onNodeWithTag("note_page").performClick()
    rule.mainClock.advanceTimeBy(1_000)
    rule.onNodeWithTag("paper_sepia").assertDoesNotExist()
  }

  @Test
  fun theCoursePopupShowsNoNumbers() {
    rule.setContent {
      MyApplicationTheme {
        SubjectDetailModal(biology, "euee_natural", SubjectContent(92, 60, 1200), onDismiss = {}, onNotesClick = {}, onExamsClick = {}, onFlashcardsClick = {}, onTextbookClick = {})
      }
    }
    for (number in listOf("92", "60", "1200")) rule.onAllNodesWithText(number, substring = true).assertCountEquals(0)
  }

  @Test
  fun theWaveAlwaysEndsWithTheNewColours() {
    var changes = 0
    lateinit var wave: (() -> Unit) -> Unit
    rule.setContent { MyApplicationTheme { ThemeWave { wave = LocalThemeWave.current; ChooseToolScreen(viewModel(packageId = null)) } } }
    rule.runOnIdle { wave { changes++ } }
    rule.waitFor(10_000) { changes == 1 }
    rule.waitForIdle()
    rule.runOnIdle { wave { changes++ } }
    rule.waitFor(10_000) { changes == 2 }
  }

  @Test
  fun aBookPageZoomsIntoTheTouchedSpotAndStaysOnTheScreen() {
    val zoom = PageZoom().apply { view = IntSize(1000, 1600); shape = 1.4f; reset() }
    assertEquals(Offset(0f, 100f), zoom.offset) // in the middle of the free space

    val finger = Offset(700f, 900f)
    val spot = (finger - zoom.offset) / zoom.scale
    zoom.zoomAt(finger, 3f)
    assertEquals(spot.x, ((finger - zoom.offset) / zoom.scale).x, 0.5f)
    assertEquals(spot.y, ((finger - zoom.offset) / zoom.scale).y, 0.5f)

    zoom.moveTo(3f, Offset(5_000f, 5_000f))
    assertEquals(Offset.Zero, zoom.offset)
    zoom.moveTo(3f, Offset(-90_000f, -90_000f))
    assertEquals(Offset(-2_000f, -2_600f), zoom.offset)
    zoom.moveTo(50f, Offset.Zero)
    assertEquals(PageZoom.MAX_ZOOM, zoom.scale)
    zoom.moveTo(0.2f, Offset.Zero)
    assertEquals(1f, zoom.scale)
  }
}
