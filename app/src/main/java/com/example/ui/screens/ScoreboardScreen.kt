package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.*
import com.example.ui.StudyDays
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/** The page for results that fits a package. The exit exam and the COC are one exam each, so they have none. */
enum class ScoreTool(val titleKey: String, val noteKey: String) {
    Scoreboard("scores_title", "scores_note"), Uat("uat_title", "uat_note"), Gpa("gpa_title", "gpa_note");

    companion object {
        fun of(packageId: String?): ScoreTool? = when (ProductCatalog.familyOf(packageId ?: "euee")) {
            "euee", "remedial" -> Scoreboard
            "uat" -> Uat
            "freshman", "university" -> Gpa
            else -> null
        }
    }
}

/** The subjects of the school leaving exam. Each counts 100, so all six are 600. */
fun esslceSubjects(isSocial: Boolean): List<String> =
    if (isSocial) listOf("English", "Mathematics", "Aptitude", "Geography", "History", "Economics")
    else listOf("English", "Mathematics", "Aptitude", "Physics", "Chemistry", "Biology")

const val UAT_MARK = "UAT"

@Composable
fun GradePlannerScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val progress by viewModel.userProgress.collectAsState()
    when (ScoreTool.of(progress.activePackageId)) {
        ScoreTool.Scoreboard -> ScoreboardScreen(viewModel, progress.activePackageId ?: "euee_natural", onBack)
        ScoreTool.Uat -> UatScreen(viewModel, progress.activePackageId.orEmpty(), onBack)
        else -> GpaScreen(viewModel, onBack)
    }
}

/** "5 Jan 2027" in the language of the student. */
@Composable
fun rememberDayName(lang: String): (Long) -> String {
    val format = remember(lang) { DateTimeFormatter.ofPattern("d MMM yyyy", Locale.forLanguageTag(lang)) }
    return { day -> LocalDate.ofEpochDay(day).format(format) }
}

@Composable
private fun ScoreboardScreen(viewModel: StudyViewModel, packageId: String, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val all by viewModel.modelExams.collectAsState()
    val results by viewModel.results.collectAsState()
    val packageSubjects by viewModel.subjectsAndCourses.collectAsState()
    val oldCourses by viewModel.gradeCourses.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)
    val dayName = rememberDayName(lang)

    val isRemedial = ProductCatalog.familyOf(packageId) == "remedial"
    val subjects = if (isRemedial) packageSubjects.map { it.name.withoutCourseCode }.distinct() else esslceSubjects(packageId.endsWith("social"))
    val family = if (isRemedial) "remedial" else "euee"
    val exams = all.filter { it.family == family }
    var edited by remember { mutableStateOf<ModelExam?>(null) }
    var adds by rememberSaveable { mutableStateOf(false) }
    var openCourse by rememberSaveable { mutableStateOf("") }

    val course = oldCourses.firstOrNull { it.id == openCourse }
    if (course != null) return CourseGradesPage(viewModel, course) { openCourse = "" }

    // What the app has seen itself: the exams done in Temhiro, by subject
    val own = remember(results) { results.filter { it.kind == "exam" }.groupBy { it.subject.withoutCourseCode } }

    Column(Modifier.fillMaxSize().studyPage().testTag("grades_screen")) {
        TopBar(t("scores_title"), onBack, t("btn_back"), subtitle = personal(t("scores_hint"), name))
        WaterList(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            val newest = exams.lastOrNull()
            if (newest == null) item { EmptyStudyPage(t("scores_empty"), Icons.Default.Grade) }
            else {
                item {
                    StudyCard(Modifier.testTag("scores_newest")) {
                        val outOf = newest.marks.size * 100
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            ResultRing(newest.total, 0, outOf - newest.total, "${newest.total}", 112.dp, style = MaterialTheme.typography.displayMedium, isNew = true)
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(t("scores_newest"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                                Text(t("scores_out_of").replace("{n}", "${newest.total}").replace("{total}", "$outOf"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                                Text(t("scores_average").replace("{n}", show(newest.average)), style = MaterialTheme.typography.bodyLarge)
                                TrendMark(trendOf(exams.map { it.average.toInt() }), ::t)
                            }
                        }
                    }
                }
                if (exams.size > 1) item {
                    StudyCard {
                        SectionHeading(t("scores_line"), Modifier.padding(bottom = 8.dp))
                        ResultLine(exams.takeLast(12).map { it.average.toFloat() }, t("scores_line"))
                    }
                }
                item {
                    StudyCard(Modifier.testTag("scores_subjects")) {
                        SectionHeading(t("scores_subjects"), Modifier.padding(bottom = 8.dp))
                        (subjects + exams.flatMap { it.marks.keys }).distinct().forEach { subject ->
                            val marks = exams.mapNotNull { it.marks[subject] }
                            if (marks.isNotEmpty()) SubjectScore(subject, marks, ::t)
                        }
                    }
                }
            }
            item { PrimaryButton(t("scores_add"), Icons.Default.Add, "scores_add", Modifier.fillMaxWidth(), isMain = true) { adds = true } }
            if (own.isNotEmpty()) item {
                StudyCard(Modifier.testTag("scores_own")) {
                    SectionHeading(t("scores_own"), Modifier.padding(bottom = 8.dp))
                    own.forEach { (subject, done) -> SubjectScore(subject, done.map { it.percent }, ::t) }
                }
            }
            if (exams.isNotEmpty()) item { SectionHeading(t("scores_all")) }
            items(exams.asReversed(), key = { it.id }) { exam -> ExamRow(exam, dayName(exam.day), ::t, { viewModel.deleteModelExam(exam) }) { edited = exam } }
            // Targets from before this page was a scoreboard are still the student's own
            if (oldCourses.isNotEmpty()) {
                item { SectionHeading(t("tab_target_grades")) }
                items(oldCourses, key = { it.id }) { old -> ListRow(old.courseName, null, "course_${old.courseName}", { openCourse = old.id }, side = 0.dp, start = { RowIcon(Icons.Default.Grade) }) }
            }
        }
    }
    if (adds || edited != null) MarksDialog(edited, family, subjects, t("scores_add"), lang, ::t, { adds = false; edited = null }) { viewModel.saveModelExam(it); adds = false; edited = null }
}

/** One subject: the newest result, the average of all, and where it goes. */
@Composable
private fun SubjectScore(subject: String, marks: List<Int>, t: (String) -> String) {
    Column(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(subject, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), modifier = Modifier.weight(1f))
            TrendMark(trendOf(marks), t)
            Text("${marks.last()}", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold).tabular)
        }
        LiquidBar(marks.last() / 100f, EmeraldPrimary, lineColor, Modifier.fillMaxWidth().height(8.dp))
        Text(t("scores_average").replace("{n}", show(marks.average())), style = MaterialTheme.typography.bodyMedium, color = mutedText)
    }
}

@Composable
private fun ExamRow(exam: ModelExam, day: String, t: (String) -> String, onDelete: () -> Unit, onOpen: () -> Unit) {
    GlassCard(Modifier.fillMaxWidth().testTag("scores_exam"), onClick = onOpen) {
        Row(Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(t("scores_out_of").replace("{n}", "${exam.total}").replace("{total}", "${exam.marks.size * 100}"), style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold))
                Text(day, style = MaterialTheme.typography.bodyMedium, color = mutedText)
            }
            Text("${show(exam.average)}%", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold).tabular, color = accentText)
            IconAction(Icons.Default.DeleteOutline, t("btn_delete"), tint = mutedText, onClick = onDelete)
        }
    }
}

/** The averages in order. The dots tell where an exam was, the line where it goes. */
@Composable
fun ResultLine(values: List<Float>, label: String) {
    val grid = lineColor
    Canvas(Modifier.fillMaxWidth().height(120.dp).clearAndSetSemantics { contentDescription = "$label: ${values.joinToString { "${it.toInt()}" }}" }) {
        val side = 8.dp.toPx()
        fun at(index: Int) = Offset(
            side + (size.width - 2 * side) * if (values.size > 1) index / (values.size - 1f) else 0.5f,
            side + (size.height - 2 * side) * (1 - values[index].coerceIn(0f, 100f) / 100f)
        )
        for (part in 0..2) {
            val y = side + (size.height - 2 * side) * part / 2
            drawLine(grid, Offset(0f, y), Offset(size.width, y), 1.dp.toPx())
        }
        val path = Path().apply { values.indices.forEach { if (it == 0) moveTo(at(0).x, at(0).y) else lineTo(at(it).x, at(it).y) } }
        drawPath(path, EmeraldPrimary, style = Stroke(3.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
        values.indices.forEach { drawCircle(EmeraldPrimary, 5.dp.toPx(), at(it)) }
    }
}

/** A subject is tapped, its mark is turned to on the wheel. Nothing has to be typed. */
@Composable
private fun MarksDialog(exam: ModelExam?, family: String, subjects: List<String>, title: String, lang: String, t: (String) -> String, onDismiss: () -> Unit, onSave: (ModelExam) -> Unit) {
    val marks = remember { mutableStateMapOf<String, Int>().apply { putAll(exam?.marks.orEmpty()) } }
    var subject by rememberSaveable { mutableStateOf("") }
    val today = StudyDays.today()
    var daysAgo by rememberSaveable { mutableIntStateOf(if (exam == null) 0 else (today - exam.day).toInt().coerceIn(0, 364)) }
    var choosesDay by rememberSaveable { mutableStateOf(false) }
    val dayName = rememberDayName(lang)
    FormDialog(title, t("score_save"), t("btn_cancel"), canSave = marks.isNotEmpty(), onDismiss = onDismiss, onSave = {
        val new = ModelExam(family = family, day = today - daysAgo, marks = marks.toMap())
        onSave(if (exam != null) new.copy(id = exam.id) else new)
    }) {
        Text(t("scores_pick"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
        MarkChips(subjects, marks, subject) { subject = it; marks.getOrPut(it) { 50 } } // the middle, so no end of the wheel is far away
        if (subject.isNotEmpty()) {
            MarkWheel(subject, marks[subject] ?: 50) { marks[subject] = it }
            QuietButton(t("scores_not_taken"), "mark_clear") { marks.remove(subject); subject = "" }
        }
        Text(
            t("scores_out_of").replace("{n}", "${marks.values.sum()}").replace("{total}", "${marks.size * 100}"),
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.testTag("marks_total")
        )
        OutlineButton(if (daysAgo == 0) t("day_today") else dayName(today - daysAgo), Icons.Default.CalendarMonth, "marks_day", Modifier.fillMaxWidth()) { choosesDay = !choosesDay }
        if (choosesDay) WheelPicker(remember(lang) { (0L..364L).map { dayName(today - it) } }, daysAgo, "marks_days") { daysAgo = it }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MarkChips(subjects: List<String>, marks: Map<String, Int>, chosen: String, onChoose: (String) -> Unit) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        subjects.forEach { s -> ChoiceChip(marks[s]?.let { "$s  $it" } ?: s, s == chosen, "mark_$s") { onChoose(s) } }
    }
}

private val hundred = (0..100).map { "$it" }

/** 0 to 100. */
@Composable
fun MarkWheel(label: String, value: Int, modifier: Modifier = Modifier, tag: String = "mark_wheel", most: Int = 100, onChange: (Int) -> Unit) {
    key(label, most) {
        Labelled(label, modifier) { WheelPicker(remember { hundred.take(most + 1) }, value.coerceIn(0, most), tag) { onChange(it) } }
    }
}

@Composable
private fun UatScreen(viewModel: StudyViewModel, packageId: String, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val all by viewModel.modelExams.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)
    val saved = all.lastOrNull { it.family == "uat" }
    val marks = remember(saved == null) { mutableStateMapOf<String, Int>().apply { putAll(saved?.marks.orEmpty()) } }
    var isSocial by rememberSaveable { mutableStateOf(saved?.marks?.containsKey("History") == true) }
    var subject by rememberSaveable { mutableStateOf("") }
    val subjects = esslceSubjects(isSocial)
    val esslce = subjects.sumOf { marks[it] ?: 0 }
    val uat = marks[UAT_MARK] ?: 0
    val total = uatTotal(esslce, uat)
    fun save() = viewModel.saveUat(ModelExam(id = "uat", family = "uat", day = StudyDays.today(), marks = marks.filterKeys { it in subjects || it == UAT_MARK }))

    Column(Modifier.fillMaxSize().studyPage().testTag("grades_screen")) {
        TopBar(t("uat_title"), onBack, t("btn_back"), subtitle = personal(t("uat_hint"), name))
        WaterList(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                StudyCard {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        ResultRing(total.toInt(), 0, 100 - total.toInt(), show(total), 120.dp, style = MaterialTheme.typography.displayMedium)
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(t("scores_out_of").replace("{n}", show(total)).replace("{total}", "100"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.testTag("uat_total"))
                            Text(t("uat_school").replace("{n}", "$esslce").replace("{half}", show(uatTotal(esslce, 0))), style = MaterialTheme.typography.bodyMedium)
                            Text(t("uat_test").replace("{n}", "$uat").replace("{half}", show(uatTotal(0, uat))), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            item {
                StudyCard {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        SectionHeading(t("uat_marks"))
                        ChipRow {
                            ChoiceChip(t("stream_natural").substringBefore(" ("), !isSocial, "uat_natural") { isSocial = false; subject = "" }
                            ChoiceChip(t("stream_social").substringBefore(" ("), isSocial, "uat_social") { isSocial = true; subject = "" }
                        }
                        Text(t("scores_pick"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                        MarkChips(subjects + UAT_MARK, marks, subject) { subject = it; marks.getOrPut(it) { 50 }; save() }
                        if (subject.isNotEmpty()) MarkWheel(subject, marks[subject] ?: 50) { marks[subject] = it; save() }
                    }
                }
            }
            item { Text(t(if (packageId == "aau_uat") "uat_rule" else "uat_rule_estimate"), style = MaterialTheme.typography.bodyMedium, color = mutedText) }
        }
    }
}
