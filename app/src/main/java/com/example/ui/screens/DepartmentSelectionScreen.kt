package com.example.ui.screens

import com.example.ui.components.studyPage
import com.example.ui.components.SectionHeading
import com.example.ui.components.ListRow
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ProductCatalog
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.mutedText

private val faculties = listOf(
    "faculty_business" to listOf(
        "Accounting and Finance", "Economics", "Management", "Marketing Management", "Logistics and Supply Chain Management (LSCM)",
        "Business Administration and Information Systems (BAIS)", "Public Administration and Development Management (PADM)",
        "Hotel Management (Hospitality)", "Tourism Management"
    ),
    "faculty_computing" to listOf("Computer Science", "Software Engineering", "Information Sciences"),
    "faculty_engineering" to listOf("Electrical Engineering", "Mechanical Engineering", "Agriculture and Plant Science", "Civil Engineering"),
    "faculty_social" to listOf("Psychology", "Political Science and International Relations (PSIR)", "Law",
        "Development Studies", "Education (Educational Planning and Management)", "English Language and Literature", "History and Heritage Management", "Journalism and Communication", "Philosophy", "Social Work", "Sociology"),
    "faculty_natural" to listOf("Biology", "Chemistry", "Geography and Environmental Studies", "Mathematics", "Statistics"),
    "faculty_health" to listOf("Nursing (BSc Comprehensive Nursing)", "Pharmacy (BPharm)", "Public Health")
)

/** Finds "Computer Science" for "computer  science", "comp sci" and "COMPUTERSCIENCE" too. */
fun matchesSearch(name: String, search: String): Boolean {
    val words = search.lowercase().split(Regex("[^\\p{L}\\p{N}]+")).filter { it.isNotEmpty() }
    val plain = name.lowercase()
    return words.all { it in plain } || words.joinToString("") in plain.filter { it.isLetterOrDigit() }
}

@Composable
fun DepartmentSelectionScreen(viewModel: StudyViewModel) {
    var search by rememberSaveable { mutableStateOf("") }
    val year by viewModel.academicYear.collectAsState()
    val lang by viewModel.currentLanguage.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)
    fun goBack() = viewModel.resetEnrollment()
    // The exit exam is for the whole department, so only its courses need a year and a semester
    val asksSemester = progress.activePackageId != "exit_exam"
    var chosen by rememberSaveable { mutableStateOf("") }
    BackHandler { goBack() }

    val shown = faculties.map { (faculty, departments) -> faculty to departments.filter { matchesSearch(it, search) } }.filter { it.second.isNotEmpty() }

    Column(Modifier.fillMaxSize().studyPage()) {
        TopBar(t("dept_select_title"), ::goBack, t("btn_back"))
        WaterList(Modifier.fillMaxSize(), contentPadding = PaddingValues(vertical = 8.dp)) {
            item { SearchBar(search, { search = it }, t("search_departments"), t("search_departments_example"), t("btn_clear_search"), "department_search", Modifier.padding(horizontal = 16.dp)) }
            if (shown.isEmpty()) item { EmptyStudyPage(t("department_not_found"), Icons.Default.SearchOff, action = t("btn_clear_search")) { search = "" } }
            shown.forEach { (faculty, departments) ->
                item(key = faculty) { SectionHeading(t(faculty), Modifier.animateItem().padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 4.dp)) }
                items(departments, key = { it }) { department ->
                    ListRow(
                        department, null, "department_$department", { chosen = department }, Modifier.animateItem(),
                        start = { CourseIcon(department, size = 48.dp) }
                    )
                }
            }
        }
    }
    if (chosen.isNotEmpty()) {
        if (asksSemester) SemesterDialog(chosen, viewModel, ::t, isFirst = true) { chosen = "" }
        else PopupCard({ chosen = "" }, actions = {
            PrimaryButton(t("btn_continue"), null, "department_save", Modifier.fillMaxWidth(), isMain = true) { viewModel.saveDepartmentSetup(chosen, year) }
            QuietButton(t("btn_back"), "department_back", Modifier.fillMaxWidth(), onClick = closing { chosen = "" })
        }) {
            Text(chosen, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
            Text(t("department_final"), style = MaterialTheme.typography.bodyLarge, color = mutedText)
        }
    }
}

@Composable
fun SemesterDialog(department: String, viewModel: StudyViewModel, t: (String) -> String, isFirst: Boolean = false, onDismiss: () -> Unit) {
    val saved = viewModel.academicYear.value
    var year by rememberSaveable { mutableIntStateOf(if (saved.any(Char::isDigit)) ProductCatalog.yearNumberFor(saved).coerceIn(1, 5) else 0) }
    var semester by rememberSaveable { mutableIntStateOf(if (year == 0) 0 else viewModel.academicSemester.value) }
    PopupCard(onDismiss, actions = {
        PrimaryButton(t("btn_continue"), null, "semester_save", Modifier.fillMaxWidth(), enabled = semester in ProductCatalog.semestersWithCourses(department, year), isMain = true) { viewModel.saveDepartmentSetup(department, "Year $year", semester); onDismiss() }
        QuietButton(t("btn_back"), "semester_back", Modifier.fillMaxWidth(), onClick = closing(onDismiss))
    }) {
        Text(department, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
        if (isFirst) Text(t("department_final"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
        YearAndSemester(department, year, semester, t) { newYear, newSemester -> year = newYear; semester = newSemester }
    }
}
