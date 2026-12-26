package com.example.ui.screens

import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import com.example.ui.components.Labelled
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.StudyTask
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.tools.clockText
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.util.Locale

/** The student's own subjects, to choose from in every tool. */
@Composable
fun toolSubjects(viewModel: StudyViewModel): List<String> {
    val subjects by viewModel.subjects.collectAsState()
    return remember(subjects) { subjects.map { it.name.withoutCourseCode }.filter { it.isNotBlank() }.distinct() }
}

@Composable
fun SubjectChips(subjects: List<String>, selected: String, general: String, onSelect: (String) -> Unit) {
    ChipRow {
        ChoiceChip(general, selected.isEmpty(), "subject_general") { onSelect("") }
        subjects.forEach { name -> ChoiceChip(name, selected == name, "subject_$name") { onSelect(name) } }
    }
}

@Composable
fun StudyTimerScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    val tasks by viewModel.studyTasks.collectAsState()
    val weekMinutes by viewModel.weekMinutes.collectAsState()
    val goalHours by viewModel.weekGoalHours.collectAsState()
    val subjects = toolSubjects(viewModel)
    var showsTasks by rememberSaveable { mutableStateOf(false) }
    var addsTask by rememberSaveable { mutableStateOf(false) }
    fun t(key: String) = TranslationManager.get(key, lang)
    val request by viewModel.toolRequest.collectAsState()
    LaunchedEffect(request) {
        if (request == null) return@LaunchedEffect
        showsTasks = request != "timer"
        addsTask = request == "add_task"
        viewModel.toolRequest.value = null
    }

    Column(Modifier.fillMaxSize().studyPage().testTag("timer_screen")) {
        TopBar(
            title = t("tab_timer_tasks"),
            onBack = onBack,
            backLabel = t("btn_back"),
            subtitle = personal(t("timer_week"), name)
                .replace("{done}", String.format(Locale.US, "%.1f", weekMinutes / 60.0)).replace("{total}", "$goalHours"),
            progress = weekMinutes / (goalHours * 60f)
        )
        SlidingTabs(
            listOf(t("timer_title") to "tab_timer", "${t("tasks_title")} (${tasks.count { !it.isCompleted }})" to "tab_tasks"), if (showsTasks) 1 else 0, Modifier.padding(16.dp)
        ) { showsTasks = it == 1 }
        if (showsTasks) {
            TaskList(tasks, viewModel, ::t) { addsTask = true }
        } else {
            LazyColumn(contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                item { TimerCard(viewModel, subjects, ::t) }
                item {
                    StudyCard(Modifier.padding(horizontal = 16.dp)) {
                        ValueSlider(t("goal_title"), t("goal_hours").replace("{n}", "$goalHours"), goalHours.toFloat(), 1f..40f, steps = 38, tag = "goal_hours") { viewModel.setWeekGoal(Math.round(it)) }
                    }
                }
            }
        }
    }
    if (addsTask) AddTaskDialog(subjects, ::t, onDismiss = { addsTask = false }) { viewModel.addTask(it); addsTask = false }
}

@Composable
private fun TimerCard(viewModel: StudyViewModel, subjects: List<String>, t: (String) -> String) {
    val timer by viewModel.focusTimer.collectAsState()
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(timer) {
        now = System.currentTimeMillis()
        while (timer.isRunning) {
            delay(250)
            now = System.currentTimeMillis()
        }
    }
    val left = timer.leftAt(now)

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (!timer.isStarted) {
            ValueSlider(
                t("timer_length"), t("minutes_n").replace("{n}", "${timer.minutes}"), timer.minutes.toFloat(), 5f..90f, steps = 16, tag = "timer_length", modifier = Modifier.padding(horizontal = 16.dp)
            ) { viewModel.chooseTimer(Math.round(it / 5) * 5) }
            SubjectChips(subjects, timer.subject, t("subject_general")) { viewModel.chooseTimerSubject(it) }
        }
        StudyCard(Modifier.padding(horizontal = 16.dp)) {
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(Modifier.padding(top = 8.dp).size(210.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        progress = { left / (timer.minutes * 60_000f) },
                        modifier = Modifier.fillMaxSize(),
                        color = EmeraldPrimary,
                        trackColor = lineColor,
                        strokeWidth = 12.dp,
                        strokeCap = StrokeCap.Round,
                        gapSize = 0.dp
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(clockText(left), style = MaterialTheme.typography.displayLarge.tabular, modifier = Modifier.testTag("timer_clock"))
                        Text(
                            timer.subject.ifEmpty { t("subject_general") },
                            style = MaterialTheme.typography.bodyMedium, color = mutedText, textAlign = TextAlign.Center,
                            maxLines = 2, modifier = Modifier.widthIn(max = 150.dp)
                        )
                    }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (timer.isStarted) OutlineButton(t("timer_reset"), Icons.Default.Refresh, "timer_reset", Modifier.weight(1f)) { viewModel.resetTimerSession() }
                    if (timer.isRunning) PrimaryButton(t("timer_pause_btn"), Icons.Default.Pause, "timer_pause", Modifier.weight(1f)) { viewModel.pauseTimerSession() }
                    else PrimaryButton(t(if (timer.isStarted) "timer_resume" else "timer_start"), Icons.Default.PlayArrow, "timer_start", Modifier.weight(1f)) { viewModel.startTimerSession() }
                }
            }
        }
    }
}

@Composable
private fun TaskList(tasks: List<StudyTask>, viewModel: StudyViewModel, t: (String) -> String, onAdd: () -> Unit) {
    val today = LocalDate.now().toEpochDay()
    LazyColumn(contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (tasks.isNotEmpty()) item { PrimaryButton(t("task_add"), Icons.Default.Add, "task_add", Modifier.fillMaxWidth(), onClick = onAdd) }
        if (tasks.isEmpty()) item { EmptyStudyPage(t("tasks_empty"), Icons.Default.Checklist, action = t("task_add"), onAction = onAdd) }
        items(tasks, key = { it.id }) { task ->
            val days = task.dueDateEpochDay - today
            StudyCard(Modifier.animateItem()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = task.isCompleted,
                        onCheckedChange = { viewModel.toggleTaskCompletion(task.id, it) },
                        colors = CheckboxDefaults.colors(checkedColor = brandFill),
                        modifier = Modifier.semantics { contentDescription = task.title }.testTag("task_done_${task.title}")
                    )
                    Column(Modifier.weight(1f)) {
                        Text(
                            task.title,
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                            textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null
                        )
                        val due = when {
                            task.isCompleted -> t("task_done")
                            days < 0 -> t("due_late")
                            else -> dayText(days, t)
                        }
                        Text(
                            listOf(due, task.subject).filter { it.isNotBlank() }.joinToString(", "),
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (days < 0 && !task.isCompleted) MaterialTheme.colorScheme.error else mutedText
                        )
                    }
                    IconAction(Icons.Default.DeleteOutline, t("btn_delete"), tint = mutedText) { viewModel.deleteTask(task) }
                }
            }
        }
    }
}

fun dayText(days: Long, t: (String) -> String): String = when (days) {
    -1L -> t("day_yesterday")
    0L -> t("day_today")
    1L -> t("day_tomorrow")
    else -> t("day_in_n").replace("{n}", "$days")
}

@Composable
private fun AddTaskDialog(subjects: List<String>, t: (String) -> String, onDismiss: () -> Unit, onSave: (StudyTask) -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var subject by rememberSaveable { mutableStateOf("") }
    var days by rememberSaveable { mutableLongStateOf(1L) }
    FormDialog(
        title = t("task_add"), saveLabel = t("task_save"), cancelLabel = t("btn_cancel"), canSave = title.isNotBlank(), onDismiss = onDismiss,
        onSave = { onSave(StudyTask(title = title.trim(), subject = subject, dueDateEpochDay = LocalDate.now().toEpochDay() + days)) }
    ) {
        TextInput(title, { title = it }, t("task_what"), "task_title")
        Labelled(t("subject_label")) { SubjectChips(subjects, subject, t("subject_general")) { subject = it } }
        Labelled(t("task_when")) { ChipRow {
            listOf(0L, 1L, 3L, 7L, 14L).forEach { n -> ChoiceChip(dayText(n, t), days == n, "due_$n") { days = n } }
        } }
    }
}
