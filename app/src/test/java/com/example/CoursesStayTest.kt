package com.example

import android.app.Application
import android.graphics.Bitmap
import android.graphics.Canvas
import android.view.View
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.StudyRepository
import com.example.data.UserProgress
import com.example.ui.StudyViewModel
import kotlin.math.abs
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** The whole app: while the popup of a course goes away, the list of courses stands still behind it. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class CoursesStayTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()
  @get:Rule val rule = createEmptyComposeRule()

  @Test
  fun theCoursesNeverLeaveWhenAPopupCloses() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    app.getSharedPreferences("offline_study_local_cache", 0).edit().putBoolean("tour_seen", true).commit()
    runBlocking {
      val repo = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
      repo.seedDatabaseIfEmpty(); repo.updateProgress(UserProgress(username = "Abebe", activePackageId = "euee_natural")); repo.approvePayment("euee_natural"); repo.enrollPackage("euee_natural")
    }
    ActivityScenario.launch(MainActivity::class.java).use { scenario ->
      lateinit var model: StudyViewModel
      lateinit var page: View
      scenario.onActivity { model = ViewModelProvider(it)[StudyViewModel::class.java]; closeLater(model); model.isOnboardingCompleted.value = true; page = it.window.decorView }
      fun isThere(tag: String) = rule.onAllNodesWithTag(tag, useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty()
      rule.waitFor(30_000) { model.subjects.value.isNotEmpty() && isThere("subject_card_english") }
      model.endPageTour("subject")
      rule.waitForIdle()
      fun picture(): IntArray {
        val bitmap = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
        rule.runOnUiThread { page.draw(Canvas(bitmap)) }
        return IntArray(page.width * page.height).also { bitmap.getPixels(it, 0, page.width, 0, 0, page.width, page.height) }
      }
      fun changed(a: IntArray, b: IntArray) = a.indices.count { i -> (0..16 step 8).any { abs((a[i] shr it and 255) - (b[i] shr it and 255)) > 24 } } / a.size.toFloat()
      val before = picture()
      rule.onNodeWithTag("subject_card_english").performClick()
      rule.waitForIdle()
      assertTrue(model.showStudyOptionsModal.value)
      rule.mainClock.autoAdvance = false
      rule.runOnUiThread { model.showStudyOptionsModal.value = false }
      val seen = (1..40).map { rule.mainClock.advanceTimeByFrame(); changed(before, picture()) }
      rule.mainClock.autoAdvance = true
      assertTrue("$seen", seen.max() < 0.1f)
    }
  }
}
