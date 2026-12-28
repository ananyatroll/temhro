package com.example

import android.app.Application
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.data.Flashcard
import com.example.ui.screens.StudentOnboardingScreen
import com.example.ui.screens.recommendedPackageFor
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class WelcomeTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()

  @get:Rule val rule = createComposeRule()

  private fun tap(tag: String) {
    rule.onNodeWithTag(tag).performClick()
    rule.waitForIdle()
  }

  private fun next() = tap("onboarding_continue")

  @Test
  fun oneQuestionAtATimeAndEveryAnswerIsSaved() {
    val viewModel = studyViewModel(ApplicationProvider.getApplicationContext<Application>())
    rule.setContent { MyApplicationTheme { StudentOnboardingScreen(viewModel) } }
    val next = rule.onNodeWithTag("onboarding_continue")

    rule.onNodeWithTag("onboarding_name_field").assertDoesNotExist()
    next()
    next.assertIsNotEnabled()
    rule.onNodeWithTag("onboarding_name_field").performTextInput("Abebe")
    next()
    next.assertIsNotEnabled()
    tap("onboarding_class_3")
    next()

    // Going back keeps the answers
    tap("onboarding_back")
    tap("onboarding_back")
    rule.onNodeWithText("Abebe").assertExists()
    next(); next()

    next.assertIsNotEnabled()
    tap("onboarding_goal_0")
    next()
    tap("onboarding_theme_dark")
    next()
    next.assertIsNotEnabled()
    tap("onboarding_telegram")
    next()
    next.assertIsNotEnabled()
    rule.onNodeWithTag("onboarding_agree").performScrollTo()
    tap("onboarding_agree")
    next.assertIsEnabled()
    assertFalse(viewModel.isOnboardingCompleted.value)
    next()

    assertTrue(viewModel.isOnboardingCompleted.value)
    assertEquals("Abebe", viewModel.studentName.value)
    assertEquals("University Freshman", viewModel.studentClassLevel.value)
    assertTrue(viewModel.studentGoal.value.isNotBlank())
    assertTrue(viewModel.isDarkTheme.value)
    assertEquals("freshman", recommendedPackageFor(viewModel.studentClassLevel.value))
  }

  @Test
  fun everyClassHasItsOwnGoals() {
    val viewModel = studyViewModel(ApplicationProvider.getApplicationContext<Application>())
    rule.setContent { MyApplicationTheme { StudentOnboardingScreen(viewModel) } }
    next()
    rule.onNodeWithTag("onboarding_name_field").performTextInput("Abebe")
    next()
    val all = mutableListOf<String>()
    for (n in 0..6) {
      tap("onboarding_class_$n")
      next()
      for (g in 0..3) all += rule.onNodeWithTag("onboarding_goal_$g").fetchSemanticsNode().config[androidx.compose.ui.semantics.SemanticsProperties.Text].joinToString { it.text }
      tap("onboarding_back")
    }
    assertEquals("A goal is offered to two classes", 28, all.toSet().size)
    assertTrue(all.take(4).all { "ESSLCE" in it })
  }

  @Test
  fun flashcardsShowTheQuestionWithoutItsLabel() {
    fun question(front: String) = Flashcard(id = "1", subjectId = "biology", front = front, back = "").questionText
    assertEquals("What is a cell?", question("(Grade 9 Biology, Unit 1: Intro (basics) - Card 50) What is a cell?"))
    assertEquals("What is a cell?", question("[Grade 12 Biology - Unit 2, Card 7] What is a cell?"))
    assertEquals("(a + b)² = ?", question("(a + b)² = ?"))
  }
}
