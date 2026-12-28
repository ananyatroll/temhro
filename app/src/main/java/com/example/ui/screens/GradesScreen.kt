package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.ui.platform.LocalContext
import com.example.data.CourseTerm
import com.example.data.departmentCurriculum
import com.example.data.trendOf
import com.example.ui.tools.grades.GradeRecord
import com.example.ui.tools.grades.shareRecord
import com.example.ui.components.Labelled
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

internal fun show(value: Double): String = if (value % 1.0 == 0.0) "${value.toInt()}" else String.format(Locale.US, "%.1f", value)

/** Reads what a student types, also with a comma: "12,5". */
fun numberFrom(text: String): Double? = text.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() }

/** All courses from the first year to the last: a semester beside a semester, and the GPA of all of them. */
@Composable
internal fun GpaScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val courses by viewModel.gradeCourses.collectAsState()
    val assessments by viewModel.gradeAssessments.collectAsState()
    val terms by viewModel.courseTerms.collectAsState()
    var openCourse by rememberSaveable { mutableStateOf("") }
    var adds by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current
    fun t(key: String) = TranslationManager.get(key, lang)

    val course = courses.firstOrNull { it.id == openCourse }
    if (course != null) return CourseGradesPage(viewModel, course) { openCourse = "" }

    val record = GradeRecord.of(courses, assessments, terms)
    fun termName(term: CourseTerm) = if (term.year == 0) t("gpa_no_term") else "${t("year_n").replace("{n}", "${term.year}")}, ${t("plan_sem${term.semester.coerceIn(1, 2)}")}"

    Column(Modifier.fillMaxSize().studyPage().testTag("grades_screen")) {
        TopBar(t("gpa_title"), onBack, t("btn_back"), subtitle = personal(t("gpa_hint"), name))
        if (courses.isEmpty()) EmptyStudyPage(t("gpa_empty"), Icons.Default.Grade, action = t("course_add")) { adds = true }
        else WaterList(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                StudyCard {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        val gpa = record.gpa
                        ResultRing(((gpa ?: 0.0) * 100).toInt(), 0, 400 - ((gpa ?: 0.0) * 100).toInt(), gpa?.let(::twoPlaces) ?: "-", 120.dp, style = MaterialTheme.typography.displayMedium, isNew = true)
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(t("gpa_all"), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            Text(t("gpa_of_four").replace("{gpa}", gpa?.let(::twoPlaces) ?: "-"), style = MaterialTheme.typography.bodyLarge, modifier = Modifier.testTag("gpa_all"))
                            Text(t("gpa_credits").replace("{n}", "${record.credits}"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                            TrendMark(trendOf(record.terms.filter { it.term.year > 0 }.mapNotNull { term -> term.gpa?.let { (it * 25).toInt() } }), ::t)
                        }
                    }
                }
            }
            record.terms.forEach { term ->
                item(key = "term_${term.term.year}_${term.term.semester}") {
                    Row(Modifier.padding(top = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                        SectionHeading(termName(term.term), Modifier.weight(1f))
                        term.gpa?.let { Text(t("gpa_term").replace("{gpa}", twoPlaces(it)), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold).tabular, color = accentText) }
                    }
                }
                items(term.courses, key = { it.course.id }) { row ->
                    ListRow(
                        row.course.courseName, t("gpa_credits").replace("{n}", "${row.course.creditHours}") + if (row.letter != null && !row.isFinal) ", " + t("gpa_so_far") else "",
                        "course_${row.course.courseName}", { openCourse = row.course.id }, side = 0.dp, start = { RowIcon(Icons.Default.MenuBook) },
                        end = { Text(row.letter ?: "-", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = accentText) }
                    )
                }
            }
            item { PrimaryButton(t("course_add"), Icons.Default.Add, "course_add", Modifier.padding(top = 16.dp).fillMaxWidth(), isMain = true) { adds = true } }
            item { OutlineButton(t("gpa_export"), Icons.Default.Share, "gpa_export", Modifier.fillMaxWidth()) { shareRecord(context, record, name, ::termName, ::t) } }
        }
    }
    if (adds) AddCourseDialog(viewModel, courses.map { it.courseName }.toSet(), ::t, onDismiss = { adds = false }) { new, term ->
        viewModel.addGradeCourse(new)
        viewModel.setCourseTerm(new.id, term)
        adds = false
        openCourse = new.id
    }
}

private fun twoPlaces(value: Double) = String.format(Locale.US, "%.2f", value)

/** One course: what is done, what is still needed, and every result in it. */
@Composable
internal fun CourseGradesPage(viewModel: StudyViewModel, course: GradeCourse, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    val assessments by viewModel.gradeAssessments.collectAsState()
    val terms by viewModel.courseTerms.collectAsState()
    var addsScore by rememberSaveable { mutableStateOf(false) }
    var removes by rememberSaveable { mutableStateOf(false) }
    fun t(key: String) = TranslationManager.get(key, lang)
    val hasGpa = ScoreTool.of(progress.activePackageId) == ScoreTool.Gpa
    val term = terms[course.id] ?: CourseTerm()
    BackHandler(onBack = onBack)

    Column(Modifier.fillMaxSize().studyPage().testTag("course_grades")) {
        TopBar(course.courseName, onBack, t("btn_back"), subtitle = if (hasGpa) t("gpa_credits").replace("{n}", "${course.creditHours}") else null)
            val grades = GradeCalculator.analyze(course, assessments)
            WaterList(contentPadding = PaddingValues(vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                if (hasGpa) item {
                    StudyCard(Modifier.padding(horizontal = 16.dp)) {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            TermChoice(term.year, term.semester, ::t) { year, semester -> viewModel.setCourseTerm(course.id, term.copy(year = year, semester = semester)) }
                            Labelled(t("gpa_letter")) { ChipRow {
                                ChoiceChip(t("gpa_letter_none"), term.letter == null, "letter_none") { viewModel.setCourseTerm(course.id, term.copy(letter = null)) }
                                GradeCalculator.scale.forEach { (_, letter) -> ChoiceChip(letter, term.letter == letter, "letter_$letter") { viewModel.setCourseTerm(course.id, term.copy(letter = letter)) } }
                            } }
                        }
                    }
                }
                item {
                    StudyCard(Modifier.padding(horizontal = 16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            SectionHeading(t("course_results"), Modifier.weight(1f))
                            IconAction(Icons.Default.DeleteOutline, t("btn_delete"), modifier = Modifier.testTag("course_delete"), tint = mutedText) { removes = true }
                        }
                        Row(Modifier.padding(vertical = 8.dp)) {
                            Fact(t("grades_now"), grades.average?.let { "${show(it)}% (${GradeCalculator.letter(it)})" } ?: "-", Modifier.weight(1f))
                            Fact(t("grades_target"), "${show(course.targetGradePct)}% (${GradeCalculator.letter(course.targetGradePct)})", Modifier.weight(1f))
                        }
                        LiquidBar((grades.doneWeight / 100).toFloat(), EmeraldPrimary, lineColor, Modifier.fillMaxWidth().height(8.dp))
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

    if (addsScore) {
        AddScoreDialog(course, GradeCalculator.analyze(course, assessments).leftWeight, ::t, onDismiss = { addsScore = false }) { viewModel.addGradeAssessment(it); addsScore = false }
    }
    if (removes) {
        DangerDialog(
            t("course_delete_title").replace("{course}", course.courseName), t("course_delete_note"), t("btn_delete"), t("course_keep"), onDismiss = { removes = false },
            onDanger = { viewModel.deleteGradeCourse(course.id); removes = false; onBack() }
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

/** The year and the semester a course belongs to. Some studies take seven years. */
@Composable
private fun TermChoice(year: Int, semester: Int, t: (String) -> String, onChange: (Int, Int) -> Unit) {
    Labelled(t("gpa_when")) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ChipRow { (1..7).forEach { n -> ChoiceChip(t("year_n").replace("{n}", "$n"), year == n, "term_year_$n") { onChange(n, semester.coerceIn(1, 2)) } } }
            ChipRow { (1..2).forEach { n -> ChoiceChip(t("plan_sem$n"), semester == n, "term_sem_$n") { onChange(year.coerceAtLeast(1), n) } } }
        }
    }
}

@Composable
private fun AddCourseDialog(viewModel: StudyViewModel, taken: Set<String>, t: (String) -> String, onDismiss: () -> Unit, onSave: (GradeCourse, CourseTerm) -> Unit) {
    val packageId = viewModel.userProgress.collectAsState().value.activePackageId
    val department = viewModel.academicDepartment.collectAsState().value
    val isDepartment = packageId == "department"
    var name by rememberSaveable { mutableStateOf("") }
    var target by rememberSaveable { mutableStateOf(85.0) }
    var credits by rememberSaveable { mutableIntStateOf(3) }
    var year by rememberSaveable { mutableIntStateOf(if (isDepartment) ProductCatalog.yearNumberFor(viewModel.academicYear.value) else 1) }
    var semester by rememberSaveable { mutableIntStateOf(viewModel.academicSemester.value.coerceIn(1, 2)) }
    val freshman = toolSubjects(viewModel)
    // The courses the department has in this semester, so most names need no typing
    val subjects = if (!isDepartment) freshman else remember(department, year, semester) {
        departmentCurriculum(department).firstOrNull { it.first == "Year $year" }?.second.orEmpty()
            .filter { it.first.first == "Semester $semester" }.flatMap { it.second }.map { it.name.withoutCourseCode }.distinct()
    }
    val isTaken = taken.any { it.equals(name.trim(), ignoreCase = true) }
    FormDialog(
        t("course_add"), t("course_save"), t("btn_cancel"), canSave = name.isNotBlank() && !isTaken, onDismiss = onDismiss,
        onSave = { onSave(GradeCourse(courseName = name.trim(), creditHours = credits, targetGradePct = target), CourseTerm(year, semester)) }
    ) {
        TermChoice(year, semester, t) { newYear, newSemester -> year = newYear; semester = newSemester }
        if (subjects.isNotEmpty()) ChipRow { subjects.sortedBy { it in taken }.forEach { s -> ChoiceChip(s, name == s, "pick_$s", takenReason = if (s in taken) t("course_taken") else null) { name = s } } }
        TextInput(name, { name = it }, t("course_name"), "course_name", problem = if (isTaken) t("course_taken") else null)
        Labelled(t("course_credits")) { ChipRow { (1..8).forEach { n -> ChoiceChip("$n", credits == n, "credits_$n") { credits = n } } } }
        Labelled(t("grades_target")) { ChipRow {
            GradeCalculator.scale.filter { it.first >= 50 }.forEach { (pct, letter) ->
                ChoiceChip("$letter  ${pct.toInt()}%", target == pct, "target_$letter") { target = pct }
            }
        } }
    }
}

private val scoreKinds = listOf("final", "mid", "quiz", "assignment", "project", "lab", "presentation")

/** Only the name of something unusual is typed. The numbers are turned to on wheels. */
@Composable
private fun AddScoreDialog(course: GradeCourse, leftWeight: Double, t: (String) -> String, onDismiss: () -> Unit, onSave: (GradeAssessment) -> Unit) {
    var kind by rememberSaveable { mutableStateOf("") }
    var other by rememberSaveable { mutableStateOf("") }
    val most = leftWeight.toInt().coerceIn(1, 100)
    var weight by rememberSaveable { mutableIntStateOf(minOf(20, most)) }
    var outOf by rememberSaveable { mutableIntStateOf(weight) }
    var score by rememberSaveable { mutableIntStateOf((outOf * 3 + 3) / 4) }
    // A test that counts 20 mostly has 20 marks, until the student says something else
    var hasOwnMost by rememberSaveable { mutableStateOf(false) }
    val name = if (kind == "other") other.trim() else if (kind.isEmpty()) "" else t("score_kind_$kind")
    FormDialog(
        t("score_add"), t("score_save"), t("btn_cancel"), canSave = name.isNotBlank() && score <= outOf, onDismiss = onDismiss,
        onSave = { onSave(GradeAssessment(courseId = course.id, assessmentName = name, weightPercent = minOf(weight.toDouble(), leftWeight), score = score.toDouble(), maxScore = outOf.toDouble())) }
    ) {
        Labelled(t("score_name_label")) { ChipRow { (scoreKinds + "other").forEach { k -> ChoiceChip(t("score_kind_$k"), kind == k, "score_kind_$k") { kind = k } } } }
        if (kind == "other") TextInput(other, { other = it }, t("score_name_label"), "score_name", example = t("score_name"))
        Labelled(t("score_weight_label")) {
            WheelPicker(remember(most) { (1..most).map { "$it%" } }, weight - 1, "score_weight") { weight = it + 1; if (!hasOwnMost) { outOf = weight; score = minOf(score, outOf) } }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            MarkWheel(t("score_mine"), score, Modifier.weight(1f), "score_mine", most = outOf) { score = it }
            Labelled(t("score_out_of"), Modifier.weight(1f)) { key(if (hasOwnMost) 0 else weight) { // it follows the weight until it is turned
                WheelPicker(remember { (1..100).map { "$it" } }, outOf - 1, "score_out_of") { hasOwnMost = true; outOf = it + 1; score = minOf(score, outOf) }
            } }
        }
        Text(
            t("score_sum").replace("{n}", show(if (outOf > 0) score * weight.toDouble() / outOf else 0.0)).replace("{total}", "$weight"),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), modifier = Modifier.testTag("score_sum")
        )
    }
}
