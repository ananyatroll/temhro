package com.example

import android.app.Application
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.core.app.ApplicationProvider
import com.example.data.*
import com.example.ui.*
import com.example.ui.screens.ContentPlayView
import com.example.ui.screens.GradePlannerScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.ScoreTool
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.tools.FocusTimer
import com.example.ui.tools.TimerStore
import com.example.ui.tools.grades.GradeRecord
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.random.Random

/** The history, the way back to where the student stopped, the scoreboards and the exit exam. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class StudyLogTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()
  @get:Rule val rule = createComposeRule()
  private val app: Application get() = ApplicationProvider.getApplicationContext()

  private fun open(packageId: String): StudyViewModel {
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.seedDatabaseIfEmpty()
      repository.updateProgress(UserProgress(username = "Abebe", activePackageId = packageId))
      if (packageId == "euee_natural") repository.approvePayment(packageId)
    }
    return studyViewModel(app).also { model -> rule.waitFor(20_000) { !model.isLibraryLoading.value && model.userProgress.value.activePackageId == packageId } }
  }

  private fun tap(tag: String) { rule.onNodeWithTag(tag).performClick(); rule.waitForIdle() }

  @Test
  fun aPracticeGoesOnWhereItStoppedAndIsInTheHistoryOnce() {
    val model = open("euee_natural")
    model.chooseStudyGrade("Grade 9")
    rule.setContent { MyApplicationTheme { ContentPlayView(model) } }
    val biology = model.subjects.value.first { it.id == "biology" }
    model.activeSubject.value = biology
    model.initiateModeSelection()
    rule.waitForIdle()
    tap("practice_mode_select_button")
    rule.waitFor(20_000) { model.showContentPlayView.value && model.activeQuestions.value.isNotEmpty() }
    rule.waitForIdle()
    val questions = model.activeQuestions.value
    model.selectAnswer(questions[0].id, questions[0].correctOption)
    model.goToQuestion(1)
    model.selectAnswer(questions[1].id, listOf("A", "B", "C", "D").first { it != questions[1].correctOption })
    model.resetPlayState()
    rule.waitFor(10_000) { model.results.value.size == 1 }
    model.results.value.single().let { assertEquals(listOf("practice", 1, 2, 1), listOf(it.kind, it.right, it.total, it.wrong)) }
    assertEquals(2, model.studyPlaces.value["biology|questions"]?.number)

    // The same questions, the same answers, the same place
    model.initiateModeSelection()
    rule.waitForIdle()
    tap("practice_continue")
    rule.waitFor(20_000) { model.showContentPlayView.value && !model.contentLoading.value }
    assertEquals(questions.map { it.id }, model.activeQuestions.value.map { it.id })
    assertEquals(1, model.currentQuestionIndex.value)
    assertEquals(2, model.userSelectedAnswers.value.size)
    model.finishExam()
    rule.waitForIdle()
    rule.onNodeWithTag("result_facts").assertExists()
    rule.onNodeWithTag("answer_sheet").assertExists()
    assertNull("a finished practice has nothing to go on with", model.studyPlaces.value["biology|questions"])
    assertEquals("still the same practice", 1, model.results.value.size)
    // A tap on a number shows that question with its answer
    rule.onNodeWithTag("sheet_2").performScrollTo().performClick()
    rule.waitForIdle()
    assertEquals("review" to 1, model.activeExamMode.value to model.currentQuestionIndex.value)
    model.resetPlayState()

    // And from the history again
    rule.waitFor(10_000) { model.hasAnswers(model.results.value.single()) }
    model.reopen(model.results.value.single())
    rule.waitFor(20_000) { model.showContentPlayView.value }
    assertEquals("review", model.activeExamMode.value)
    assertEquals(2, model.activeQuestions.value.size)
  }

  @Test
  fun aNoteOpensAgainAndTheHistoryShowsWhatWasDone() {
    val model = open("euee_natural")
    val biology = model.subjects.value.first { it.id == "biology" }
    val note = sortNotesByUnit(LessonFiles.read(app, "biology").notes)[3]
    model.activeSubject.value = biology
    model.recordNoteStudied(note)
    model.noteScrolled(note, 0.5f)
    model.studied("notes", biology, 65)
    model.studied("notes", biology, 60)
    model.cardRated(biology, true)
    model.cardRated(biology, false)
    rule.waitFor(10_000) { model.results.value.size == 2 && model.results.value.any { it.kind == "cards" && it.total == 2 } }
    assertEquals(125, model.results.value.first { it.kind == "notes" }.seconds)
    assertEquals(1, model.results.value.first { it.kind == "cards" }.right)
    assertEquals(0.5f, StudyLog(app).places()["biology|notes"]!!.scroll, 0.001f)
    assertEquals(note.id, model.studyPlaces.value["biology|notes"]!!.itemId)
    // The cards lie in the same order again, at the same card
    model.startFlashcards()
    model.cardShown(biology, 6)
    val order = model.cardOrder.value
    model.shuffleCards()
    model.startFlashcards()
    assertEquals(order to 6, model.cardOrder.value to model.currentFlashcardIndex.value)
    assertEquals("the place in the notes stays", 2, model.studyPlaces.value.size)
    val today = StudyLog(app).days()[StudyDays.today()]!!
    assertEquals(125, today.seconds)
    assertEquals(2, today.cards)
    rule.setContent { MyApplicationTheme { HistoryScreen(model) {} } }
    rule.waitForIdle()
    rule.onNodeWithTag("study_map").assertExists()
    tap("history_cards")
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("history_row"))
    rule.onNodeWithText("2 cards, 1 known").assertExists()
  }

  @Test
  fun theExitExamHasAHundredQuestionsFromAllCourses() {
    val exams = runBlocking {
      val dao = AppDatabase.getDatabase(app).educationDao()
      StudyRepository(dao, app).seedDatabaseIfEmpty()
      dao.getSubjects().first().filter { it.packageId == "exit_exam" }
    }
    assertTrue(exams.size > 5)
    for (exam in exams) {
      val questions = LessonFiles.read(app, exam.id).questions
      val own = ExitCourses.of(exam.id)
      val picked = examOfAllCourses(questions, own, EXIT_EXAM_QUESTIONS, emptySet(), Random(1))
      assertEquals(exam.id, minOf(EXIT_EXAM_QUESTIONS, questions.size), picked.size)
      assertEquals(exam.id, picked.size, picked.map { it.id }.toSet().size)
      val inFile = questions.map { unitKey(it.unit) }.toSet()
      assertEquals(exam.id, inFile, picked.map { unitKey(it.unit) }.toSet())
    }
  }

  @Test
  fun aUnitWithMoreCoursesHasMoreQuestionsAndASmallOneIsMadeUpFor() {
    fun questions(unit: String, count: Int) = List(count) { ExamQuestion(id = "$unit$it", subjectId = "x", questionText = "", optionA = "", optionB = "", optionC = "", optionD = "", correctOption = "A", explanation = "", unit = unit) }
    val units = listOf(ExitUnit("Unit 1: One", listOf("a")), ExitUnit("Unit 2: Three", listOf("b", "c", "d")), ExitUnit("Unit 3: Small", listOf("e")))
    val exam = examOfAllCourses(questions("Unit 1: One", 90) + questions("Unit 2: Three", 90) + questions("Unit 3: Small", 5), units, 100, emptySet())
    val counts = exam.groupingBy { it.unit }.eachCount()
    assertEquals(100, exam.size)
    assertEquals(5, counts["Unit 3: Small"])
    assertTrue("$counts", counts["Unit 2: Three"]!! in 70..73)
  }

  @Test
  fun eachPackageHasTheScoresThatFitIt() {
    assertEquals(
      listOf(ScoreTool.Scoreboard, ScoreTool.Scoreboard, ScoreTool.Uat, ScoreTool.Gpa, ScoreTool.Gpa, null, null),
      listOf("euee_natural", "remedial_social", "aau_uat", "freshman", "department", "exit_exam", "coc").map(ScoreTool::of)
    )
    assertEquals(100.0, uatTotal(600, 100), 0.0)
    assertEquals(75.0, uatTotal(480, 70), 0.0001)
    assertEquals(listOf(null, Trend.Up, Trend.Down, Trend.Steady), listOf(listOf(50), listOf(50, 60), listOf(80, 60), listOf(70, 71)).map(::trendOf))
  }

  @Test
  fun aModelExamIsTurnedToOnTheWheelAndKept() {
    val model = open("euee_natural")
    rule.setContent { MyApplicationTheme { GradePlannerScreen(model) {} } }
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("scores_add"))
    tap("scores_add")
    rule.onNodeWithTag("dialog_save").assertIsNotEnabled()
    for ((subject, steps) in listOf("Mathematics" to 1, "Physics" to 0)) {
      rule.onNodeWithTag("mark_$subject").performScrollTo(); tap("mark_$subject")
      rule.onNodeWithTag("mark_wheel").performScrollTo()
      if (steps > 0) tap("mark_wheel_51")
    }
    rule.onNodeWithTag("marks_total").performScrollTo().assertTextEquals("101 of 200")
    tap("dialog_save")
    assertEquals(mapOf("Mathematics" to 51, "Physics" to 50), StudyLog(app).modelExams().single().marks)
    model.saveModelExam(ModelExam(family = "euee", day = StudyDays.today() + 1, marks = mapOf("Mathematics" to 80, "Physics" to 70)))
    rule.waitForIdle()
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("scores_newest"))
    rule.onAllNodesWithText("Going up").onFirst().assertExists()
  }

  @Test
  fun theGpaIsCountedFromTheFirstYearToTheLast() {
    val courses = listOf(GradeCourse("a", "Logic", 3), GradeCourse("b", "Maths", 4), GradeCourse("c", "Law", 2), GradeCourse("d", "New", 3))
    val results = listOf(GradeAssessment(courseId = "b", assessmentName = "Final", weightPercent = 100.0, score = 72.0, maxScore = 100.0))
    val record = GradeRecord.of(courses, results, mapOf("a" to CourseTerm(1, 1, "A"), "b" to CourseTerm(1, 2), "c" to CourseTerm(2, 1, "C")))
    assertEquals(listOf(1 to 1, 1 to 2, 2 to 1, 0 to 0), record.terms.map { it.term.year to it.term.semester })
    assertEquals(listOf(4.0, 3.0, 2.0, null), record.terms.map { it.gpa })
    assertEquals((3 * 4.0 + 4 * 3.0 + 2 * 2.0) / 9, record.gpa!!, 0.0001)
    assertEquals(9, record.credits)
  }

  @Test
  fun aLongRecordGoesOnOnTheNextSheet() {
    val courses = List(60) { GradeCourse("c$it", "Course $it", 3) }
    val record = GradeRecord.of(courses, emptyList(), courses.associate { it.id to CourseTerm(it.id.drop(1).toInt() / 20 + 1, 1, "B") })
    val sheets = mutableListOf<android.graphics.Bitmap>()
    com.example.ui.tools.grades.drawRecord(record, "Abebe", { "Year ${it.year}" }, { TranslationManager.get(it, "en") }) {
      android.graphics.Canvas(android.graphics.Bitmap.createBitmap(595, 842, android.graphics.Bitmap.Config.ARGB_8888).also { sheets += it })
    }
    assertEquals(2, sheets.size)
  }

  @Test
  fun aTimerThatEndsWhileTheAppIsClosedCountsAndStartsAnew() {
    TimerStore.write(app, FocusTimer("Biology", 25, 0L, System.currentTimeMillis() - 2_000L))
    FreeTrialReceiver().onReceive(app, android.content.Intent().putExtra("title", "Done").putExtra("msg", "25 minutes"))
    rule.waitFor(10_000) { !TimerStore.read(TimerStore.prefs(app)).isStarted }
    val sessions = runBlocking { AppDatabase.getDatabase(app).studentToolsDao().getAllStudySessions().first() }
    assertEquals(listOf("Biology" to 25), sessions.map { it.subject to it.durationMinutes })
  }

  @Test
  fun theDayAfterAnExamTheReminderTellsHowItWent() {
    val log = StudyLog(app)
    val yesterday = System.currentTimeMillis() - 24 * 3_600_000L
    log.add(StudyResult(at = yesterday - 5_000, kind = "exam", subjectId = "biology", subject = "Biology", right = 10, total = 20))
    assertNull("one result has no direction", scoreChange(log, StudyDays.today() - 1))
    log.add(StudyResult(at = yesterday, kind = "exam", subjectId = "biology", subject = "Biology", right = 16, total = 20))
    val change = scoreChange(log, StudyDays.today() - 1)!!
    assertEquals(Trend.Up to 80, change.trend to change.percent)
    val facts = NoticeFacts("Abebe", "", StudyDays.read(app.getSharedPreferences("x", 0), StudyDays.today()), change = change)
    val notice = dailyNotice(NoticeTime.Afternoon, StudyDays.today(), facts) { TranslationManager.get(it, "en") }!!
    assertEquals("Biology: up to 80%", notice.title)
    assertEquals("biology", notice.subjectId)
    assertNull(scoreChange(log, StudyDays.today()))
  }

  @Test
  fun moreCoursesAreCheaper() {
    assertEquals(listOf(150, 285, 405, 510, 600, 675, 735), (1..7).map { ProductCatalog.coursesPrice(it) })
  }
}
