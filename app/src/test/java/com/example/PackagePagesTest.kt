package com.example

import androidx.compose.ui.geometry.Offset
import android.app.Application
import android.content.ClipData
import android.content.ClipboardManager
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertHasNoClickAction
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipe
import androidx.test.core.app.ApplicationProvider
import androidx.compose.runtime.collectAsState
import com.example.data.AppDatabase
import com.example.data.LessonFiles
import com.example.data.ProductCatalog
import com.example.data.StudyRepository
import com.example.data.StudySubject
import com.example.data.SubjectNote
import com.example.data.UserProgress
import com.example.data.sortNotesByUnit
import com.example.ui.StudyViewModel
import com.example.ui.api.PriceResponse
import okhttp3.ResponseBody.Companion.toResponseBody
import retrofit2.Response
import com.example.ui.TranslationManager
import com.example.ui.exitExamOf
import com.example.ui.components.personal
import com.example.ui.screens.ContentPlayView
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.FreeTrialPaywallDialog
import com.example.ui.screens.SleekPaymentVerificationScreen
import com.example.ui.screens.chaptersOf
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.flow.first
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
class PackagePagesTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()

  @get:Rule val rule = createComposeRule()

  private val app: Application get() = ApplicationProvider.getApplicationContext()

  private fun viewModel(packageId: String): StudyViewModel {
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.seedDatabaseIfEmpty()
      repository.updateProgress(UserProgress(username = "Abebe", activePackageId = packageId))
    }
    return studyViewModel(app).apply { studentName.value = "Abebe" }
  }

  @org.junit.After fun useRealServerAgain() { com.example.ui.api.TinatApiClient.testService = null }

  private fun tap(tag: String) {
    rule.onNodeWithTag(tag).performScrollTo().performClick()
    rule.waitForIdle()
  }

  private val families = listOf("euee", "freshman", "uat", "university", "exit_exam", "coc", "remedial")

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
    rule.onNodeWithTag("order_choose_courses").assertIsNotEnabled()
    tap("order_department")
    rule.onNodeWithText("Economics").performClick()
    rule.onNodeWithTag("order_semester_1").assertDoesNotExist()
    tap("order_year_2")
    rule.onNodeWithTag("order_choose_courses").assertIsNotEnabled()
    tap("order_semester_2")
    rule.onNodeWithTag("order_choose_courses").performClick()
    rule.waitForIdle()
    rule.waitFor(10_000) { viewModel.subjectIdsWithLessons.value.isNotEmpty() }
    rule.waitForIdle()
    val (courses, empty) = ProductCatalog.courseProducts("economics", 2).filter { it.field == "sem2" }.partition { it.course in viewModel.subjectIdsWithLessons.value }
    // Without lessons it is not sold
    for (course in empty) rule.onNodeWithTag("pick_${course.course}").assertIsNotEnabled()
    rule.onNodeWithTag("courses_pay").assertIsNotEnabled()
    courses.take(2).forEach { tap("pick_${it.course}") }
    rule.onNodeWithTag("courses_count", useUnmergedTree = true).assertTextEquals("2 of 7 chosen")
    rule.onNodeWithTag("package_price", useUnmergedTree = true).assertTextEquals("${ProductCatalog.coursesPrice(2)} ETB")
    rule.onNodeWithTag("courses_pay").performClick()
    rule.waitForIdle()
    val order = viewModel.purchaseRequest.value!!
    assertEquals(ProductCatalog.coursesProduct("economics", courses.take(2).map { it.course!! })!!.id, order.productId)
    assertEquals(ProductCatalog.coursesPrice(2), order.amount)
    assertEquals("economics", order.department)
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
  fun pasteButtonsFillThePhoneAndTheCode() {
    val viewModel = viewModel("exit_exam")
    viewModel.placeOrder(ProductCatalog.get("exit_exam")!!)
    rule.setContent { MyApplicationTheme { SleekPaymentVerificationScreen(viewModel) {} } }
    val clipboard = app.getSystemService(ClipboardManager::class.java)
    fun copy(text: String) = clipboard.setPrimaryClip(ClipData.newPlainText("", text))

    clipboard.clearPrimaryClip()
    tap("paste_phone_button")
    rule.onNodeWithTag("phone_paste_empty").assertExists()
    copy("251911111111")
    tap("paste_phone_button")
    rule.onNodeWithTag("activation_phone_field").assertTextContains("251911111111")
    rule.onNodeWithTag("phone_paste_empty").assertDoesNotExist()
    rule.onNodeWithTag("payment_submit_button").assertIsNotEnabled()
    copy("ABCD2345EFGH")
    tap("paste_code_button")
    rule.onNodeWithTag("activation_code_field").assertTextContains("ABCD2345EFGH")
    rule.onNodeWithTag("payment_submit_button").assertIsEnabled()
  }

  @Test
  fun pasteSignHopsOnlyWhereItIsNeededNext() {
    val viewModel = viewModel("exit_exam")
    viewModel.placeOrder(ProductCatalog.get("exit_exam")!!)
    rule.setContent { MyApplicationTheme { SleekPaymentVerificationScreen(viewModel) {} } }
    rule.onNodeWithTag("payment_submit_button").performScrollTo()
    fun moves(tag: String): Boolean {
      rule.mainClock.autoAdvance = false
      val places = (1..130).map { rule.mainClock.advanceTimeByFrame(); rule.onNodeWithTag(tag).fetchSemanticsNode().positionInRoot.y }
      rule.mainClock.autoAdvance = true
      return places.toSet().size > 3
    }
    assertEquals(listOf(true, false), listOf(moves("paste_phone_button"), moves("paste_code_button")))
    rule.onNodeWithTag("activation_phone_field").performTextInput("0911111111")
    assertEquals(listOf(false, true), listOf(moves("paste_phone_button"), moves("paste_code_button")))
    rule.onNodeWithTag("activation_code_field").performTextInput("ABCD2345EFGH")
    assertEquals(listOf(false, false), listOf(moves("paste_phone_button"), moves("paste_code_button")))
  }

  @Test
  fun exitExamHasNoSemestersAndNothingAfterIt() {
    val viewModel = viewModel("exit_exam")
    viewModel.saveDepartmentSetup("Computer Science", "Year 4")
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.subjects.value.any { it.id == "exit_cs" } }
    rule.waitForIdle()
    rule.onNodeWithText("Semester", substring = true, ignoreCase = true).assertDoesNotExist()
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("exit_course_Compiler Design"))
    rule.waitFor(10_000) { viewModel.subjects.value.size == 1 }
    assertEquals(listOf("exit_cs"), viewModel.subjects.value.map { it.id })
    rule.onNodeWithTag("group_others").assertDoesNotExist()
    // Another department takes the place of this one
    viewModel.saveDepartmentSetup("Accounting and Finance", "Year 4")
    rule.waitFor(10_000) { viewModel.subjects.value.map { it.id } == listOf("exit_accounting") }
    rule.waitForIdle()
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("exit_course_Auditing I"))
    rule.onNodeWithTag("exit_course_Compiler Design").assertDoesNotExist()
    val sold = runBlocking { viewModel.subjectsWithLessons(ProductCatalog.get("exit_exam")!!, "Accounting and Finance").first { it.isNotEmpty() } }
    assertEquals(listOf("Accounting and Finance Exit Exam"), sold)
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("next_step"))
    rule.onNodeWithText("this is the last step", substring = true).assertExists()
    rule.onNodeWithTag("next_step_open").assertDoesNotExist()
  }

  @Test
  fun practiceCanStopEarlyAndScoresWhatWasAnswered() {
    val viewModel = viewModel("aau_uat")
    viewModel.activeSubject.value = StudySubject("uat_verbal", "Verbal Reasoning", "english", "aau_uat")
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    viewModel.startSubjectMode("practice")
    rule.waitFor(20_000) { viewModel.showContentPlayView.value && viewModel.activeQuestions.value.size > 100 }
    rule.waitForIdle()
    rule.onNodeWithTag("question_finish").assertDoesNotExist()
    tap("answer_" + viewModel.activeQuestions.value.first().correctOption)
    rule.waitForIdle()
    rule.onNodeWithText("Abebe, that is correct!").assertExists()
    rule.onNodeWithTag("question_finish").performClick()
    rule.waitFor(5_000) { viewModel.showScoreResultModal.value }
    assertEquals(1, viewModel.questionsCount.value)
    assertEquals(100, viewModel.calculatedScorePercent.value)
  }

  @Test
  fun lessonsOpenHoweverQuicklyTheStudentChangesSubject() {
    val viewModel = viewModel("uat_all")
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    val subjects = listOf("uat_verbal", "uat_quantitative", "uat_tech_maths", "uat_tech_physics", "uat_tech_verbal").map { StudySubject(it, it, "english", "aau_uat") }
    runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).approvePayment("uat_all") }
    rule.waitFor(10_000) { subjects.none(viewModel::isSubjectLocked) }
    for (round in 1..12) {
      app.getSharedPreferences("offline_study_local_cache", 0).edit().apply { subjects.forEach { remove("lessons_${it.id}") } }.commit()
      for (subject in subjects.shuffled(java.util.Random(round.toLong()))) {
        viewModel.activeSubject.value = subject
        rule.waitForIdle()
        Thread.sleep((round * 7 % 40).toLong())
      }
      val chosen = viewModel.activeSubject.value!!.id
      viewModel.startSubjectMode("practice")
      rule.waitFor(10_000) { viewModel.showContentPlayView.value }
      assertTrue(viewModel.activeQuestions.value.let { it.size >= 700 && it.all { question -> question.subjectId == chosen } })
      viewModel.resetPlayState()
    }
  }

  @Test
  fun oneSemesterIsEnoughForThePackageToBeYours() {
    val viewModel = viewModel("freshman_natural")
    runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).approvePayment("freshman_natural_science_y1_semester_1") }
    rule.waitFor(10_000) { viewModel.userProgress.value.paymentStatus == "approved" }
    val progress = viewModel.userProgress.value
    assertTrue(viewModel.ownsPackage(progress, "freshman"))
    assertEquals(false, viewModel.ownsPackage(progress, "euee"))
  }

  @Test
  fun theDepartmentIsOnlyChangedByAPaymentThatWentThrough() {
    val viewModel = viewModel("department").apply { saveDepartmentSetup("Computer Science", "Year 3") }
    viewModel.placeOrder(ProductCatalog.get("university_bais_y2_full_year")!!)
    rule.waitForIdle()
    assertEquals("Computer Science" to "Year 3", viewModel.academicDepartment.value to viewModel.academicYear.value)
  }

  @Test
  fun aCourseThatDoesNotOpenShowsItsLock() {
    val viewModel = viewModel("department").apply { saveDepartmentSetup("Business Administration and Information Systems (BAIS)", "Year 2") }
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(20_000) { !viewModel.isLibraryLoading.value }
    rule.waitForIdle()
    rule.onNodeWithTag("together_open").assertDoesNotExist()
  }

  @Test
  fun theDepartmentHasItsLessonsOnTheHomePageAndTheyComeWithThePackage() {
    val viewModel = viewModel("department").apply { saveDepartmentSetup("Economics", "Year 2") }
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.subjects.value.any { it.id == "dept_economics" } }
    rule.onNodeWithTag("group_whole").assertDoesNotExist()
    val lessons = viewModel.subjects.value.first { it.id == "dept_economics" }
    assertTrue(viewModel.isSubjectLocked(lessons))
    runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).approvePayment("university_economics_y2_full_year") }
    rule.waitFor(10_000) { !viewModel.isSubjectLocked(lessons) }
    val sold = runBlocking { viewModel.subjectsWithLessons(ProductCatalog.get("university_economics_y2_full_year")!!).first { it.isNotEmpty() } }
    assertEquals(listOf("Economics"), sold)
    assertEquals(sold, runBlocking { viewModel.subjectsWithLessons(ProductCatalog.courseProducts("economics", 2).first()).first { it.isNotEmpty() } })
  }

  @Test
  fun practiceIsForTheGradeTheStudentChose() {
    val viewModel = viewModel("euee_natural")
    rule.waitFor(10_000) { viewModel.subjects.value.isNotEmpty() }
    viewModel.activeSubject.value = viewModel.subjects.value.first { it.id == "biology" }
    viewModel.initiateModeSelection()
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    rule.waitFor(10_000) { viewModel.questionGrades.value.isNotEmpty() }
    assertEquals(listOf("EUEE", "Grade 9", "Grade 10", "Grade 11", "Grade 12"), viewModel.questionGrades.value)
    fun practise(): List<com.example.data.ExamQuestion> {
      rule.onNodeWithTag("practice_mode_select_button").performClick()
      rule.waitFor(20_000) { viewModel.showContentPlayView.value }
      val questions = viewModel.activeQuestions.value
      viewModel.resetPlayState()
      viewModel.initiateModeSelection()
      rule.waitForIdle()
      return questions
    }
    assertTrue(practise().let { all -> all.isNotEmpty() && all.all { it.grade == "EUEE" } })
    rule.onNodeWithTag("questions_grade").performClick()
    rule.onNodeWithTag("questions_grade_Grade 9").performClick()
    rule.waitFor(10_000) { viewModel.questionUnits.value.size == 6 }
    assertTrue(practise().let { all -> all.size > 400 && all.all { it.grade == "Grade 9" } })
    val cells = viewModel.questionUnits.value[2]
    rule.onNodeWithTag("questions_unit").performClick()
    rule.onNodeWithTag("questions_unit_$cells").performClick()
    rule.waitForIdle()
    assertTrue(practise().let { all -> all.isNotEmpty() && all.size < 400 && all.all { it.unit == cells } })
    // The chapters of another grade are different ones
    viewModel.chooseStudyGrade("Grade 11")
    rule.waitFor(10_000) { viewModel.questionUnits.value.isNotEmpty() && cells !in viewModel.questionUnits.value }
    assertTrue(practise().all { it.grade == "Grade 11" })
  }

  /** The code itself is not in the project, so these run with it only when it is given: OWNER_CODE="..." gradlew test */
  private val ownerCode: String? = System.getenv("OWNER_CODE")

  private fun allSubjects() = runBlocking { AppDatabase.getDatabase(app).educationDao().getSubjects().first() }

  @Test
  fun anOrdinaryNameOpensNothing() {
    val viewModel = viewModel("euee_natural")
    rule.waitFor(10_000) { viewModel.subjects.value.isNotEmpty() }
    for (name in listOf("Ananya", "Abebe Kebede", "")) {
      viewModel.saveStudentProfile(name = name)
      rule.waitForIdle()
      rule.waitFor(10_000) { viewModel.confirmation.value?.messageKey == "done_answers" }
      assertTrue(allSubjects().count(viewModel::isSubjectLocked) > 50)
    }
  }

  @Test
  fun theOwnersCodeOpensEverythingOnTheWelcomePage() {
    org.junit.Assume.assumeNotNull(ownerCode)
    val viewModel = viewModel("euee_natural")
    rule.waitFor(10_000) { viewModel.subjects.value.any(viewModel::isSubjectLocked) }
    viewModel.saveStudentProfile(name = " ${ownerCode!!.lowercase()} ")
    rule.waitFor(10_000) { allSubjects().none(viewModel::isSubjectLocked) }
    assertEquals(ownerCode.substringBefore(' ').lowercase().replaceFirstChar(Char::uppercase), viewModel.studentName.value)
  }

  @Test
  fun theOwnersCodeOpensEverythingOnTheProfilePageAndStaysAfterARestart() {
    org.junit.Assume.assumeNotNull(ownerCode)
    val viewModel = viewModel("department")
    viewModel.saveDepartmentSetup("Economics", "Year 2")
    rule.waitFor(10_000) { viewModel.subjects.value.any(viewModel::isSubjectLocked) }
    viewModel.profileUsernameEditInput.value = ownerCode!!
    viewModel.submitUsername()
    rule.waitFor(10_000) { allSubjects().none(viewModel::isSubjectLocked) }
    assertEquals("department", viewModel.userProgress.value.activePackageId)
    val later = studyViewModel(app).apply { freeTrialActivatedAtMillis.value = 1L }
    rule.waitFor(10_000) { later.subjects.value.isNotEmpty() && allSubjects().none(later::isSubjectLocked) }
  }

  @Test
  fun aChosenGradeShowsOnlyThatGradeInCardsAndQuestionsOfEverySubject() {
    val viewModel = viewModel("euee_natural")
    rule.waitFor(10_000) { viewModel.subjects.value.isNotEmpty() }
    runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).approvePayment("euee_natural") }
    fun subject(id: String) = viewModel.subjects.value.first { it.id == id }
    viewModel.activeSubject.value = subject("biology")
    viewModel.showFlashcardSubjectDetailId.value = "biology"
    rule.setContent { MyApplicationTheme { com.example.ui.screens.FlashcardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.subjectFlashcards.value.orEmpty().size > 2000 }
    rule.onNodeWithTag("cards_grade").performClick()
    rule.onNodeWithTag("cards_grade_Grade 9").performClick()
    rule.waitForIdle()

    val byText = viewModel.subjectFlashcards.value!!.groupBy({ it.questionText }, { it.gradeLevel })
    val seen = (0 until 60).mapNotNull { position ->
      viewModel.currentFlashcardIndex.value = position
      rule.waitForIdle()
      rule.onAllNodes(androidx.compose.ui.test.SemanticsMatcher("a card") { node -> androidx.compose.ui.semantics.SemanticsProperties.Text in node.config && node.config[androidx.compose.ui.semantics.SemanticsProperties.Text].any { it.text in byText } }, useUnmergedTree = true)
        .fetchSemanticsNodes().firstOrNull()?.config?.get(androidx.compose.ui.semantics.SemanticsProperties.Text)?.first { it.text in byText }?.text
    }
    assertTrue("${seen.size}", seen.size > 50)
    assertEquals(emptyList<String>(), seen.filter { "Grade 9" !in byText.getValue(it) })

    // The same grade waits in the questions of another subject, and after a restart
    for (model in listOf(viewModel, studyViewModel(app))) {
      rule.waitFor(10_000) { model.subjects.value.any { it.id == "chemistry" } && model.userProgress.value.paymentStatus == "approved" }
      model.activeSubject.value = subject("chemistry")
      model.initiateModeSelection()
      val questions = runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).getQuestionsBySubject("chemistry").first { it.size > 2000 } }
      assertTrue(questions.any { it.grade == "Grade 9" })
      assertEquals("Grade 9", model.studyGrade.value)
    }
  }

  @Test
  fun theExitExamShowsTheCoursesOfTheOwnDepartmentOnly() {
    val exams = com.example.data.ExitCourses.exams
    assertEquals(17, exams.getValue("exit_bais").sumOf { it.courses.size })
    assertEquals(ProductCatalog.departmentNames.size, exams.size)
    exams.forEach { (id, units) -> assertEquals(id, units.flatMap { it.courses }.toSet().size, units.sumOf { it.courses.size }) }
    val viewModel = viewModel("exit_exam")
    // A short name that an older version saved finds its exam too, and an unknown one never opens those of the others
    for (saved in ProductCatalog.departmentNames.values + "BAIS") {
      viewModel.saveDepartmentSetup(saved, "Year 4")
      rule.waitFor(10_000) { viewModel.subjects.value.singleOrNull()?.name == exitExamOf(ProductCatalog.fullDepartmentName(saved)) }
      val exam = viewModel.subjects.value.single().id
      val inQuestions = runBlocking { StudyRepository(AppDatabase.getDatabase(ApplicationProvider.getApplicationContext()).educationDao(), ApplicationProvider.getApplicationContext()).getQuestionsBySubject(exam).first { it.isNotEmpty() } }.map { it.unit }.toSet()
      assertEquals(exam, inQuestions, exams.getValue(exam).map { it.name }.toSet())
    }
    viewModel.saveDepartmentSetup("Medicine", "Year 4")
    rule.waitFor(10_000) { viewModel.subjects.value.isEmpty() }
    assertFalse(ProductCatalog.isDepartment("Medicine"))
    assertFalse(ProductCatalog.isDepartment(""))

    viewModel.saveDepartmentSetup("Computer Science", "Year 4")
    assertEquals("Business Administration and Information Systems (BAIS)", ProductCatalog.fullDepartmentName("Business Administration and Information Systems"))
    assertEquals("Electrical Engineering", ProductCatalog.fullDepartmentName("Electrical and Computer Engineering"))
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.subjects.value.singleOrNull()?.id == "exit_cs" }
    for (course in exams.getValue("exit_cs").flatMap { it.courses }) rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("exit_course_$course"))
    rule.onNodeWithTag("exit_course_Strategic Management").assertDoesNotExist()
    rule.onNodeWithTag("exit_course_Introduction to Artificial Intelligence").performClick()
    assertEquals("Unit 6: Intelligent Systems", viewModel.questionUnit.value)
    assertTrue(viewModel.showModeSelectionModal.value)
  }

  @Test
  fun aPackageWithoutCoursesNeverShowsThoseOfAnother() {
    val viewModel = viewModel("coc_law")
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(20_000) { !viewModel.isLibraryLoading.value }
    rule.waitFor(20_000) { rule.onAllNodesWithTag("empty_action").fetchSemanticsNodes().isNotEmpty() }
    assertTrue(viewModel.subjects.value.isEmpty())
  }

  @Test
  fun theRoadmapLeadsToEveryPackage() {
    val viewModel = viewModel("euee_natural")
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.subjects.value.isNotEmpty() }
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("road"))
    for (id in listOf("aau_uat", "remedial", "freshman", "department", "exit_exam")) rule.onNodeWithTag("road_$id").assertHasClickAction()
    rule.onNodeWithTag("road_euee").assertHasNoClickAction()
    rule.onNodeWithTag("road_remedial").performScrollTo().performClick()
    rule.waitForIdle()
    rule.onNodeWithTag("modal_upgrade_premium_button").assertExists()
  }

  @Test
  fun buyingTheNextStepClosesThePopup() {
    val viewModel = viewModel("euee_natural")
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel); ContentPlayView(viewModel) } }
    rule.waitFor(10_000) { viewModel.subjects.value.isNotEmpty() }
    rule.waitForIdle()
    rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("next_step_open"))
    rule.onNodeWithTag("next_step_open").performClick()
    rule.waitForIdle()
    rule.onNodeWithTag("modal_upgrade_premium_button").performClick()
    rule.waitForIdle()
    assertTrue(viewModel.showPaymentVerificationScreen.value)
    rule.onNodeWithTag("modal_upgrade_premium_button").assertDoesNotExist()
    rule.onNodeWithTag("payment_close").assertExists()
  }

  @Test
  fun aBookDownloadCanBePausedAndStopped() {
    val viewModel = viewModel("euee_natural")
    val book = com.example.ui.screens.OfficialTextbookRegistry.booksFor(StudySubject("x", "Biology", "", "euee_natural")).first()
    viewModel.bookDownload.value = com.example.ui.BookDownload(book, 40)
    rule.setContent { MyApplicationTheme { com.example.ui.screens.OfficialTextbookScreen(StudySubject("biology", "Biology", "biology", "euee_natural"), {}, viewModel) } }
    rule.waitForIdle()
    tap("book_pause")
    assertTrue(viewModel.bookDownload.value!!.isPaused)
    rule.onNodeWithText("Paused: ${book.grade}, 40%").assertExists()
    rule.onNodeWithTag("book_resume").assertIsEnabled()
    tap("book_stop")
    assertEquals(null, viewModel.bookDownload.value)
    rule.onNodeWithTag("book_open").assertExists()
  }

  @Test
  fun aBookCanBeDeletedAndASwipeBringsTheNextGrade() {
    val viewModel = viewModel("euee_natural")
    val subject = StudySubject("biology", "Biology", "biology", "euee_natural")
    val books = com.example.ui.screens.OfficialTextbookRegistry.booksFor(subject)
    assertEquals(listOf("Grade 12", "Grade 11", "Grade 10", "Grade 9"), books.map { it.grade })
    val file = java.io.File(java.io.File(app.filesDir, "official_textbooks").apply { mkdirs() }, books[1].fileName).apply { writeText("%PDF-") }
    rule.setContent { MyApplicationTheme { com.example.ui.screens.OfficialTextbookScreen(subject, {}, viewModel) } }
    fun turn(x: Float) { rule.onNodeWithTag("book_page").performTouchInput { swipe(Offset(width / 2 - x / 2, height * 0.8f), Offset(width / 2 + x / 2, height * 0.8f), 120) }; rule.waitForIdle() }
    val start = books.indexOfFirst { runCatching { rule.onNodeWithText(it.title).assertExists() }.isSuccess }
    turn(-600f)
    rule.onNodeWithText(books[(start + 1) % 4].title).assertExists()
    turn(600f); turn(600f)
    rule.onNodeWithText(books[(start + 3) % 4].title).assertExists()
    tap("book_Grade 11")
    tap("book_delete")
    rule.onNodeWithText("Keep it").performClick()
    rule.waitForIdle()
    assertTrue(file.exists())
    tap("book_delete")
    rule.onNodeWithText("Delete").performClick()
    rule.waitFor(5_000) { !file.exists() }
    rule.waitFor(5_000) { runCatching { rule.onNodeWithTag("book_delete").assertDoesNotExist() }.isSuccess }
    rule.onNodeWithText("Download the book").assertExists()
  }

  private fun showDialog(viewModel: StudyViewModel, packageId: String) =
    rule.setContent { MyApplicationTheme { com.example.ui.screens.EnrollmentConfirmationModal(packageId, viewModel, {}, {}) } }

  private fun bais() = viewModel("department").apply { saveDepartmentSetup("Business Administration and Information Systems (BAIS)", "Year 2", 1) }

  @Test
  fun aLockedCourseOpensTheListWithThatCourseTicked() {
    val viewModel = bais()
    rule.setContent { MyApplicationTheme { FreeTrialPaywallDialog("university_bais_course_bais_y2_s1_mgmt", viewModel) {} } }
    rule.onNodeWithTag("pick_bais_y2_s1_mgmt").assertIsSelected()
    rule.onNodeWithTag("package_price", useUnmergedTree = true).assertTextEquals("150 ETB")
    rule.onNodeWithTag("courses_pay").performClick()
    rule.waitForIdle()
    val order = viewModel.purchaseRequest.value!!
    assertEquals("university_bais_course_bais_y2_s1_mgmt", order.productId)
    assertEquals(150, order.amount)
  }

  @Test
  fun sevenCoursesAreTheMostAndSearchFindsOtherSemesters() {
    val viewModel = bais()
    showDialog(viewModel, "department")
    rule.onNodeWithTag("order_choose_courses").performClick()
    rule.waitForIdle()
    val now = ProductCatalog.courseProducts("bais", 2)
    // Every course of the department is listed, not only the semester of the student
    rule.onNodeWithTag("pick_bais_y2_s2_hrm").assertExists()
    rule.onNodeWithTag("pick_bais_y4_s2_proj").assertExists()
    now.filter { it.field == "sem1" }.forEach { tap("pick_${it.course}") }
    assertEquals(6, now.count { it.field == "sem1" })
    rule.onNodeWithTag("course_search").performTextInput("marketing")
    rule.waitForIdle()
    tap("pick_bais_y2_s2_mkt")
    rule.onNodeWithTag("courses_count", useUnmergedTree = true).assertTextEquals("7 of 7 chosen")
    rule.onNodeWithTag("courses_note", useUnmergedTree = true).assertTextContains("the most for one order", substring = true)
    rule.onNodeWithTag("course_search").performTextClearance()
    rule.onNodeWithTag("course_search").performTextInput("human res")
    rule.waitForIdle()
    rule.onNodeWithTag("pick_bais_y2_s2_hrm").assertIsNotEnabled()
    rule.onNodeWithTag("course_search").performTextClearance()
    rule.waitForIdle()
    // Ticked in another semester, and still in sight
    tap("pick_bais_y2_s2_mkt")
    rule.onNodeWithTag("courses_count", useUnmergedTree = true).assertTextEquals("6 of 7 chosen")
    rule.onNodeWithTag("course_search").performTextInput("zzzz")
    rule.waitForIdle()
    rule.onNodeWithTag("courses_empty", useUnmergedTree = true).assertExists()
  }

  @Test
  fun severalCoursesOpenTogetherAndNothingElse() {
    val viewModel = bais()
    val wanted = listOf("bais_y2_s1_mgmt", "bais_y2_s1_is", "bais_y3_s2_db2")
    val id = ProductCatalog.coursesProduct("bais", wanted)!!.id
    runBlocking {
      val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
      repository.approvePayment(id)
      repository.grantEntitlement(id)
    }
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.userProgress.value.purchasedPackageId == id }
    rule.waitForIdle()
    val all = ProductCatalog.departmentNames.values.flatMap { com.example.data.departmentCurriculum(it) }.flatMap { it.second }.flatMap { it.second }
    assertEquals(wanted.toSet(), all.filter { !viewModel.isSubjectLocked(it) }.map { it.id }.toSet())
    assertEquals(listOf("dept_bais"), allSubjects().filter { it.packageId == "department" && !viewModel.isSubjectLocked(it) }.map { it.id })
    assertTrue(viewModel.ownsPackage(viewModel.userProgress.value, "department"))
  }

  @Test
  fun theHomePageStartsWithTheSemesterOfTheStudent() {
    val viewModel = bais()
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(20_000) { !viewModel.isLibraryLoading.value }
    rule.waitForIdle()
    val first = com.example.data.departmentCurriculum("BAIS").first().second
    for ((n, semester) in first.withIndex()) {
      rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasTestTag("group_y2_s${n + 1}"))
      // A semester is a title and not a button, and its courses are always there
      rule.onNodeWithTag("group_y2_s${n + 1}").assert(hasClickAction().not())
      rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(semester.second.last().name))
    }
    rule.onNodeWithTag("home_choose_courses").assertDoesNotExist()
  }

  @Test
  fun theNextSemesterIsChosenAndTheDepartmentStays() {
    val viewModel = bais()
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.userProgress.value.activePackageId == "department" }
    fun choose(what: String) {
      rule.onNodeWithTag("home_plus").performClick()
      rule.waitForIdle()
      rule.onNodeWithTag(what).performClick()
      rule.waitForIdle()
    }
    choose("plus_semester")
    rule.waitFor(10_000) { rule.onAllNodesWithTag("semester_save").fetchSemanticsNodes().isNotEmpty() }
    rule.onNodeWithTag("order_semester_2").performClick()
    rule.onNodeWithTag("semester_save").performClick()
    rule.waitForIdle()
    rule.onNodeWithTag("semester_save").assertDoesNotExist()
    assertEquals(listOf("Year 2", 2), listOf(viewModel.academicYear.value, viewModel.academicSemester.value))
    assertTrue(viewModel.academicDepartment.value.endsWith("(BAIS)"))
    choose("plus_courses")
    assertTrue(viewModel.showFreeTrialPaywall.value)
    assertEquals("department", viewModel.paywallPackageIdForUpgrade.value)
  }

  @Test
  fun aChosenDepartmentCannotBeChanged() {
    val viewModel = viewModel("exit_exam")
    val page = androidx.compose.runtime.mutableStateOf("choose")
    rule.setContent { MyApplicationTheme { when (page.value) {
      "choose" -> com.example.ui.screens.DepartmentSelectionScreen(viewModel)
      "home" -> DashboardScreen(viewModel)
      else -> FreeTrialPaywallDialog(page.value, viewModel) {}
    } } }
    rule.onNodeWithTag("department_Economics").performClick()
    rule.waitForIdle()
    assertEquals("it asks first", "", viewModel.academicDepartment.value)
    rule.onNodeWithTag("department_save").performClick()
    rule.waitForIdle()
    assertEquals("Economics", viewModel.academicDepartment.value)
    page.value = "home"
    rule.waitFor(10_000) { rule.onAllNodesWithTag("exit_courses").fetchSemanticsNodes().isNotEmpty() }
    rule.onNodeWithText("Change department").assertDoesNotExist()
    // Its courses are not called units
    assertEquals(0, rule.onAllNodes(hasText("Unit", substring = true)).fetchSemanticsNodes().size)
    rule.onNodeWithTag("subject_card_economics").assertDoesNotExist()
    for (id in listOf("exit_exam", "department")) {
      page.value = id
      rule.waitForIdle()
      rule.onNodeWithTag("order_department").assertDoesNotExist()
      rule.onNodeWithTag("order_own_department").assertTextEquals("Economics")
    }
  }

  @Test
  fun aCourseThatIsNotInTheListCanBeRequested() {
    val asked = mutableListOf<com.example.ui.api.CourseRequest>()
    var isOnline = false
    com.example.ui.api.TinatApiClient.testService = object : com.example.ui.api.TinatApiService {
      override suspend fun activatePurchase(request: com.example.ui.api.ActivateRequest) = error("not asked")
      override suspend fun getEntitlement(authHeader: String) = error("not asked")
      override suspend fun getPrice(productId: String) = error("not asked")
      override suspend fun requestCourse(request: com.example.ui.api.CourseRequest): Response<com.example.ui.api.CourseRequestResponse> {
        if (!isOnline) throw java.io.IOException("no internet")
        asked += request
        return Response.success(com.example.ui.api.CourseRequestResponse(true))
      }
    }
    val viewModel = viewModel("department")
    rule.setContent { MyApplicationTheme { FreeTrialPaywallDialog("department", viewModel) {} } }
    tap("order_department")
    rule.onNodeWithText("Economics").performClick()
    tap("order_year_4")
    tap("order_semester_2")
    rule.onNodeWithTag("order_choose_courses").performClick()
    rule.waitForIdle()
    rule.onNodeWithTag("course_search").performTextInput("Tax law")
    rule.waitForIdle()
    rule.onNodeWithTag("courses_empty", useUnmergedTree = true).assertExists()
    tap("course_request")
    // What was chosen before is filled in; only the university is still missing
    rule.onNodeWithTag("request_department").assertTextContains("Economics")
    rule.onNodeWithTag("request_course").assertTextContains("Tax law")
    rule.onNodeWithTag("request_year_4").assertIsSelected()
    rule.onNodeWithTag("request_send").assertIsNotEnabled()
    rule.onNodeWithTag("request_university").performScrollTo().performTextInput("Hawassa University")
    tap("request_semester_1")
    rule.onNodeWithTag("request_code").performScrollTo().performTextInput("LAWS 3042")
    rule.onNodeWithTag("request_send").assertIsEnabled().performClick()
    rule.waitFor(5_000) { viewModel.courseRequest.value == StudyViewModel.CourseRequestState.Failed }
    rule.waitForIdle()
    rule.onNodeWithTag("request_problem").assertExists()
    rule.onNodeWithTag("request_university").assertTextContains("Hawassa University")
    isOnline = true
    rule.onNodeWithTag("request_send").performClick()
    rule.waitFor(5_000) { viewModel.courseRequest.value == StudyViewModel.CourseRequestState.Sent }
    rule.waitForIdle()
    assertEquals(listOf(com.example.ui.api.CourseRequest("Economics", "Hawassa University", "4", "1", "Tax law", "LAWS 3042")), asked)
    rule.onNodeWithTag("request_sent").assertTextContains("Tax law", substring = true)
    rule.onNodeWithTag("request_done").performClick()
    rule.waitForIdle()
    // The next one starts empty again
    tap("course_request")
    rule.onNodeWithTag("request_send").assertIsNotEnabled()
  }

  @Test
  fun anOrderTheBotDoesNotKnowAsksForNoMoney() {
    var answer = kotlinx.coroutines.CompletableDeferred<Response<PriceResponse>>()
    com.example.ui.api.TinatApiClient.testService = object : com.example.ui.api.TinatApiService {
      override suspend fun activatePurchase(request: com.example.ui.api.ActivateRequest) = error("not asked")
      override suspend fun getEntitlement(authHeader: String) = error("not asked")
      override suspend fun getPrice(productId: String) = answer.await()
      override suspend fun requestCourse(request: com.example.ui.api.CourseRequest) = error("not asked")
    }
    val viewModel = bais()
    viewModel.placeOrder(ProductCatalog.coursesProduct("bais", listOf("bais_y2_s1_mgmt", "bais_y2_s1_is"))!!)
    rule.setContent { MyApplicationTheme { SleekPaymentVerificationScreen(viewModel) {} } }
    // Nobody is told where to pay before the bot answered
    rule.onNodeWithText("Checking your order").assertExists()
    rule.onNodeWithTag("copy_cbe_account_button").assertDoesNotExist()
    answer.completeExceptionally(java.io.IOException("no internet"))
    rule.waitFor(5_000) { viewModel.orderCheck.value == StudyViewModel.OrderCheck.NoAnswer }
    rule.waitForIdle()
    rule.onNodeWithTag("copy_cbe_account_button").assertDoesNotExist()
    answer = kotlinx.coroutines.CompletableDeferred()
    rule.onNodeWithTag("order_check_again").performClick()
    answer.complete(Response.error(400, """{"success":false,"error":"INVALID_PRODUCT_ID"}""".toResponseBody()))
    rule.waitFor(5_000) { viewModel.orderCheck.value == StudyViewModel.OrderCheck.Refused }
    rule.waitForIdle()
    rule.onNodeWithTag("copy_cbe_account_button").assertDoesNotExist()
    rule.onNodeWithTag("activation_code_field").assertDoesNotExist()
    rule.onNodeWithText("Please do not send money", substring = true).assertExists()
    // Known to the bot: its price and the accounts
    answer = kotlinx.coroutines.CompletableDeferred(Response.success(PriceResponse(true, 180)))
    viewModel.checkOrderAgain()
    rule.waitFor(5_000) { viewModel.orderCheck.value == StudyViewModel.OrderCheck.Fine }
    rule.waitForIdle()
    rule.onNodeWithTag("payment_total").assertTextEquals("180 ETB")
    rule.onNodeWithTag("copy_cbe_account_button").assertExists()
  }

  @Test
  fun remedialCostsAsMuchAsEueeAndOpensItsLessons() {
    val viewModel = viewModel("euee_natural")
    showDialog(viewModel, "remedial")
    tap("order_social")
    rule.onNodeWithTag("package_price").assertTextEquals("${ProductCatalog.get("euee_social")!!.amount} ETB")
    rule.onNodeWithTag("modal_upgrade_premium_button").assertExists()
    rule.onNodeWithTag("modal_confirm_button").assertExists()
    val remedial = allSubjects().filter { it.packageId.startsWith("remedial") }
    assertEquals(9, remedial.size)
    assertTrue(remedial.all { LessonFiles.read(app, it.id).questions.size >= 400 })
    runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).approvePayment("remedial_social") }
    rule.waitFor(10_000) { viewModel.userProgress.value.purchasedPackageId == "remedial_social" }
    assertEquals(emptyList<String>(), remedial.filter(viewModel::isSubjectLocked).map { it.id })
    assertTrue(viewModel.isSubjectLocked(allSubjects().first { it.id == "euee_soc_history" }))
  }

  @Test
  fun aBoughtCourseOpensOnlyThatCourse() {
    val viewModel = viewModel("department").apply { saveDepartmentSetup("Business Administration and Information Systems (BAIS)", "Year 2") }
    val id = "university_bais_course_bais_y2_s1_mgmt"
    runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).approvePayment(id) }
    rule.setContent { MyApplicationTheme { DashboardScreen(viewModel) } }
    rule.waitFor(10_000) { viewModel.userProgress.value.purchasedPackageId == id }
    rule.waitForIdle()
    val bais = com.example.data.departmentCurriculum("BAIS").flatMap { it.second }.flatMap { it.second }
    assertEquals(listOf("bais_y2_s1_mgmt"), bais.filter { !viewModel.isSubjectLocked(it) }.map { it.id })
    assertEquals("department", viewModel.userProgress.value.activePackageId)
    rule.onNodeWithTag("group_mine").assertExists()
    rule.onNodeWithTag("together_open").performClick()
    rule.waitForIdle()
    assertEquals("dept_bais", viewModel.activeSubject.value?.id)
    viewModel.showStudyOptionsModal.value = false
    // A course with lessons is among the cards as soon as it is bought
    rule.waitFor(10_000) { viewModel.subjectsAndCourses.value.map { it.id } == listOf("dept_bais", "bais_y2_s1_mgmt") }
    runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).approvePayment("university_bais_course_bais_y2_s1_stats") }
    rule.waitFor(10_000) { viewModel.subjectsAndCourses.value.map { it.id } == listOf("dept_bais", "bais_y2_s1_mgmt", "bais_y2_s1_stats") }
    // The shared lessons of the own department come along, those of the others do not
    val shared = allSubjects().filter { it.packageId == "department" && !viewModel.isSubjectLocked(it) }
    assertEquals(listOf("dept_bais"), shared.map { it.id })

    // The whole semester still opens the department as before
    runBlocking { StudyRepository(AppDatabase.getDatabase(app).educationDao(), app).approvePayment("university_bais_y2_sem1") }
    rule.waitFor(10_000) { org.robolectric.Shadows.shadowOf(android.os.Looper.getMainLooper()).idle(); "sem1" in viewModel.userProgress.value.purchasedPackageId }
    assertTrue(bais.none(viewModel::isSubjectLocked))
  }

  @Test
  fun aLanguageChangesWithOneTap() {
    val viewModel = viewModel("euee_natural")
    var isOpen = true
    rule.setContent { MyApplicationTheme { com.example.ui.screens.LanguageDialog(viewModel) { isOpen = false } } }
    rule.onNodeWithTag("language_am").performClick()
    rule.waitForIdle()
    assertEquals("am", viewModel.currentLanguage.value)
    assertEquals(false, isOpen)
  }

  @Test
  fun lessonsCannotBePhotographedButTheHomePageCan() {
    val viewModel = viewModel("euee_natural")
    var window: android.view.Window? = null
    rule.setContent {
      window = com.example.ui.components.findActivity(androidx.compose.ui.platform.LocalContext.current)?.window
      MyApplicationTheme { ContentPlayView(viewModel) }
    }
    fun isSecret(): Boolean { rule.waitForIdle(); return window!!.attributes.flags and android.view.WindowManager.LayoutParams.FLAG_SECURE != 0 }
    assertEquals(false, isSecret())
    viewModel.activeSubject.value = StudySubject("biology", "Biology", "biology", "euee_natural")
    for (page in listOf(viewModel.showNotesView, viewModel.showNotesTableOfContents, viewModel.showContentPlayView)) {
      page.value = true
      assertTrue(isSecret())
      page.value = false
      assertEquals(false, isSecret())
    }
  }

  @Test
  fun leavingAnExamWithAnswersAsksFirst() {
    val viewModel = viewModel("aau_uat")
    viewModel.activeSubject.value = StudySubject("uat_verbal", "Verbal Reasoning", "english", "aau_uat")
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    viewModel.startSubjectMode("exam")
    rule.waitFor(20_000) { viewModel.showContentPlayView.value && viewModel.activeQuestions.value.size > 100 }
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
    val book = com.example.ui.screens.OfficialTextbookRegistry.booksFor(com.example.data.StudySubject("x", "Biology", "", "euee_natural")).first { it.grade == "Grade 11" }
    viewModel.toggleSaveTextbookBookmark(book.fileName, 12)
    viewModel.showSavedMaterialPickerModal.value = true
    rule.setContent { MyApplicationTheme { ContentPlayView(viewModel) } }
    rule.waitFor(10_000) { viewModel.subjects.value.isNotEmpty() }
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
    val notes = sortNotesByUnit(
      listOf(note("c", "Grade 12", "Unit 1: DNA"), note("b", "Grade 9", "Unit 2: Cells"), note("a", "Grade 9", "Unit 1: Biology"))
    )
    assertEquals(listOf("a", "b", "c"), notes.map { it.id })
    assertEquals(listOf("Grade 9 1 Biology", "Grade 9 2 Cells", "Grade 12 1 DNA"), chaptersOf(notes).map { "${it.grade} ${it.number} ${it.title}" })
  }
}
