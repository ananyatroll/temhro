package com.example

import android.app.Application
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.test.click
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.StudyRepository
import com.example.data.UserProgress
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.screens.ContentPlayView
import com.example.ui.screens.FlashcardScreen
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.runBlocking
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
class ExamTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()
  @get:Rule val rule = createComposeRule()
  private val app: Application get() = ApplicationProvider.getApplicationContext()

  private fun open(withPageTours: Boolean = false): StudyViewModel {
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.seedDatabaseIfEmpty()
      repository.updateProgress(UserProgress(username = "Abebe", activePackageId = "euee_natural"))
      repository.approvePayment("euee_natural")
    }
    return studyViewModel(app, withPageTours).also { model ->
      rule.waitFor(20_000) { !model.isLibraryLoading.value && model.subjects.value.any { !model.isSubjectLocked(it) } }
      model.chooseStudyGrade("Grade 9")
    }
  }

  private fun StudyViewModel.choose(id: String = "biology") {
    activeSubject.value = subjects.value.first { it.id == id }
    initiateModeSelection()
  }

  private fun tap(tag: String) { rule.onNodeWithTag(tag).performClick(); rule.waitForIdle() }

  private fun StudyViewModel.startExam() {
    choose()
    tap("exam_mode_select_button")
    rule.waitFor(20_000) { examSizeChoices.value == listOf(20, 50, 100) }
    rule.waitForIdle()
    rule.onNodeWithTag("exam_size_20").performScrollTo()
    tap("exam_size_20")
    rule.onNodeWithTag("exam_rule_time", useUnmergedTree = true).assertTextContains("20 questions in 30 minutes")
    tap("exam_start")
    rule.waitFor(20_000) { showContentPlayView.value && timerRemainingSeconds.value > 0 }
    rule.waitForIdle()
  }

  @Test
  fun anExamHidesTheAnswersUntilItIsHandedIn() {
    val model = open()
    rule.setContent { MyApplicationTheme { ContentPlayView(model) } }
    model.startExam()
    val questions = model.activeQuestions.value
    assertEquals(20, questions.size)
    assertTrue(model.timerRemainingSeconds.value in 1700..1800)

    // An answer can be changed, and says nothing yet
    val first = questions[0]
    val wrong = listOf("A", "B", "C", "D").first { it != first.correctOption }
    rule.onNodeWithTag("answer_$wrong").performScrollTo(); tap("answer_$wrong")
    rule.onNodeWithTag("answer_verdict").assertDoesNotExist()
    rule.onNodeWithTag("answer_${first.correctOption}").performScrollTo(); tap("answer_${first.correctOption}")
    assertEquals(first.correctOption, model.userSelectedAnswers.value[first.id])
    assertTrue(model.revealedAnswers.value.isEmpty())

    tap("exam_flag")
    tap("exam_overview")
    tap("exam_go_5")
    assertEquals(4, model.currentQuestionIndex.value)

    // 19 are still open, so handing in asks first; they count as wrong
    tap("exam_overview")
    tap("exam_hand_in")
    assertFalse(model.showScoreResultModal.value)
    tap("danger_confirm")
    assertEquals(listOf(1, 20, 5), listOf(model.correctAnswersCount.value, model.questionsCount.value, model.calculatedScorePercent.value))

    tap("result_review")
    rule.onNodeWithTag("answer_verdict").assertIsDisplayed()
    assertEquals("review", model.activeExamMode.value)
  }

  @Test
  fun anExamGoesOnAfterTheAppWasClosedAndEndsWhenTheTimeIsUp() {
    val model = open()
    rule.setContent { MyApplicationTheme { ContentPlayView(model) } }
    model.startExam()
    model.selectAnswer(model.activeQuestions.value[0].id, "A")
    model.goToQuestion(3)
    model.toggleExamFlag(model.activeQuestions.value[3].id)

    val later = studyViewModel(app)
    rule.waitFor(20_000) { later.showContentPlayView.value }
    assertEquals(model.activeQuestions.value.map { it.id }, later.activeQuestions.value.map { it.id })
    assertEquals(model.userSelectedAnswers.value, later.userSelectedAnswers.value)
    assertEquals(model.examFlags.value, later.examFlags.value)
    assertEquals(3, later.currentQuestionIndex.value)
    assertTrue(later.timerRemainingSeconds.value in 1..1800)

    // Closed until after the end
    val prefs = app.getSharedPreferences("offline_study_local_cache", 0)
    val saved = com.example.data.SavedExam.from(prefs.getString("exam_in_progress", null)!!)!!
    prefs.edit().putString("exam_in_progress", saved.copy(endsAt = System.currentTimeMillis() - 1000).toJson()).commit()
    val tooLate = studyViewModel(app)
    rule.waitFor(20_000) { tooLate.showScoreResultModal.value }
    assertTrue(tooLate.examTimeIsUp.value)
    assertEquals(20, tooLate.questionsCount.value)
    assertFalse(prefs.contains("exam_in_progress"))
  }

  @Test
  fun aQuestionDoesNotComeBackBeforeTheOthersHadTheirTurn() {
    val first = open()
    rule.setContent { MyApplicationTheme { ContentPlayView(first) } }
    val shown = mutableListOf<String>()
    fun StudyViewModel.visit() {
      choose()
      startSubjectMode("practice")
      rule.waitFor(20_000) { showContentPlayView.value }
      repeat(3) { rule.waitForIdle(); shown += activeQuestions.value[currentQuestionIndex.value].id; questionShown(activeQuestions.value[currentQuestionIndex.value]); goToQuestion(currentQuestionIndex.value + 1) }
      resetPlayState()
    }
    repeat(4) { first.visit() }
    // Also not after the app was closed
    val later = studyViewModel(app).also { model -> rule.waitFor(20_000) { !model.isLibraryLoading.value && model.subjects.value.any { !model.isSubjectLocked(it) } } }
    repeat(2) { later.visit() }
    assertEquals(shown.size, shown.toSet().size)
  }

  private fun examsCompleted() = runBlocking { AppDatabase.getDatabase(app).educationDao().getUserProgressDirect()!!.examsCompleted }

  @Test
  fun anExamIsScoredOnceAndASavedOneWithoutQuestionsIsForgotten() {
    val model = open()
    rule.setContent { MyApplicationTheme { ContentPlayView(model) } }
    model.startExam()
    model.finishExam()
    rule.waitFor(10_000) { examsCompleted() == 1 }
    model.finishExam()
    model.reviewExam()
    model.finishExam()
    rule.waitForIdle()
    Thread.sleep(300)
    rule.waitForIdle()
    assertEquals(1, examsCompleted())
    model.resetPlayState()

    model.startExam()
    val prefs = app.getSharedPreferences("offline_study_local_cache", 0)
    val saved = com.example.data.SavedExam.from(prefs.getString("exam_in_progress", null)!!)!!
    prefs.edit().putString("exam_in_progress", saved.copy(questionIds = listOf("gone")).toJson()).commit()
    val later = studyViewModel(app)
    rule.waitFor(20_000) { !prefs.contains("exam_in_progress") }
    assertFalse(later.showContentPlayView.value)
  }

  @Test
  fun aTapOnAPageDoesNotReachThePageUnderIt() {
    val model = open()
    var taps = 0
    model.activeSubject.value = model.subjects.value.first { it.id == "biology" }
    rule.setContent {
      MyApplicationTheme {
        androidx.compose.foundation.layout.Box(androidx.compose.ui.Modifier.fillMaxSize().clickable { taps++ })
        ContentPlayView(model)
      }
    }
    rule.waitFor(20_000) { model.activeNotes.value.isNotEmpty() }
    model.showNotesTableOfContents.value = true
    rule.waitForIdle()
    rule.onRoot().performTouchInput { click(androidx.compose.ui.geometry.Offset(width - 3f, height - 3f)) }
    model.showNotesTableOfContents.value = false
    model.showNotesView.value = true
    rule.waitForIdle()
    rule.onRoot().performTouchInput { click(androidx.compose.ui.geometry.Offset(width - 3f, height / 2f)) }
    rule.waitForIdle()
    assertEquals(0, taps)
  }

  private fun StudyViewModel.watch(page: String, stops: List<String>) {
    rule.waitFor(10_000) { runCatching { rule.onNodeWithTag("tour_next").assertExists() }.isSuccess }
    for (stop in stops) {
      rule.waitForIdle()
      rule.onNodeWithTag("tour_title").assertTextContains(TranslationManager.get("tour_$stop", "en"))
      if (stop == "note_size") rule.onNodeWithTag("reader_size").assertExists()
      if (stop == "note_paper") rule.onNodeWithTag("paper_dark").assertExists()
      for (lang in listOf("en", "am", "om", "ti", "so")) for (key in listOf("tour_$stop", "tour_${stop}_text")) assertFalse("$key $lang", TranslationManager.get(key, lang) == key)
      rule.onNodeWithTag("tour_next").performClick()
    }
    rule.waitForIdle()
    rule.onNodeWithTag("tour").assertDoesNotExist()
    assertTrue(page in pageToursSeen.value)
  }

  @Test
  fun notesAndQuestionsExplainThemselvesOnTheFirstVisitOnly() {
    val model = open(withPageTours = true)
    model.activeSubject.value = model.subjects.value.first { it.id == "biology" }
    rule.setContent { MyApplicationTheme { ContentPlayView(model) } }
    rule.waitFor(20_000) { model.activeNotes.value.isNotEmpty() }
    model.showNotesView.value = true
    model.watch("notes", listOf("note_settings", "note_size", "note_paper", "note_save", "note_next"))
    rule.onNodeWithTag("paper_dark").assertDoesNotExist()
    model.resetPlayState()

    model.choose()
    rule.waitFor(10_000) { model.questionGrades.value.isNotEmpty() }
    model.watch("mode", listOf("mode_choose", "mode_practice", "mode_exam"))
    tap("practice_mode_select_button")
    rule.waitFor(20_000) { model.showContentPlayView.value }
    model.watch("practice", listOf("question_answer", "question_save", "question_next"))
    model.resetPlayState()
    model.startExam()
    model.watch("exam", listOf("exam_clock", "exam_flag", "exam_overview"))
    assertTrue(model.timerRemainingSeconds.value >= 1799)
    model.resetPlayState()

    assertEquals(setOf("notes", "mode", "practice", "exam"), StudyViewModel(app).pageToursSeen.value)
    model.showTourAgain()
    assertTrue(model.pageToursSeen.value.isEmpty())
  }

  @Test
  fun flashcardsExplainThemselvesAndStartWithAnotherCardEachTime() {
    val model = open(withPageTours = true)
    fun visit() { model.activeSubject.value = model.subjects.value.first { it.id == "biology" }; model.startFlashcards() }
    visit()
    rule.setContent { MyApplicationTheme { FlashcardScreen(model) } }
    model.watch("cards", listOf("card_choose", "card_flip", "card_rate", "card_shuffle", "card_save"))
    val orders = List(4) { visit(); model.cardOrder.value }
    assertEquals(4, orders.toSet().size)
  }
}
