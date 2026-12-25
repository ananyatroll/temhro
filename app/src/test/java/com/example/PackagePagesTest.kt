package com.example

import android.app.Application
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import androidx.compose.runtime.collectAsState
import com.example.data.AppDatabase
import com.example.data.ProductCatalog
import com.example.data.StudyRepository
import com.example.data.StudySubject
import com.example.data.SubjectNote
import com.example.data.UserProgress
import com.example.data.sortNotesByUnitAndSection
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.personal
import com.example.ui.screens.ContentPlayView
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.FreeTrialPaywallDialog
import com.example.ui.screens.SleekPaymentVerificationScreen
import com.example.ui.screens.chaptersOf
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class PackagePagesTest {

  @get:Rule val rule = createComposeRule()

  private val app: Application get() = ApplicationProvider.getApplicationContext()

  private fun viewModel(packageId: String): StudyViewModel {
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.seedDatabaseIfEmpty()
      repository.updateProgress(UserProgress(username = "Abebe", activePackageId = packageId))
    }
    return StudyViewModel(app).apply { studentName.value = "Abebe" }
  }

  private fun tap(tag: String) {
    rule.onNodeWithTag(tag).performScrollTo().performClick()
    rule.waitForIdle()
  }

  private val families = listOf("euee", "freshman", "uat", "university", "exit_exam", "coc")

  @Test
  fun everyPackageHasItsOwnWordsInEveryLanguage() {
    for (lang in listOf("en", "am", "om", "ti", "so")) {
      for (kind in listOf("locked", "order", "buy", "unlock")) {
        val texts = families.map { TranslationManager.get("${kind}_$it", lang) }
        assertEquals("$kind in $lang", families.size, texts.toSet().size)
      }
      val offers = (families - "uat" + ProductCatalog.uatProducts.map { it.id }).map { TranslationManager.get("offer_$it", lang) }
      assertEquals("offer in $lang", offers.size, offers.toSet().size)
      assertTrue(offers.none { it.startsWith("offer_") })
    }
    assertEquals("Abebe, hello", personal("{name}, hello", "Abebe Kebede"))
    assertEquals("Hello", personal("{name}, hello", " "))
  }

  @Test
  fun popupAndPaymentPageFollowTheChosenUatPackage() {
    val viewModel = viewModel("aau_uat")
    rule.setContent { MyApplicationTheme { FreeTrialPaywallDialog("aau_uat", viewModel) {} } }
    rule.onNodeWithTag("package_locked", useUnmergedTree = true).assertTextContains("admission test", substring = true)
    rule.onNodeWithTag("package_offer", useUnmergedTree = true).assertTextContains("Addis Ababa University", substring = true)
    tap("order_uat_all")
    rule.onNodeWithTag("package_offer", useUnmergedTree = true).assertTextContains("Both tests", substring = true)
    rule.onNodeWithTag("paywall_ultimate_premium_upgrade", useUnmergedTree = false).assertTextEquals("Buy UAT practice")
    rule.onNodeWithTag("package_price", useUnmergedTree = true).assertTextEquals("400 ETB")
    rule.onNodeWithTag("paywall_ultimate_premium_upgrade").performClick()
    rule.waitForIdle()
    assertEquals("uat_all", viewModel.purchaseRequest.value?.productId)
    assertEquals(400, viewModel.purchaseRequest.value?.amount)
  }

  @Test
  fun departmentOrdersNameTheDepartment() {
    val viewModel = viewModel("department")
    rule.setContent { MyApplicationTheme { FreeTrialPaywallDialog("department", viewModel) {} } }
    rule.onNodeWithTag("paywall_ultimate_premium_upgrade").assertIsNotEnabled()
    tap("order_department")
    rule.onNodeWithText("Economics").performClick()
    tap("order_year_4")
    rule.onNodeWithTag("paywall_ultimate_premium_upgrade").assertIsEnabled()
    rule.onNodeWithTag("paywall_ultimate_premium_upgrade").performClick()
    rule.waitForIdle()
    assertEquals("university_economics_y4_full_year", viewModel.purchaseRequest.value?.productId)
    assertEquals(500, viewModel.purchaseRequest.value?.amount)
  }

  @Test
  fun paymentPageSpeaksAboutThePackage() {
    val viewModel = viewModel("exit_exam")
    viewModel.placeOrder(ProductCatalog.get("exit_exam")!!)
    rule.setContent { MyApplicationTheme { SleekPaymentVerificationScreen(viewModel) {} } }
    rule.onNodeWithText("Abebe, the last exam before you graduate").assertExists()
    rule.onNodeWithText("Open my exit exam").assertExists()
    rule.onNodeWithTag("payment_total").assertTextEquals("300 ETB")
  }

  @Test
  fun exitExamHasNoSemestersAndNothingAfterIt() {
    val viewModel = viewModel("exit_exam")
    viewModel.saveDepartmentSetup("Computer Science", "Year 4")
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitUntil(10_000) { viewModel.subjects.value.any { it.id == "exit_cs" } }
    rule.waitForIdle()
    rule.onNodeWithText("Semester", substring = true, ignoreCase = true).assertDoesNotExist()
    rule.onAllNodesWithText("Computer Science Exit Exam").onFirst().assertExists()
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("next_step"))
    rule.onNodeWithText("this is the last step", substring = true).assertExists()
    rule.onNodeWithTag("next_step_open").assertDoesNotExist()
  }

  @Test
  fun practiceCanStopEarlyAndScoresWhatWasAnswered() {
    val viewModel = viewModel("aau_uat")
    viewModel.activeSubject.value = StudySubject("uat_verbal", "Verbal Reasoning", "english", "aau_uat")
    viewModel.activeExamMode.value = "practice"
    viewModel.showContentPlayView.value = true
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    rule.waitUntil(10_000) { viewModel.activeQuestions.value.size > 100 }
    rule.waitForIdle()
    rule.onNodeWithTag("question_finish").assertDoesNotExist()
    tap("answer_" + viewModel.activeQuestions.value.first().correctOption)
    rule.onNodeWithTag("reveal_answer_button").performClick()
    rule.waitForIdle()
    rule.onNodeWithText("Abebe, that is correct!").assertExists()
    rule.onNodeWithTag("question_finish").performClick()
    rule.waitUntil(5_000) { viewModel.showScoreResultModal.value }
    assertEquals(1, viewModel.questionsCount.value)
    assertEquals(100, viewModel.calculatedScorePercent.value)
  }

  @Test
  fun leavingAnExamWithAnswersAsksFirst() {
    val viewModel = viewModel("aau_uat")
    viewModel.activeSubject.value = StudySubject("uat_verbal", "Verbal Reasoning", "english", "aau_uat")
    viewModel.activeExamMode.value = "exam"
    viewModel.showContentPlayView.value = true
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    rule.waitUntil(10_000) { viewModel.activeQuestions.value.size > 100 }
    rule.waitForIdle()
    tap("answer_A")
    rule.onNodeWithTag("crumb_0").performClick()
    rule.waitForIdle()
    rule.onNodeWithTag("danger_cancel").performClick()
    rule.waitForIdle()
    assertTrue(viewModel.showContentPlayView.value)
    assertEquals(1, viewModel.userSelectedAnswers.value.size)
    rule.onNodeWithTag("crumb_0").performClick()
    rule.waitForIdle()
    rule.onNodeWithTag("danger_confirm").performClick()
    rule.waitForIdle()
    assertEquals(false, viewModel.showContentPlayView.value)
  }

  @Test
  fun aSavedBookPageOpensFromTheHomePage() {
    val viewModel = viewModel("euee_natural")
    val book = com.example.ui.screens.OfficialTextbookRegistry.getTextbooksForSubject("Biology").first { it.grade == "Grade 11" }
    viewModel.toggleSaveTextbookBookmark(book.fileName, 12)
    viewModel.showSavedMaterialPickerModal.value = true
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    rule.waitUntil(10_000) { viewModel.subjects.value.isNotEmpty() }
    rule.waitForIdle()
    tap("picker_saved_textbooks")
    rule.onNodeWithText("Page 12").performClick()
    rule.waitForIdle()
    assertTrue(viewModel.showTextbookReader.value)
    assertEquals("Biology", viewModel.activeSubject.value?.name)
    rule.onNodeWithText("Grade 11, Page 12").assertExists()
  }

  @Test
  fun everySmallSuccessShowsATick() {
    val viewModel = viewModel("euee_natural")
    fun said() = viewModel.confirmation.value?.messageKey.also { viewModel.confirmation.value = null }
    viewModel.toggleSaveNote("n1").also { assertEquals("done_saved", said()) }
    viewModel.unsave { viewModel.toggleSaveNote("n1") }.also { assertEquals(null, said()) }
    viewModel.undo().also { assertEquals("undo_done", said()) }
    viewModel.toggleSaveNote("n1").also { assertEquals("undo_unsaved", said()) }
    viewModel.toggleTaskCompletion("t1", true).also { assertEquals("done_ticked", said()) }
    viewModel.toggleTaskCompletion("t1", false).also { assertEquals(null, said()) }

    rule.setContent { MyApplicationTheme { com.example.ui.components.ConfirmBar(viewModel.confirmation.collectAsState().value, "en", { viewModel.confirmation.value = null }) } }
    rule.onNodeWithTag("confirm_bar").assertDoesNotExist()
    viewModel.confirm("done_saved")
    rule.waitForIdle()
    rule.onNodeWithTag("confirm_bar").assertExists()
    rule.onNodeWithText("Saved").assertExists()
    rule.mainClock.advanceTimeBy(3_000)
    rule.waitForIdle()
    rule.onNodeWithTag("confirm_bar").assertDoesNotExist()
  }

  @Test
  fun chaptersOfDifferentGradesStayApart() {
    fun note(id: String, grade: String, unit: String) = SubjectNote(id, "biology", unit, "Title $id", "", grade)
    val notes = sortNotesByUnitAndSection(
      listOf(note("c", "Grade 12", "Unit 1: DNA"), note("b", "Grade 9", "Unit 2: Cells"), note("a", "Grade 9", "Unit 1: Biology"))
    )
    assertEquals(listOf("a", "b", "c"), notes.map { it.id })
    assertEquals(listOf("Grade 9 1 Biology", "Grade 9 2 Cells", "Grade 12 1 DNA"), chaptersOf(notes).map { "${it.grade} ${it.number} ${it.title}" })
  }
}
