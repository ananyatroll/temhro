package com.example.ui.screens

import com.example.ui.theme.CardShape
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.accentText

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

    Column(Modifier.fillMaxSize()) {
        TopBar(t("dept_select_title"), progress.activePackageId ?: "department", ::goBack, t("btn_back"))
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { SearchBar(search, { search = it }, t("search_departments"), t("search_departments_example"), t("btn_clear_search"), "department_search") }
            if (shown.isEmpty()) item { EmptyStudyPage(t("department_not_found"), Icons.Default.SearchOff, action = t("btn_clear_search")) { search = "" } }
            shown.forEach { (faculty, departments) ->
                item(key = faculty) { Box(Modifier.animateItem().padding(top = 16.dp)) { GoldBadge(t(faculty)) } }
                items(departments, key = { it }) { department ->
                    Surface(
                        onClick = { viewModel.saveDepartmentSetup(department, year.ifBlank { "Year 2" }) },
                        shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.animateItem().fillMaxWidth().focusRing(CardShape).testTag("department_$department")
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            CourseIcon(department, size = 48.dp)
                            Text(
                                department, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f)
                            )
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = accentText)
                        }
                    }
                }
            }
        }
    }
}
