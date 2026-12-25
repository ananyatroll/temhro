package com.example.ui.screens

import com.example.ui.components.Labelled
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.GradeAssessment
import com.example.data.GradeCourse
import com.example.data.ProductCatalog
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.tools.grades.GradeCalculator
import java.util.Locale

private fun show(value: Double): String = if (value % 1.0 == 0.0) "${value.toInt()}" else String.format(Locale.US, "%.1f", value)

/** Reads what a student types, also with a comma: "12,5". */
fun numberFrom(text: String): Double? = text.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() }

@Composable
fun GradePlannerScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    val courses by viewModel.gradeCourses.collectAsState()
    val assessments by viewModel.gradeAssessments.collectAsState()
    var chosenId by rememberSaveable { mutableStateOf("") }
    var addsCourse by rememberSaveable { mutableStateOf(false) }
    var addsScore by rememberSaveable { mutableStateOf(false) }
    var removes by rememberSaveable { mutableStateOf(false) }
    fun t(key: String) = TranslationManager.get(key, lang)

    // School subjects have no credit hours or GPA
    val isUniversity = ProductCatalog.familyOf(progress.activePackageId ?: "euee") in setOf("freshman", "university", "exit_exam")
    val course = courses.firstOrNull { it.id == chosenId } ?: courses.firstOrNull()
    val gpa = GradeCalculator.gpa(courses, assessments)

    Column(Modifier.fillMaxSize().studyPage().testTag("grades_screen")) {
        TopBar(
            title = t("tab_target_grades"),
            onBack = onBack,
            backLabel = t("btn_back"),
            subtitle = if (isUniversity && gpa != null) personal(t("grades_gpa"), name).replace("{gpa}", String.format(Locale.US, "%.2f", gpa))
                else personal(t("grades_hint"), name)
        )
        if (course == null) {
            EmptyStudyPage(t("grades_empty"), Icons.Default.Calculate, action = t("course_add")) { addsCourse = true }
        } else {
            val grades = GradeCalculator.analyze(course, assessments)
            LazyColumn(contentPadding = PaddingValues(vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                item {
                    ChipRow {
                        courses.forEach { c -> ChoiceChip(c.courseName, c.id == course.id, "course_${c.courseName}") { chosenId = c.id } }
                        ChoiceChip(t("course_add"), false, "course_add") { addsCourse = true }
                    }
                }
                item {
                    StudyCard(Modifier.padding(horizontal = 16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            SectionHeading(course.courseName, Modifier.weight(1f))
                            IconAction(Icons.Default.DeleteOutline, t("btn_delete"), modifier = Modifier.testTag("course_delete"), tint = mutedText) { removes = true }
                        }
                        Row(Modifier.padding(vertical = 8.dp)) {
                            Fact(t("grades_now"), grades.average?.let { "${show(it)}% (${GradeCalculator.letter(it)})" } ?: "-", Modifier.weight(1f))
                            Fact(t("grades_target"), "${show(course.targetGradePct)}% (${GradeCalculator.letter(course.targetGradePct)})", Modifier.weight(1f))
                        }
                        LinearProgressIndicator(
                            progress = { (grades.doneWeight / 100).toFloat().coerceIn(0f, 1f) },
                            color = EmeraldPrimary, trackColor = lineColor, strokeCap = StrokeCap.Round, drawStopIndicator = {},
                            modifier = Modifier.fillMaxWidth().height(8.dp)
                        )
                        Text(
                            t("grades_done").replace("{n}", show(grades.doneWeight)), style = MaterialTheme.typography.bodyMedium, color = mutedText,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        val needed = grades.needed
                        val advice = when {
                            needed == null -> t("grades_final").replace("{n}", show(grades.points)).replace("{letter}", GradeCalculator.letter(grades.points))
                            needed <= 0 -> t("grades_reached")
                            needed > 100 -> t("grades_too_far").replace("{n}", show(grades.finalWith(100.0)))
                            else -> t("grades_need").replace("{n}", show(needed)).replace("{left}", show(grades.leftWeight))
                        }
                        Text(
                            personal(advice, name), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = accentText,
                            modifier = Modifier.padding(top = 16.dp).testTag("grades_advice")
                        )
                    }
                }
                if (grades.leftWeight > 0) item {
                    var guess by rememberSaveable(course.id) { mutableFloatStateOf(75f) }
                    val result = grades.finalWith(guess.toDouble())
                    StudyCard(Modifier.padding(horizontal = 16.dp)) {
                        SectionHeading(t("grades_what_if"), Modifier.padding(bottom = 8.dp))
                        ValueSlider(t("grades_guess_label"), "${guess.toInt()}%", guess, 0f..100f, steps = 0, tag = "grades_slider") { guess = Math.round(it).toFloat() }
                        Text(
                            t("grades_result").replace("{n}", show(result)).replace("{letter}", GradeCalculator.letter(result)),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
                item {
                    PrimaryButton(t("score_add"), Icons.Default.Add, "score_add", Modifier.padding(horizontal = 16.dp).fillMaxWidth(), enabled = grades.leftWeight > 0) { addsScore = true }
                }
                items(assessments.filter { it.courseId == course.id }, key = { it.id }) { score ->
                    StudyCard(Modifier.animateItem().padding(horizontal = 16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(score.assessmentName, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold))
                                Text(t("score_weight").replace("{n}", show(score.weightPercent)), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                            }
                            Text("${show(score.score)} / ${show(score.maxScore)}", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold).tabular, textAlign = TextAlign.End, color = accentText)
                            IconAction(Icons.Default.DeleteOutline, t("btn_delete"), tint = mutedText) { viewModel.deleteGradeAssessment(score) }
                        }
                    }
                }
            }
        }
    }

    if (addsCourse) {
        AddCourseDialog(toolSubjects(viewModel), courses.map { it.courseName }.toSet(), isUniversity, ::t, onDismiss = { addsCourse = false }) {
            viewModel.addGradeCourse(it)
            chosenId = it.id
            addsCourse = false
        }
    }
    if (addsScore && course != null) {
        AddScoreDialog(course, GradeCalculator.analyze(course, assessments).leftWeight, ::t, onDismiss = { addsScore = false }) { viewModel.addGradeAssessment(it); addsScore = false }
    }
    if (removes && course != null) {
        DangerDialog(
            t("course_delete_title").replace("{course}", course.courseName), t("course_delete_note"), t("btn_delete"), t("course_keep"), onDismiss = { removes = false },
            onDanger = { viewModel.deleteGradeCourse(course.id); removes = false }
        )
    }
}

@Composable
private fun Fact(label: String, value: String, modifier: Modifier) {
    Column(modifier) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = mutedText)
        Text(value, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
    }
}

@Composable
private fun AddCourseDialog(subjects: List<String>, taken: Set<String>, isUniversity: Boolean, t: (String) -> String, onDismiss: () -> Unit, onSave: (GradeCourse) -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var target by rememberSaveable { mutableStateOf(85.0) }
    var credits by rememberSaveable { mutableIntStateOf(3) }
    val isTaken = taken.any { it.equals(name.trim(), ignoreCase = true) }
    FormDialog(
        t("course_add"), t("course_save"), t("btn_cancel"), canSave = name.isNotBlank() && !isTaken, onDismiss = onDismiss,
        onSave = { onSave(GradeCourse(courseName = name.trim(), creditHours = credits, targetGradePct = target)) }
    ) {
        if (subjects.isNotEmpty()) ChipRow { subjects.sortedBy { it in taken }.forEach { s -> ChoiceChip(s, name == s, "pick_$s", takenReason = if (s in taken) t("course_taken") else null) { name = s } } }
        TextInput(name, { name = it }, t("course_name"), "course_name", problem = if (isTaken) t("course_taken") else null)
        Labelled(t("grades_target")) { ChipRow {
            GradeCalculator.scale.filter { it.first >= 50 }.forEach { (pct, letter) ->
                ChoiceChip("$letter  ${pct.toInt()}%", target == pct, "target_$letter") { target = pct }
            }
        } }
        if (isUniversity) {
            Labelled(t("course_credits")) { ChipRow { (1..6).forEach { n -> ChoiceChip("$n", credits == n, "credits_$n") { credits = n } } } }
        }
    }
}

@Composable
private fun AddScoreDialog(course: GradeCourse, leftWeight: Double, t: (String) -> String, onDismiss: () -> Unit, onSave: (GradeAssessment) -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var score by rememberSaveable { mutableStateOf("") }
    var outOf by rememberSaveable { mutableStateOf("") }
    var weight by rememberSaveable { mutableStateOf("") }
    val scoreValue = numberFrom(score)
    val outOfValue = numberFrom(outOf)
    val weightValue = numberFrom(weight)
    val scoreFits = scoreValue != null && outOfValue != null && scoreValue >= 0 && outOfValue > 0 && scoreValue <= outOfValue
    val weightFits = weightValue != null && weightValue > 0 && weightValue <= leftWeight + 0.001
    FormDialog(
        t("score_add"), t("score_save"), t("btn_cancel"), canSave = name.isNotBlank() && scoreFits && weightFits, onDismiss = onDismiss,
        onSave = {
            onSave(GradeAssessment(courseId = course.id, assessmentName = name.trim(), weightPercent = weightValue!!, score = scoreValue!!, maxScore = outOfValue!!))
        }
    ) {
        TextInput(name, { name = it }, t("score_name_label"), "score_name", example = t("score_name"))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextInput(score, { score = it }, t("score_mine"), "score_mine", Modifier.weight(1f), number = true)
            TextInput(outOf, { outOf = it }, t("score_out_of"), "score_out_of", Modifier.weight(1f), number = true)
        }
        if (score.isNotBlank() && outOf.isNotBlank() && !scoreFits) Text(t("score_wrong"), color = MaterialTheme.colorScheme.error)
        val hint = t("score_weight_hint").replace("{n}", show(leftWeight))
        val isWrong = weight.isNotBlank() && !weightFits
        TextInput(weight, { weight = it }, t("score_weight_label"), "score_weight", number = true, problem = if (isWrong) hint else null)
        if (!isWrong) Text(hint, style = MaterialTheme.typography.bodyMedium, color = mutedText)
    }
}
