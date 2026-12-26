package com.example

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import com.example.ui.screens.AnswerVerdict
import com.example.ui.theme.MyApplicationTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class AnswerVerdictTest {
    @get:Rule val rule = createComposeRule()

    @Test
    fun `the closing message never tells the answer of the next question`() {
        var isNext by mutableStateOf(false)
        rule.setContent { MyApplicationTheme { AnswerVerdict(!isNext, !isNext, if (isNext) "The answer is C" else "You are correct") } }
        rule.onNodeWithText("You are correct").assertIsDisplayed()
        rule.mainClock.autoAdvance = false
        isNext = true
        var frames = 0
        while (frames < 60) {
            rule.mainClock.advanceTimeByFrame()
            rule.onNodeWithText("The answer is C").assertDoesNotExist()
            frames++
        }
        rule.onNodeWithTag("answer_verdict").assertDoesNotExist()
        // The next answer shows its own words
        isNext = false
        rule.mainClock.autoAdvance = true
        rule.onNodeWithText("You are correct").assertIsDisplayed()
    }
}
