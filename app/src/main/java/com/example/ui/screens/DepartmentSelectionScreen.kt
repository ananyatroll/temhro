package com.example.ui.screens

import com.example.ui.components.studyPage
import com.example.ui.components.SectionHeading
import com.example.ui.components.ListRow
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*

private val faculties = listOf(
    "faculty_business" to listOf(
        "Accounting and Finance", "Economics", "Management", "Marketing Management", "Logistics and Supply Chain Management (LSCM)",
        "Business Administration and Information Systems (BAIS)", "Public Administration and Development Management (PADM)"
    ),
    "faculty_computing" to listOf("Computer Science", "Software Engineering", "Information Sciences"),
    "faculty_engineering" to listOf("Electrical Engineering", "Mechanical Engineering"),
    "faculty_social" to listOf("Psychology", "Political Science and International Relations (PSIR)", "Law")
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
    fun goBack() = viewModel.updateProgress(viewModel.userProgress.value.copy(activePackageId = null))
    BackHandler { goBack() }

    val shown = faculties.map { (faculty, departments) -> faculty to departments.filter { matchesSearch(it, search) } }.filter { it.second.isNotEmpty() }

    Column(Modifier.fillMaxSize().studyPage()) {
        TopBar(t("dept_select_title"), ::goBack, t("btn_back"))
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(vertical = 8.dp)) {
            item { SearchBar(search, { search = it }, t("search_departments"), t("search_departments_example"), t("btn_clear_search"), "department_search", Modifier.padding(horizontal = 16.dp)) }
            if (shown.isEmpty()) item { EmptyStudyPage(t("department_not_found"), Icons.Default.SearchOff, action = t("btn_clear_search")) { search = "" } }
            shown.forEach { (faculty, departments) ->
                item(key = faculty) { SectionHeading(t(faculty), Modifier.animateItem().padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 4.dp)) }
                items(departments, key = { it }) { department ->
                    ListRow(
                        department, null, "department_$department", { viewModel.saveDepartmentSetup(department, year.ifBlank { "Year 2" }) }, Modifier.animateItem(),
                        start = { CourseIcon(department, size = 48.dp) }
                    )
                }
            }
        }
    }
}
