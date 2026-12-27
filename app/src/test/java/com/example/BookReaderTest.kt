package com.example

import android.app.Application
import android.graphics.Bitmap
import android.graphics.Matrix
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performSemanticsAction
import androidx.test.core.app.ApplicationProvider
import com.example.ui.screens.InAppPdfTextbookReader
import com.example.ui.screens.PageSource
import com.example.ui.screens.TextbookEdition
import com.example.ui.theme.MyApplicationTheme
import java.io.File
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class BookReaderTest {
  @get:Rule(order = 0) val closing = CloseViewModels()
  @get:Rule(order = 1) val rule = createComposeRule()

  private class Pages(override val pageCount: Int) : PageSource {
    override fun widthOf(page: Int) = 100
    override fun heightOf(page: Int) = 140
    override fun draw(page: Int, onto: Bitmap, matrix: Matrix) = onto.eraseColor(android.graphics.Color.WHITE)
    override fun close() {}
  }

  @Test
  fun theGlassButtonsTurnThePagesOfABook() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val edition = TextbookEdition("Grade 9", "Biology", "Grade_9_Biology.pdf", 200, units = emptyList())
    File(app.filesDir, "official_textbooks").apply { mkdirs() }.resolve(edition.fileName).writeText("%PDF-1.4")
    val viewModel = studyViewModel(app)
    rule.setContent { MyApplicationTheme { InAppPdfTextbookReader(edition, 1, {}, viewModel) { Pages(240) } } }
    rule.waitFor(20_000) { runCatching { rule.onNodeWithTag("book_jump").assertTextContains("1 / 240") }.isSuccess }
    rule.onNodeWithTag("book_previous").assertIsNotEnabled()
    rule.onNodeWithTag("book_next").performClick()
    rule.onNodeWithTag("book_jump").assertTextContains("2 / 240")
    rule.onNode(SemanticsMatcher.keyIsDefined(SemanticsActions.SetProgress)).performSemanticsAction(SemanticsActions.SetProgress) { it(120f) }
    rule.onNodeWithTag("book_jump").assertTextContains("120 / 240")
    rule.onNodeWithTag("book_previous").assertIsEnabled().performClick()
    rule.onNodeWithTag("book_jump").assertTextContains("119 / 240")
  }
}
