package com.example

import android.app.Application
import android.content.Context
import android.os.Looper
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.StudyRepository
import com.example.data.StudySubject
import com.example.data.UserProgress
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("ተምህሮ / Temhiro", appName)
  }

  @Test
  fun testFreeTrialAccessRulesForAllPackages() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val viewModel = studyViewModel(app)

    // Freshman Natural: English 1 (semester 1) & Anthropology (semester 2) open, others locked
    val freshmanNatOpen1 = StudySubject("freshman_nat_english_1", "Communicative English I", "english", "freshman_natural")
    val freshmanNatOpen2 = StudySubject("freshman_nat_anthropology", "Anthropology", "anthropology", "freshman_natural")
    val freshmanNatLocked = StudySubject("freshman_nat_physics", "General Physics", "physics", "freshman_natural")
    assertFalse(viewModel.isSubjectLocked(freshmanNatOpen1))
    assertFalse(viewModel.isSubjectLocked(freshmanNatOpen2))
    assertTrue(viewModel.isSubjectLocked(freshmanNatLocked))

    // Freshman Social: English 1 (semester 1) & Geography (semester 2) open, others locked
    val freshmanSocOpen1 = StudySubject("freshman_soc_english_1", "Communicative English I", "english", "freshman_social")
    val freshmanSocOpen2 = StudySubject("freshman_soc_geography", "Geography", "geography", "freshman_social")
    val freshmanSocLocked = StudySubject("freshman_soc_economics", "Economics", "economics", "freshman_social")
    assertFalse(viewModel.isSubjectLocked(freshmanSocOpen1))
    assertFalse(viewModel.isSubjectLocked(freshmanSocOpen2))
    assertTrue(viewModel.isSubjectLocked(freshmanSocLocked))

    // EUEE Natural: Biology & English open, others locked
    val eueeNatOpen1 = StudySubject("biology", "Biology", "biology", "euee_natural")
    val eueeNatOpen2 = StudySubject("euee_nat_english", "English", "english", "euee_natural")
    val eueeNatLocked = StudySubject("euee_nat_physics", "Physics", "physics", "euee_natural")
    assertFalse(viewModel.isSubjectLocked(eueeNatOpen1))
    assertFalse(viewModel.isSubjectLocked(eueeNatOpen2))
    assertTrue(viewModel.isSubjectLocked(eueeNatLocked))

    // EUEE Social: English & Geography open, others locked
    val eueeSocOpen1 = StudySubject("euee_soc_english", "English", "english", "euee_social")
    val eueeSocOpen2 = StudySubject("euee_soc_geography", "Geography", "geography", "euee_social")
    val eueeSocLocked = StudySubject("euee_soc_economics", "Economics", "economics", "euee_social")
    assertFalse(viewModel.isSubjectLocked(eueeSocOpen1))
    assertFalse(viewModel.isSubjectLocked(eueeSocOpen2))
    assertTrue(viewModel.isSubjectLocked(eueeSocLocked))

    // AAU UAT: Verbal & Quantitative open, others locked
    val uatOpen1 = StudySubject("uat_verbal", "Verbal Reasoning", "verbal", "aau_uat")
    val uatOpen2 = StudySubject("uat_quantitative", "Quantitative Reasoning", "quantitative", "aau_uat")
    val uatLocked = StudySubject("uat_analytical", "Analytical Reasoning", "analytical", "aau_uat")
    assertFalse(viewModel.isSubjectLocked(uatOpen1))
    assertFalse(viewModel.isSubjectLocked(uatOpen2))
    assertTrue(viewModel.isSubjectLocked(uatLocked))

    // Department: Data Structures & Financial Accounting open, others locked
    val deptOpen1 = StudySubject("dept_data_structures", "Data Structures", "data", "department")
    val deptOpen2 = StudySubject("dept_fin_acc_1", "Financial Accounting I", "accounting", "department")
    val deptLocked = StudySubject("dept_database_systems", "Database Systems", "database", "department")
    assertFalse(viewModel.isSubjectLocked(deptOpen1))
    assertFalse(viewModel.isSubjectLocked(deptOpen2))
    assertTrue(viewModel.isSubjectLocked(deptLocked))

    // Exit Exam: CS & Mgmt open, others locked
    val exitOpen1 = StudySubject("exit_cs", "Computer Science", "cs", "exit_exam")
    val exitOpen2 = StudySubject("exit_management", "Management", "mgmt", "exit_exam")
    val exitLocked = StudySubject("exit_accounting", "Accounting & Finance", "accounting", "exit_exam")
    assertFalse(viewModel.isSubjectLocked(exitOpen1))
    assertFalse(viewModel.isSubjectLocked(exitOpen2))
    assertTrue(viewModel.isSubjectLocked(exitLocked))
  }

  @Test
  fun testEntitlementGrantAndIsolation() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val viewModel = studyViewModel(app)

    // Sem 2 physics subject is locked initially
    val freshmanNatSem2Physics = StudySubject("freshman_nat_physics", "General Physics", "physics", "freshman_natural")
    assertTrue(viewModel.isSubjectLocked(freshmanNatSem2Physics))
  }

  /** Buys [productId] the way activation does and returns the packages that are fully open afterwards. */
  private fun openAfterBuying(productId: String): Set<String> {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val viewModel = studyViewModel(app)
    val repository = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)
    runBlocking {
      repository.updateProgress(UserProgress())
      repository.approvePayment(packageId = productId)
    }
    // userProgress only updates while it is collected and the main looper runs.
    val collector = CoroutineScope(Dispatchers.Main).launch { viewModel.userProgress.collect {} }
    val deadline = System.currentTimeMillis() + 20_000
    while (viewModel.userProgress.value.purchasedPackageId != productId) {
      check(System.currentTimeMillis() < deadline) { "Purchase of $productId never arrived" }
      shadowOf(Looper.getMainLooper()).idle()
      Thread.sleep(20)
    }
    collector.cancel()
    // Subjects that are never part of the free trial
    return listOf(
      StudySubject("euee_nat_physics", "", "", "euee_natural"),
      StudySubject("uat_analytical", "", "", "aau_uat"),
      StudySubject("uat_tech_physics", "", "", "uat_aastu_astu"),
      StudySubject("dept_database_systems", "", "", "department"),
      StudySubject("exit_accounting", "", "", "exit_exam")
    ).filter { !viewModel.isSubjectLocked(it) }.map { it.packageId }.toSet()
  }

  @Test
  fun testBuyersGetWhatTheyPaidForAndNothingElse() {
    assertEquals(setOf("exit_exam"), openAfterBuying("exit-exam"))
    assertEquals(setOf("aau_uat", "uat_aastu_astu"), openAfterBuying("uat_all"))
    assertEquals(setOf("uat_aastu_astu"), openAfterBuying("uat_aastu_astu"))
    assertEquals(setOf("department"), openAfterBuying("university_economics_y3_sem2"))
    assertEquals(setOf("euee_natural"), openAfterBuying("euee-prep"))
    assertEquals(emptySet<String>(), openAfterBuying("freshman_natural_science_y1_sem1"))
  }
}
