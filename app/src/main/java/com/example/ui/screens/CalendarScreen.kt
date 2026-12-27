package com.example.ui.screens

import com.example.ui.theme.onBrand
import com.example.ui.theme.isDarkSurface
import androidx.compose.foundation.interaction.MutableInteractionSource
import com.example.ui.components.glassFill
import com.example.ui.components.water
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import com.example.ui.components.Labelled
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.StudentCalendarEvent
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.tools.planner.PlannedDay
import com.example.ui.tools.planner.WeeklyPlannerEngine
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale
import java.util.UUID

private const val EXAM = "Exam"
private const val ASSIGNMENT = "Assignment"
private const val STUDY = "Study Session"

private fun kindOf(event: StudentCalendarEvent) = when {
    WeeklyPlannerEngine.isExam(event.eventType) -> EXAM
    event.eventType == STUDY -> STUDY
    else -> ASSIGNMENT
}

private fun kindLabel(kind: String, t: (String) -> String) = t(when (kind) { EXAM -> "event_exam"; STUDY -> "event_study"; else -> "event_assignment" })

@Composable
private fun kindColor(kind: String): Color = when (kind) {
    EXAM -> Color(0xFFEF4444)
    ASSIGNMENT -> GoldAccent
    else -> EmeraldPrimary
}

@Composable
fun AcademicCalendarScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    val events by viewModel.calendarEvents.collectAsState()
    val subjects = toolSubjects(viewModel)
    val today = LocalDate.now()
    var chosenDay by rememberSaveable { mutableLongStateOf(today.toEpochDay()) }
    var monthStart by rememberSaveable { mutableLongStateOf(YearMonth.from(today).atDay(1).toEpochDay()) }
    var plansWeek by rememberSaveable { mutableStateOf(false) }
    var addsEvent by rememberSaveable { mutableStateOf(false) }
    fun t(key: String) = TranslationManager.get(key, lang)

    BackHandler(enabled = plansWeek) { plansWeek = false }

    val locale = Locale(lang)
    val dayFormat = remember(lang) { DateTimeFormatter.ofPattern("EEE d MMM", locale) }
    val nextExam = events.filter { kindOf(it) == EXAM && it.dateEpochDay >= today.toEpochDay() }.minByOrNull { it.dateEpochDay }

    Column(Modifier.fillMaxSize().studyPage().testTag("calendar_screen")) {
        TopBar(
            title = t(if (plansWeek) "plan_title" else "tab_calendar_plan"),
            onBack = { if (plansWeek) plansWeek = false else onBack() },
            backLabel = t("btn_back"),
            subtitle = if (nextExam == null) personal(t("calendar_no_exam"), name)
                else personal(t("calendar_next_exam"), name).replace("{exam}", nextExam.title).replace("{day}", dayText(nextExam.dateEpochDay - today.toEpochDay(), ::t).replaceFirstChar { it.lowercase() })
        )
        if (plansWeek) {
            WeekPlan(subjects, events, dayFormat, ::t, onBrowse = onBack) { plan -> viewModel.saveWeekPlan(plan); viewModel.successMessage.value = "plan_saved"; plansWeek = false }
        } else {
            val dayEvents = events.filter { it.dateEpochDay == chosenDay }.sortedBy { it.timeString }
            val coming = events.filter { it.dateEpochDay > maxOf(chosenDay, today.toEpochDay() - 1) && kindOf(it) != STUDY }.take(5)
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    MonthCard(YearMonth.from(LocalDate.ofEpochDay(monthStart)), chosenDay, events, locale, ::t, onMonth = { monthStart = it.atDay(1).toEpochDay() }) { chosenDay = it }
                }
                item {
                    val add = @Composable { modifier: Modifier -> PrimaryButton(t("event_add"), Icons.Default.Add, "event_add", modifier) { addsEvent = true } }
                    val plan = @Composable { modifier: Modifier -> OutlineButton(t("plan_title"), Icons.Default.DateRange, "plan_week", modifier) { plansWeek = true } }
                    // Side by side the words are cut off on a small phone or with big letters
                    if (LocalConfiguration.current.screenWidthDp / LocalDensity.current.fontScale < 350f) Column(Modifier.padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        add(Modifier.fillMaxWidth())
                        plan(Modifier.fillMaxWidth())
                    } else Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        add(Modifier.weight(1f))
                        plan(Modifier.weight(1f))
                    }
                }
                item { SectionHeading(dayName(LocalDate.ofEpochDay(chosenDay), dayFormat, ::t), Modifier.padding(top = 16.dp)) }
                if (dayEvents.isEmpty()) item { Text(t("calendar_empty_day"), color = mutedText, style = MaterialTheme.typography.bodyLarge) }
                items(dayEvents, key = { it.id }) { event -> EventCard(event, if (kindOf(event) == STUDY) event.timeString else "", ::t, Modifier.animateItem()) { viewModel.deleteCalendarEvent(event) } }
                if (coming.isNotEmpty()) {
                    item { SectionHeading(t("calendar_coming"), Modifier.padding(top = 16.dp)) }
                    items(coming, key = { "coming_${it.id}" }) { event ->
                        EventCard(event, dayText(event.dateEpochDay - today.toEpochDay(), ::t), ::t, Modifier.animateItem()) { viewModel.deleteCalendarEvent(event) }
                    }
                }
            }
        }
    }
    if (addsEvent) {
        AddEventDialog(dayName(LocalDate.ofEpochDay(chosenDay), dayFormat, ::t), subjects, ::t, onDismiss = { addsEvent = false }) { title, subject, kind ->
            viewModel.addCalendarEvent(StudentCalendarEvent(title = title, subject = subject, eventType = kind, dateEpochDay = chosenDay))
            addsEvent = false
        }
    }
}

private fun dayName(day: LocalDate, format: DateTimeFormatter, t: (String) -> String): String = when (day.toEpochDay() - LocalDate.now().toEpochDay()) {
    0L -> t("day_today")
    1L -> t("day_tomorrow")
    else -> day.format(format).replaceFirstChar { it.uppercase() }
}

@Composable
private fun MonthCard(
    month: YearMonth, chosenDay: Long, events: List<StudentCalendarEvent>, locale: Locale, t: (String) -> String,
    onMonth: (YearMonth) -> Unit, onDay: (Long) -> Unit
) {
    val today = LocalDate.now().toEpochDay()
    val kindsByDay = remember(events) { events.groupBy { it.dateEpochDay }.mapValues { (_, list) -> list.map(::kindOf).distinct() } }
    StudyCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconAction(Icons.AutoMirrored.Filled.KeyboardArrowLeft, t("btn_previous"), modifier = Modifier.testTag("month_before")) { onMonth(month.minusMonths(1)) }
            Text(
                month.format(DateTimeFormatter.ofPattern("LLLL yyyy", locale)).replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), textAlign = TextAlign.Center, modifier = Modifier.weight(1f)
            )
            IconAction(Icons.AutoMirrored.Filled.KeyboardArrowRight, t("btn_next"), modifier = Modifier.testTag("month_after")) { onMonth(month.plusMonths(1)) }
        }
        Row {
            DayOfWeek.entries.forEach {
                Text(
                    it.getDisplayName(TextStyle.SHORT, locale).take(3), style = MaterialTheme.typography.labelMedium, color = mutedText,
                    textAlign = TextAlign.Center, maxLines = 1, modifier = Modifier.weight(1f)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        val dayName = remember(locale) { DateTimeFormatter.ofPattern("EEEE d MMMM", locale) }
        val before = month.atDay(1).dayOfWeek.value - 1
        val mark = brandFill
        TakingTurns { Column { for (week in 0 until (before + month.lengthOfMonth() + 6) / 7) {
            Row {
                for (column in 0 until 7) {
                    val number = week * 7 + column - before + 1
                    if (number !in 1..month.lengthOfMonth()) {
                        Spacer(Modifier.weight(1f))
                        continue
                    }
                    val day = month.atDay(number).toEpochDay()
                    val chosen = day == chosenDay
                    val own = if (day == today) EmeraldPrimary.copy(alpha = 0.22f) else glassFill(isDarkSurface).copy(alpha = 0.3f)
                    val source = remember { MutableInteractionSource() }
                    val fill = rememberFill(if (chosen) ChoiceLook(mark, mark, onBrand) else ChoiceLook(own, own, MaterialTheme.colorScheme.onSurface), source)
                    val spoken = (listOf(dayName.format(month.atDay(number))) + kindsByDay[day].orEmpty().map { kindLabel(it, t) }).joinToString(", ")
                    Column(
                        Modifier.weight(1f).height(48.dp).padding(1.dp)
                            .water(source, own, ink = if (chosen) onBrand else MaterialTheme.colorScheme.onSurface, light = if (chosen) 0.2f else 0.5f, rim = 0.4f) { body ->
                                with(fill) { each { drawPath(body, it.face) } }
                            }
                            .selectable(chosen, source, null) { onDay(day) }.semantics { contentDescription = spoken }.testTag("day_$number").wordsOn(fill),
                        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "$number", modifier = Modifier.clearAndSetSemantics { }, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = if (chosen || day == today) FontWeight.Bold else FontWeight.Normal),
                            color = if (chosen) Color.White else MaterialTheme.colorScheme.onSurface
                        )
                        Row(Modifier.height(6.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            kindsByDay[day]?.forEach { kind -> Box(Modifier.size(5.dp).clip(CircleShape).background(if (chosen) Color.White else kindColor(kind))) }
                        }
                    }
                }
            }
        } } }
    }
}

@Composable
private fun EventCard(event: StudentCalendarEvent, whenText: String, t: (String) -> String, modifier: Modifier, onDelete: () -> Unit) {
    val kind = kindOf(event)
    StudyCard(modifier) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(Modifier.size(8.dp).clip(CircleShape).background(kindColor(kind)))
            Column(Modifier.weight(1f)) {
                Text(event.title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold))
                Text(
                    listOf(kindLabel(kind, t), event.subject.takeIf { it != "General" && it !in event.title }.orEmpty(), whenText).filter { it.isNotBlank() }.joinToString(", "),
                    style = MaterialTheme.typography.bodyMedium, color = mutedText
                )
            }
            IconAction(Icons.Default.DeleteOutline, t("btn_delete"), tint = mutedText, onClick = onDelete)
        }
    }
}

@Composable
private fun AddEventDialog(day: String, subjects: List<String>, t: (String) -> String, onDismiss: () -> Unit, onSave: (String, String, String) -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var subject by rememberSaveable { mutableStateOf("") }
    var kind by rememberSaveable { mutableStateOf(EXAM) }
    FormDialog(
        title = t("event_add"), saveLabel = t("event_save"), cancelLabel = t("btn_cancel"), canSave = title.isNotBlank(), onDismiss = onDismiss,
        onSave = { onSave(title.trim(), subject, kind) }
    ) {
        Text(day, color = mutedText)
        ChipRow { listOf(EXAM, ASSIGNMENT, STUDY).forEach { k -> ChoiceChip(kindLabel(k, t), kind == k, "kind_$k") { kind = k } } }
        TextInput(title, { title = it }, t("event_what"), "event_title", example = t("event_example"))
        Labelled(t("subject_label")) { SubjectChips(subjects, subject, t("subject_general")) { subject = it } }
    }
}

private val startHours = (5..21).toList()

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WeekPlan(
    subjects: List<String>, events: List<StudentCalendarEvent>, dayFormat: DateTimeFormatter, t: (String) -> String,
    onBrowse: () -> Unit, onSave: (List<StudentCalendarEvent>) -> Unit
) {
    if (subjects.isEmpty()) return EmptyStudyPage(t("plan_no_subjects"), Icons.Default.DateRange, action = t("browse_courses"), onAction = onBrowse)
    var chosen by rememberSaveable(subjects) { mutableStateOf(subjects.take(4)) }
    var weak by rememberSaveable(subjects) { mutableStateOf(emptyList<String>()) }
    var showsWeak by rememberSaveable { mutableStateOf(false) }
    var hours by rememberSaveable { mutableIntStateOf(2) }
    var startHour by rememberSaveable { mutableIntStateOf(19) }
    val days: List<PlannedDay> = remember(chosen, weak, hours, startHour, events) {
        WeeklyPlannerEngine.plan(subjects.filter { it in chosen }, weak.toSet(), hours * 60, LocalTime.of(startHour, 0), events, LocalDate.now())
    }
    val time = remember { DateTimeFormatter.ofPattern("HH:mm", Locale.US) }
    fun activity(block: com.example.ui.tools.planner.StudyBlock) = t("activity_${block.activity}")

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.testTag("week_plan")) {
        item {
            StudyCard {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    ValueSlider(t("plan_hours"), t("hours_n").replace("{n}", "$hours"), hours.toFloat(), 1f..4f, steps = 2, tag = "plan_hours") { hours = Math.round(it) }
                    Labelled(t("plan_when")) { WheelPicker(startHours.map { "%02d:00".format(Locale.US, it) }, startHours.indexOf(startHour).coerceAtLeast(0), "plan_start") { startHour = startHours[it] } }
                    Labelled(t("plan_subjects")) { FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        subjects.forEach { name ->
                            ChoiceChip(name, name in chosen, "plan_subject_$name") {
                                if (name !in chosen) chosen = chosen + name else if (chosen.size > 1) chosen = chosen - name
                            }
                        }
                    } }
                    FoldingQuestion(t("plan_weak"), showsWeak, t(if (showsWeak) "fold_open" else "fold_closed"), "plan_weak") { showsWeak = !showsWeak }
                    Reveal(showsWeak) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            subjects.filter { it in chosen }.forEach { name ->
                                ChoiceChip(name, name in weak, "plan_weak_$name") { weak = if (name in weak) weak - name else weak + name }
                            }
                        }
                    }
                }
            }
        }
        item {
            PrimaryButton(t("plan_save"), Icons.Default.CalendarMonth, "plan_save", Modifier.fillMaxWidth()) {
                onSave(days.flatMap { day ->
                    day.blocks.map { block ->
                        StudentCalendarEvent(
                            id = "plan_${UUID.randomUUID()}", title = "${block.subject}, ${activity(block)}", subject = block.subject,
                            eventType = STUDY, dateEpochDay = day.date.toEpochDay(), timeString = block.start.format(time)
                        )
                    }
                })
            }
        }
        items(days, key = { it.date.toEpochDay() }) { day ->
            StudyCard {
                SectionHeading(dayName(day.date, dayFormat, t))
                day.blocks.forEach { block ->
                    Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(block.start.format(time), style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = accentText)
                        Column(Modifier.weight(1f)) {
                            Text(block.subject, style = MaterialTheme.typography.bodyLarge)
                            Text("${activity(block)}, ${t("minutes_n").replace("{n}", "${block.minutes}")}", style = MaterialTheme.typography.bodyMedium, color = mutedText)
                        }
                    }
                }
            }
        }
    }
}
