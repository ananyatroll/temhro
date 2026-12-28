package com.example

import android.app.Application
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.StudyRepository
import com.example.data.UserProgress
import com.example.ui.StudyViewModel
import kotlinx.coroutines.runBlocking
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** The whole app: the calculator floats where there is something to work out, and nowhere else. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class MathBubblePagesTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()
  @get:Rule val rule = createEmptyComposeRule()

  @Test
  fun theCalculatorFloatsOverMathsAndNotOverEnglish() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    app.getSharedPreferences("offline_study_local_cache", 0).edit().putBoolean("tour_seen", true).commit()
    runBlocking {
      val repo = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
      repo.seedDatabaseIfEmpty(); repo.updateProgress(UserProgress(username = "Abebe", activePackageId = "euee_natural")); repo.approvePayment("euee_natural"); repo.enrollPackage("euee_natural")
    }
    ActivityScenario.launch(MainActivity::class.java).use { scenario ->
      lateinit var model: StudyViewModel
      scenario.onActivity { model = ViewModelProvider(it)[StudyViewModel::class.java]; closeLater(model); model.isOnboardingCompleted.value = true }
      fun isThere(tag: String) = runCatching { rule.onNodeWithTag(tag, useUnmergedTree = true).assertExists() }.isSuccess
      runCatching { rule.waitFor(30_000) { model.subjects.value.isNotEmpty() && isThere("tools_sidebar_toggle") } }
        .onFailure { throw AssertionError("No home page: ${model.subjects.value.size} subjects, splash ${model.isSplashChecking.value}, ${model.userProgress.value}", it) }
      for (page in listOf("notes", "practice", "cards", "bubble")) model.endPageTour(page)
      fun open(course: String) {
        model.activeSubject.value = model.subjects.value.first { it.name.startsWith(course) }
        rule.waitFor(20_000) { model.activeNotes.value.isNotEmpty() }
        model.showNotesView.value = true
        rule.waitFor(20_000) { isThere("note_page") }
      }
      open("English")
      rule.onNodeWithTag("math_bubble").assertDoesNotExist()
      model.resetPlayState()
      rule.waitForIdle()
      open("Math")
      rule.waitFor(10_000) { isThere("math_bubble") }
      rule.onNodeWithTag("math_bubble").performClick()
      rule.onNodeWithTag("key_7").performClick()
      rule.onNodeWithTag("math_close").performClick()
      rule.waitForIdle()
      rule.onNodeWithTag("key_7").assertDoesNotExist()
      rule.onNodeWithTag("note_page").assertExists()
      model.resetPlayState()
      rule.waitForIdle()
      rule.onNodeWithTag("math_bubble").assertDoesNotExist()
    }
  }
}
