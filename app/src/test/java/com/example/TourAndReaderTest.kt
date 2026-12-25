package com.example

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

  @get:Rule val rule = createComposeRule()

  private val app: Application get() = ApplicationProvider.getApplicationContext()
  private val biology = StudySubject("biology", "Biology", "biology", "euee_natural")

  private fun viewModel(packageId: String? = "euee_natural", bought: String = ""): StudyViewModel {
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.seedDatabaseIfEmpty()
      repository.updateProgress(UserProgress(username = "Abebe", activePackageId = packageId, purchasedPackageId = bought))
    }
    return StudyViewModel(app).apply { studentName.value = "Abebe" }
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
      if (step in setOf("timer", "calendar", "grades", "pdf", "text", "saved", "profile")) assertTrue(step, viewModel.isToolsSidebarOpen.value)
      rule.onNodeWithTag("tour_next").performClick()
    }
    assertEquals(listOf("welcome", "next", "subject", "notes", "exams", "cards", "book", "timer", "calendar", "grades", "pdf", "text", "saved", "profile", "theme", "menu"), visited)
    assertFalse(viewModel.showStudyOptionsModal.value || viewModel.isToolsSidebarOpen.value || viewModel.wantsTour.value)
    assertFalse("The tour comes back after a restart", StudyViewModel(app).wantsTour.value)

    rule.waitForIdle()
    viewModel.showTourAgain()
    waitFor { viewModel.tour.value != null }
    rule.onNodeWithTag("tour_skip").performClick()
    assertNull(viewModel.tour.value)
    for (lang in listOf("en", "am", "om", "ti", "so")) for (step in visited) for (key in listOf("tour_$step", "tour_${step}_text"))
      assertFalse("$key $lang", TranslationManager.get(key, lang) == key)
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
    for (lang in listOf("en", "am", "om", "ti", "so")) {
      val t = { key: String -> TranslationManager.get(key, lang) }
      for (name in listOf("Abebe", "")) for (goal in listOf("My goal", "")) for (streak in listOf(0, 1, 5)) for (opened in listOf(true, false))
        for (left in listOf(null, 0, 1, 4)) for (time in NoticeTime.entries) for (day in 0L..7L) {
          val (title, text) = dailyNotice(time, day, NoticeFacts(name, goal, streak, opened, left?.let { "Physics final" to it }), t)
          assertFalse("$lang $title / $text", (title + text).contains(Regex("[{}]|notice_")) || title.isBlank() || text.isBlank())
        }
    }
    val en = { key: String -> TranslationManager.get(key, "en") }
    assertEquals("Abebe, your 5-day streak ends tonight", dailyNotice(NoticeTime.Evening, 0, NoticeFacts("Abebe", "", 5, false), en).first)
    val week = (0L..3L).map { dailyNotice(NoticeTime.Morning, it, NoticeFacts("Abebe", "Pass", 1, true), en) }
    assertEquals("The same words every day", 4, week.toSet().size)

    app.getSharedPreferences("offline_study_local_cache", 0).edit().putLong("user_last_active_epoch_day", 90).putInt("user_daily_streak_count", 9).commit()
    val facts = noticeFacts(app, 100, listOf(exam, exam.copy(id = "past", dateEpochDay = 99), exam.copy(id = "far", dateEpochDay = 200)))
    assertEquals("Physics final" to 3, facts.exam)
    assertEquals("A broken streak is not praised", 0, facts.streak)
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
    rule.waitUntil(10_000) { changes == 1 }
    rule.waitForIdle()
    rule.runOnIdle { wave { changes++ } }
    rule.waitUntil(10_000) { changes == 2 }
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
