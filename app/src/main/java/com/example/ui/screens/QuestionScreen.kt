package com.example.ui.screens

import com.example.ui.components.ResultRing
import com.example.ui.components.RingFact
import com.example.ui.components.SectionHeading
import com.example.ui.components.waterButton
import com.example.ui.components.wrongColor
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.PlayArrow
import com.example.ui.components.bounces
import androidx.compose.animation.fadeOut
import com.example.ui.components.TakingTurns
import com.example.ui.components.closing
import com.example.ui.components.poured
import androidx.compose.foundation.interaction.MutableInteractionSource
import com.example.ui.components.water
import com.example.ui.components.WaterButton
import com.example.ui.Effects
import com.example.ui.Effect
import androidx.compose.ui.platform.LocalView
import androidx.compose.foundation.layout.defaultMinSize
import com.example.ui.components.PageTour
import com.example.ui.components.tourSpot
import com.example.ui.components.tourTries
import com.example.ui.components.TourPlay
import com.example.ui.components.focusRing
import com.example.ui.theme.tabular
import com.example.data.examSeconds
import com.example.ui.theme.dangerText
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.OutlinedFlag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.stateDescription
import com.example.data.shortUnitName
import com.example.ui.components.PickerOption
import com.example.ui.components.Picker
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.animation.fadeIn
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.expandVertically
import androidx.compose.animation.AnimatedVisibility
import com.example.ui.theme.LabelShape
import com.example.ui.theme.isDarkSurface
import com.example.ui.components.ChoiceLooks
import com.example.ui.components.ChoiceButton
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.animation.core.spring
import com.example.ui.components.RowIcon
import com.example.ui.components.ListRow
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.ui.components.DangerDialog
import com.example.ui.components.StepSlider
import com.example.ui.components.Crumb
import com.example.ui.components.Reveal
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.ui.components.IconAction
import com.example.ui.components.PopupCard
import com.example.ui.components.PrimaryButton
import com.example.ui.components.OutlineButton
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.withTimeoutOrNull
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.ExamQuestion
import com.example.data.StudySubject
import com.example.ui.components.studyPage
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.CompletionParticleEffect
import com.example.ui.components.EmptyStudyPage
import com.example.ui.components.TopBar
import com.example.ui.components.lineColor
import com.example.ui.components.personal
import com.example.ui.components.withoutCourseCode
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.accentText
import com.example.ui.theme.mutedText

/** Practice without a clock, or a timed exam. */
@Composable
fun PracticeExamModeSelectionModal(
    subject: StudySubject,
    currentLang: String,
    grades: List<String>,
    grade: String,
    onGrade: (String) -> Unit,
    units: List<String>,
    unit: String,
    onUnit: (String) -> Unit,
    onDismiss: () -> Unit,
    onPracticeSelect: () -> Unit,
    onExamSelect: () -> Unit,
    course: String? = null,
    stoppedAt: Int? = null,
    onContinue: () -> Unit = {},
    overlay: @Composable () -> Unit = {}
) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    PopupCard(onDismiss = onDismiss, overlay = overlay) {
        Row {
            Column(Modifier.weight(1f)) {
                Text(t("mode_title"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
                Text(course ?: subject.name.withoutCourseCode, style = MaterialTheme.typography.bodyLarge, color = mutedText)
            }
            IconAction(Icons.Default.Close, t("btn_cancel_back"), modifier = Modifier.offset(x = 12.dp, y = (-12).dp), tint = mutedText, onClick = closing(onDismiss))
        }
        if (grades.isNotEmpty() || units.isNotEmpty()) Row(Modifier.tourSpot("mode_choose"), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (grades.isNotEmpty()) Picker(t("pick_grade"), (grades + "All").map { if (it == "All") PickerOption(it, t("filter_all_grades"), t("filter_grades_short")) else PickerOption(it, levelName(it, ::t)) }, if (grade in grades) grade else "All", "questions_grade", Modifier.weight(1f), onGrade)
            if (units.isNotEmpty()) Picker(t("pick_unit"), listOf(PickerOption("All", t("filter_all_units"), t("filter_units_short"))) + units.map { PickerOption(it, it, shortUnitName(it)) }, unit, "questions_unit", Modifier.weight(1f), onUnit)
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (stoppedAt != null) ModeCard(t("mode_continue"), t("resume_questions_at").replace("{n}", "$stoppedAt"), Icons.Default.PlayArrow, "practice_continue", Modifier, onContinue)
            ModeCard(t("mode_practice"), t("mode_practice_desc"), Icons.Default.MenuBook, "practice_mode_select_button", Modifier.tourSpot("mode_practice"), onPracticeSelect)
            ModeCard(t("mode_exam"), t("mode_exam_desc"), Icons.Default.Timer, "exam_mode_select_button", Modifier.tourSpot("mode_exam"), onExamSelect)
        }
    }
}

@Composable
private fun ModeCard(title: String, text: String, icon: ImageVector, tag: String, modifier: Modifier, onClick: () -> Unit) =
    ListRow(title, text, tag, onClick, modifier, side = 0.dp, start = { RowIcon(icon) })

/** What the student agrees to before the clock starts, as on the first page of a real exam paper. */
@Composable
fun ExamStartPopup(subject: StudySubject, sizes: List<Int>, currentLang: String, onDismiss: () -> Unit, onStart: (Int) -> Unit) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    var chosen by rememberSaveable { mutableStateOf(0) }
    val size = chosen.takeIf { it in sizes } ?: sizes.firstOrNull { it >= 50 } ?: sizes.lastOrNull() ?: 0
    PopupCard(onDismiss = onDismiss, actions = {
        PrimaryButton(t("exam_start"), null, "exam_start", Modifier.fillMaxWidth(), enabled = size > 0) { onStart(size) }
        OutlineButton(t("btn_cancel_back"), null, "exam_start_back", Modifier.fillMaxWidth(), onClick = closing(onDismiss))
    }) {
        Column {
            Text(t("exam_start_title"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
            Text(subject.name.withoutCourseCode, style = MaterialTheme.typography.bodyLarge, color = mutedText)
        }
        if (sizes.size > 1) Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(t("exam_length"), style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
            TakingTurns { Row(Modifier.selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                sizes.forEach { option ->
                    ChoiceButton(option == size, "exam_size_$option", { chosen = option }, Modifier.weight(1f)) {
                        Box(Modifier.heightIn(min = 48.dp).fillMaxWidth(), contentAlignment = Alignment.Center) { Text("$option", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)) }
                    }
                }
            } }
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                t("exam_rule_time").replace("{n}", "$size").replace("{minutes}", "${examSeconds(size) / 60}"),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), modifier = Modifier.testTag("exam_rule_time")
            )
            if (subject.packageId == "exit_exam") Text(t("exit_exam_note").replace("{n}", "$size"), style = MaterialTheme.typography.bodyLarge, color = mutedText)
            for (rule in listOf("exam_rule_clock", "exam_rule_change", "exam_rule_blank")) Text(t(rule), style = MaterialTheme.typography.bodyLarge, color = mutedText)
        }
    }
}

/** Every question as a number: which ones have an answer, which ones to look at again. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExamOverview(questions: List<ExamQuestion>, current: Int, answers: Map<String, String>, flags: Set<String>, t: (String) -> String, onDismiss: () -> Unit, onOpen: (Int) -> Unit, onHandIn: () -> Unit) {
    PopupCard(onDismiss = onDismiss, actions = { PrimaryButton(t("exam_hand_in"), null, "exam_hand_in", Modifier.fillMaxWidth(), onClick = onHandIn) }) {
        Column {
            Text(t("exam_overview"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
            Text(t("exam_overview_note"), style = MaterialTheme.typography.bodyLarge, color = mutedText)
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            questions.forEachIndexed { index, question ->
                val isAnswered = question.id in answers
                val isFlagged = question.id in flags
                val source = remember { MutableInteractionSource() }
                val look = if (isAnswered) ChoiceLooks.picked else ChoiceLooks.idle
                val state = listOfNotNull(t(if (isAnswered) "exam_answered" else "exam_no_answer"), t("exam_flagged").takeIf { isFlagged }).joinToString(", ")
                Box(
                    Modifier.defaultMinSize(48.dp, 48.dp).focusRing(LabelShape)
                        .water(source, look.face, if (index == current) accentText else look.edge, LabelShape, if (index == current) 3.dp else 1.dp, look.ink)
                        .clickable(source, null, role = Role.Button) { onOpen(index) }.semantics { stateDescription = state }.testTag("exam_go_${index + 1}"),
                    contentAlignment = Alignment.Center
                ) {
                    Text("${index + 1}", color = look.ink, fontWeight = FontWeight.Bold, maxLines = 1, modifier = Modifier.padding(horizontal = 8.dp))
                    if (isFlagged) Icon(Icons.Default.Flag, contentDescription = null, tint = if (isAnswered != isDarkSurface) Color(0xFFFCA5A5) else Color(0xFF991B1B), modifier = Modifier.align(Alignment.TopEnd).padding(4.dp).size(16.dp))
                }
            }
        }
    }
}

@Composable
fun QuestionsArena(
    subject: StudySubject,
    question: ExamQuestion?,
    index: Int,
    totalQuestions: Int,
    correctSoFar: Int,
    mode: String,
    timerSeconds: Int,
    selectedAnswers: Map<String, String>,
    revealedAnswers: Set<String>,
    viewModel: StudyViewModel,
    onSelectOption: (String, String) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSubmit: () -> Unit,
    onExit: () -> Unit
) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val savedQuestions by viewModel.savedQuestionsSet.collectAsState()
    val grades by viewModel.questionGrades.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)

    val isExam = mode == "exam"
    val look = packageLook(subject.packageId)
    val chosen = selectedAnswers[question?.id]
    val flags by viewModel.examFlags.collectAsState()
    var tourStop by remember { mutableStateOf<String?>(null) }
    // The tour gives an answer for show; it does not count and is gone after the stop
    var triedAnswer by remember { mutableStateOf(false) }
    TourPlay(tourStop, "question_answer") {
        try {
            triedAnswer = true
            delay(2_400)
        } finally {
            triedAnswer = false
        }
    }
    var showsOverview by rememberSaveable { mutableStateOf(false) }
    var asksToHandIn by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(question?.id) { if (question != null && mode != "review") viewModel.questionShown(question) }

    fun handIn() {
        showsOverview = false
        if (viewModel.activeQuestions.value.all { it.id in selectedAnswers }) onSubmit() else asksToHandIn = true
    }
    val isOver by viewModel.showScoreResultModal.collectAsState()
    var asksToLeave by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(isOver) {
        if (isOver) { // the clock can run out while a popup is open, and it must not come back after the result
            showsOverview = false
            asksToHandIn = false
            asksToLeave = false
        }
    }
    if (showsOverview && !isOver) ExamOverview(viewModel.activeQuestions.collectAsState().value, index, selectedAnswers, flags, ::t, { showsOverview = false }, { showsOverview = false; viewModel.goToQuestion(it) }, ::handIn)
    if (asksToHandIn && !isOver) DangerDialog(
        t("exam_hand_in_title"), t("exam_hand_in_note").replace("{n}", "${totalQuestions - selectedAnswers.size}"), t("exam_hand_in"), t("exam_stay"),
        onDanger = { asksToHandIn = false; onSubmit() }
    ) { asksToHandIn = false }

    // Leaving a running exam throws the answers away, so it asks first
    fun leave() { if (isExam && question != null) asksToLeave = true else onExit() }
    BackHandler(onBack = ::leave)
    if (asksToLeave && !isOver) DangerDialog(t("exam_leave_title"), t("exam_leave_note"), t("exam_leave"), t("exam_stay"), onDanger = { asksToLeave = false; onExit() }) { asksToLeave = false }

    Column(Modifier.fillMaxSize().studyPage()) {
        TopBar(
            title = subject.name.withoutCourseCode,
            subtitle = when {
                question == null -> null
                mode == "practice" && correctSoFar > 0 -> personal(t("questions_correct"), name).replace("{done}", "$correctSoFar")
                else -> listOfNotNull(t(when (mode) { "exam" -> "mode_exam"; "review" -> "exam_review"; else -> "mode_practice" }), levelName(question.grade, ::t).takeIf { grades.isNotEmpty() }).joinToString(", ")
            },
            progress = if (totalQuestions > 0) (index + 1f) / totalQuestions else null,
            onBack = ::leave,
            crumbs = listOf(Crumb(packageCrumb(subject.packageId, ::t), ::leave)),
            backLabel = t("btn_back")
        ) {
            if (isExam && question != null) {
                val clock = if (timerSeconds >= 3600) "%d:%02d:%02d".format(timerSeconds / 3600, timerSeconds / 60 % 60, timerSeconds % 60) else "%d:%02d".format(timerSeconds / 60, timerSeconds % 60)
                Text(
                    clock, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold).tabular,
                    color = if (timerSeconds < 300) dangerText else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.tourSpot("exam_clock").padding(horizontal = 8.dp).testTag("exam_clock")
                )
                val isFlagged = (question.id in flags) != tourTries(tourStop, "exam_flag")
                IconAction(if (isFlagged) Icons.Default.Flag else Icons.Default.OutlinedFlag, t(if (isFlagged) "exam_unflag" else "exam_flag"), Modifier.tourSpot("exam_flag").testTag("exam_flag"), tint = if (isFlagged) dangerText else Color.Unspecified) { viewModel.toggleExamFlag(question.id) }
                IconAction(Icons.Default.GridView, t("exam_overview"), Modifier.tourSpot("exam_overview").testTag("exam_overview")) { showsOverview = true }
            }
            // Some subjects have hundreds of questions, so a student can stop at any time
            if (mode == "practice" && index < totalQuestions - 1 && selectedAnswers.isNotEmpty()) {
                WaterButton(onSubmit, Modifier.testTag("question_finish"), ink = accentText) { Text(t("btn_finish"), fontWeight = FontWeight.Bold) }
            }
            if (question != null && !isExam) {
                val isSaved = (question.id in savedQuestions) != tourTries(tourStop, "question_save")
                IconAction(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, t(if (isSaved) "btn_unsave" else "btn_save"), Modifier.tourSpot("question_save")) { viewModel.toggleSaveQuestion(question.id) }
            }
        }

        if (question == null) {
            EmptyStudyPage(t("questions_empty"), Icons.Default.Quiz, Modifier.weight(1f), t("browse_courses"), onExit)
            return@Column
        }

        StepSlider(index to question, { it.first }, Modifier.weight(1f)) { (index, question) ->
            val chosen = selectedAnswers[question.id]
            val isRevealed = !isExam && question.id in revealedAnswers
            val scroll = rememberScrollState()
            val wasRevealed = remember { isRevealed } // an old answer is read from the top
            LaunchedEffect(isRevealed) {
                // Follows the explanation while it opens
                if (isRevealed && !wasRevealed) withTimeoutOrNull(600L) { snapshotFlow { scroll.maxValue }.collectLatest { scroll.animateScrollTo(it) } }
            }
            Column(
                Modifier.fillMaxSize().bounces().verticalScroll(scroll).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    t("question_position").replace("{n}", "${index + 1}"),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = mutedText
                )
                Text(
                    question.shownText,
                    // A long text in big letters would push the answers off the screen
                    style = if (question.shownText.length > 180) MaterialTheme.typography.bodyLarge
                        else MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                TakingTurns { Column(Modifier.tourSpot("question_answer").selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("A" to question.optionA, "B" to question.optionB, "C" to question.optionC, "D" to question.optionD)
                        .filter { it.second.isNotBlank() }
                        .forEach { (letter, text) ->
                            val isRight = letter.equals(question.correctOption, ignoreCase = true)
                            val isTried = triedAnswer && chosen == null
                            AnswerRow(
                                letter = letter,
                                text = text,
                                selected = chosen == letter || (isTried && isRight),
                                result = if (isRevealed || isTried) isRight else null
                            ) { if (!isRevealed) onSelectOption(question.id, letter) }
                        }
                } }
                // Opens like a blind, from the top down
                Reveal(isRevealed) {
                    Column(Modifier.padding(top = 16.dp)) {
                        if (question.explanation.isNotBlank()) {
                            Text(
                                question.explanation,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        val answer = selectedAnswers[question.id]
        val isRight = answer.equals(question.correctOption, ignoreCase = true)
        AnswerVerdict(
            !isExam && question.id in revealedAnswers, isRight,
            if (isRight) personal(t("answer_right"), name) else t("answer_is").replace("{answer}", question.correctOption)
        )
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (index > 0) {
                OutlineButton(t("btn_previous"), null, "question_previous", Modifier.weight(1f), onClick = onPrevious)
            }
            val isLast = index == totalQuestions - 1
            PrimaryButton(
                t(when {
                    isLast && isExam -> "exam_hand_in"
                    isLast && mode == "review" -> "result_done"
                    isLast -> "btn_see_result"
                    chosen == null && mode != "review" -> "btn_skip"
                    else -> "btn_next"
                }),
                null, if (isLast) "submit_exam_button" else "question_next", Modifier.weight(1f).tourSpot("question_next")
            ) { if (!isLast) onNext() else if (isExam) handIn() else if (mode == "review") onExit() else onSubmit() }
        }
    }
    if (question != null) when (mode) {
        "practice" -> PageTour(viewModel, "practice", listOf("question_answer", "question_save", "question_next")) { tourStop = it }
        "exam" -> PageTour(viewModel, "exam", listOf("exam_clock", "exam_flag", "exam_overview"), onEnd = viewModel::restartExamClock) { tourStop = it }
    }
}

/** [result] is null until the student has answered, then says if this option is the right one. */
@Composable
private fun AnswerRow(letter: String, text: String, selected: Boolean, result: Boolean?, onClick: () -> Unit) {
    val right = result == true
    val wrong = result == false && selected
    // Right answers hop, wrong ones shake. Not when an old answer is opened again.
    val first = remember { result }
    val move = remember { Animatable(0f) }
    val view = LocalView.current
    LaunchedEffect(result) {
        if (result != first && (right || wrong)) {
            // Only the answer the student gave: the right one lights up beside a wrong one, without a sound
            if (selected) Effects.play(view, if (right) Effect.Right else Effect.Wrong)
            move.animateTo(1f, tween(if (right) 120 else 60))
            if (wrong) move.animateTo(-1f, tween(90))
            move.animateTo(0f, spring(0.35f, 600f))
        }
    }
    val look = when {
        right -> ChoiceLooks.right
        wrong -> ChoiceLooks.wrong
        selected -> ChoiceLooks.marked
        else -> ChoiceLooks.idle
    }
    ChoiceButton(
        selected, "answer_$letter", onClick, look = look,
        modifier = Modifier.fillMaxWidth().graphicsLayer {
            if (wrong) translationX = move.value * 8.dp.toPx() else (1f + move.value * 0.05f).let { scaleX = it; scaleY = it }
        }
    ) {
        Row(
            Modifier.heightIn(min = 60.dp).padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(letter, fontWeight = FontWeight.Bold, color = if (selected || right || wrong) look.ink else mutedText)
            Text(text, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = if (selected || right) FontWeight.Bold else FontWeight.Medium), modifier = Modifier.weight(1f))
            if (selected || right || wrong) Icon(if (wrong) Icons.Default.Close else Icons.Default.Check, contentDescription = null, modifier = Modifier.size(24.dp))
        }
    }
}

/** Slides up over the buttons once the student has answered: a tick or a cross, and which answer it was. */
@Composable
internal fun AnswerVerdict(isShown: Boolean, isRight: Boolean, text: String) {
    // While it closes, the page is already at the next question, and its answer must stay a secret
    var shown by remember { mutableStateOf(isRight to text) }
    if (isShown) shown = isRight to text
    val (wasRight, words) = shown
    AnimatedVisibility(isShown, enter = expandVertically(spring(0.75f, 500f)) + fadeIn(tween(60)), exit = shrinkVertically(tween(200)) + fadeOut(tween(200))) {
        val look = if (wasRight) ChoiceLooks.right else ChoiceLooks.wrong
        Row(
            // The room around it is for the waves
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).then(poured(look.face, 24.dp, look.wash)).padding(horizontal = 16.dp, vertical = 12.dp)
                .semantics { liveRegion = LiveRegionMode.Polite }.testTag("answer_verdict"),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(if (wasRight) Icons.Default.Check else Icons.Default.Close, contentDescription = null, tint = look.ink, modifier = Modifier.size(28.dp))
            Text(words, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = look.ink)
        }
    }
}

/** [answers] has true for a right answer, false for a wrong one and null for a question that was left open. A tap on one opens it. */
@Composable
fun ScoreResultModal(
    percent: Int, correct: Int, total: Int, name: String = "", currentLang: String = "en", isTimeUp: Boolean = false, open: Int = 0, answers: List<Boolean?> = emptyList(),
    onReview: ((Int) -> Unit)? = null, onDismiss: () -> Unit
) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    val view = LocalView.current
    LaunchedEffect(Unit) {
        delay(1100)
        Effects.play(view, if (percent >= 80) Effect.Unlock else if (percent >= 50) Effect.Done else Effect.Tap)
    }

    PopupCard(onDismiss = onDismiss, actions = {
        PrimaryButton(t("result_done"), null, "result_continue_button", Modifier.fillMaxWidth(), onClick = closing(onDismiss))
        if (onReview != null && total > 0) OutlineButton(t("exam_review_open"), null, "result_review", Modifier.fillMaxWidth()) { onReview(0) }
    }) {
        // A success moment, so this one is centred
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            if (isTimeUp) Text(t("exam_time_up"), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), textAlign = TextAlign.Center)
            Box(contentAlignment = Alignment.Center) {
                if (percent >= 60) CompletionParticleEffect(Modifier.matchParentSize())
                ResultRing(correct, total - correct - open, open, "$percent%", 148.dp, line = 14.dp, isNew = true)
            }
            Text(
                personal(t(if (percent >= 75) "score_great" else if (percent >= 50) "score_good" else "score_again"), name),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), textAlign = TextAlign.Center
            )
            Text(
                t("score_line").replace("{done}", "$correct").replace("{total}", "$total").replace("{points}", "${correct * 10}"),
                style = MaterialTheme.typography.bodyLarge, color = mutedText, textAlign = TextAlign.Center
            )
            Row(Modifier.fillMaxWidth().testTag("result_facts")) {
                RingFact(EmeraldPrimary, "$correct", t("result_right"), Modifier.weight(1f))
                RingFact(wrongColor, "${total - correct - open}", t("result_wrong"), Modifier.weight(1f))
                if (open > 0) RingFact(lineColor, "$open", t("result_open"), Modifier.weight(1f))
            }
        }
        if (answers.isNotEmpty() && onReview != null) AnswerGrid(answers, t("result_sheet"), ::t, onReview)
    }
}

/** The answer sheet: every question as a number with a tick or a cross. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AnswerGrid(answers: List<Boolean?>, title: String, t: (String) -> String, onOpen: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionHeading(title)
        FlowRow(Modifier.testTag("answer_sheet"), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            answers.forEachIndexed { index, isRight ->
                val color = when (isRight) { true -> accentText; false -> dangerText; null -> mutedText }
                val state = t(when (isRight) { true -> "result_right"; false -> "result_wrong"; null -> "result_open" })
                Column(
                    Modifier.size(48.dp).waterButton(edge = color, shape = LabelShape) { onOpen(index) }.semantics { stateDescription = state }.testTag("sheet_${index + 1}"),
                    horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center
                ) {
                    Text("${index + 1}", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), maxLines = 1)
                    Icon(when (isRight) { true -> Icons.Default.Check; false -> Icons.Default.Close; null -> Icons.Default.Remove }, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}
