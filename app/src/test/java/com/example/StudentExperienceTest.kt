package com.example

import android.app.Application
import android.content.Context
import android.os.Looper
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.StudyRepository
import com.example.data.StudySubject
import com.example.data.UserProgress
import com.example.ui.SubjectContent
import com.example.ui.screens.FlashcardScreen
import com.example.ui.screens.SubjectDetailModal
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class StudentExperienceTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()

  @get:Rule val rule = createComposeRule()

  private val app get() = ApplicationProvider.getApplicationContext<Application>()

  private fun waitFor(condition: () -> Boolean) {
    repeat(100) {
      shadowOf(Looper.getMainLooper()).idle()
      if (condition()) return
      Thread.sleep(50)
    }
    assertTrue(condition())
  }

  @Test
  fun dailyBonusIsReallyAddedAndNotCelebratedOnTheFirstDay() {
    val viewModel = studyViewModel(app)
    val scope = CoroutineScope(Dispatchers.Main)
    scope.launch { viewModel.totalXp.collect {} }

    assertFalse(viewModel.checkAndClaimDailyLoginBonus())
    waitFor { viewModel.totalXp.value == 50 }

    app.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
      .edit().putLong("last_daily_bonus_epoch_day", 1L).commit()
    assertTrue(viewModel.checkAndClaimDailyLoginBonus())
    waitFor { viewModel.totalXp.value == 100 }
    assertFalse(viewModel.checkAndClaimDailyLoginBonus())
    scope.cancel()
  }

  @Test
  fun emptyStudyOptionsCannotBeOpened() {
    rule.setContent {
      MyApplicationTheme {
        SubjectDetailModal(
          subject = StudySubject("biology", "Biology", "biology", "euee_natural"),
          mode = "euee_natural",
          content = SubjectContent(notes = 3, questions = 0, flashcards = 0),
          onDismiss = {}, onNotesClick = {}, onExamsClick = {}, onFlashcardsClick = {}, onTextbookClick = {}
        )
      }
    }
    rule.onNodeWithTag("study_option_notes").assertIsEnabled()
    rule.onNodeWithTag("study_option_exams").assertIsNotEnabled()
    rule.onNodeWithTag("study_option_flashcards").assertIsNotEnabled()
  }

  @Test
  fun flashcardsOpenOneSubjectAndLockedOnesAskToUpgrade() {
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.seedDatabaseIfEmpty()
      repository.updateProgress(UserProgress(username = "Student", activePackageId = "euee_natural"))
    }
    val viewModel = studyViewModel(app)
    rule.setContent { MyApplicationTheme { FlashcardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.subjects.value.isNotEmpty() }
    rule.waitForIdle()
    assertNull(viewModel.activeSubject.value)

    rule.onNodeWithText("Physics").performClick()
    rule.waitForIdle()
    assertTrue(viewModel.showFreeTrialPaywall.value)
    assertNull(viewModel.activeSubject.value)

    rule.onNodeWithText("Biology").performClick()
    rule.waitForIdle()
    assertEquals("Biology", viewModel.activeSubject.value?.name)

    rule.onNodeWithTag("flashcards_all_subjects").performClick()
    rule.waitForIdle()
    assertNull(viewModel.activeSubject.value)
    rule.onNodeWithText("Physics").assertExists()
  }
}
