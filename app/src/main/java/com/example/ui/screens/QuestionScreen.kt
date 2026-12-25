package com.example.ui.screens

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
import androidx.compose.foundation.border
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
import com.example.ui.components.SwapIcon
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PauseCircle
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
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
    onExamSelect: () -> Unit
) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    PopupCard(onDismiss = onDismiss) {
        Row {
            Column(Modifier.weight(1f)) {
                Text(t("mode_title"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
                Text(subject.name.withoutCourseCode, style = MaterialTheme.typography.bodyLarge, color = mutedText)
            }
            IconAction(Icons.Default.Close, t("btn_cancel_back"), modifier = Modifier.offset(x = 12.dp, y = (-12).dp), tint = mutedText, onClick = onDismiss)
        }
        if (grades.isNotEmpty() || units.isNotEmpty()) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (grades.isNotEmpty()) Picker(t("pick_grade"), (grades + "All").map { if (it == "All") PickerOption(it, t("filter_all_grades"), t("filter_grades_short")) else PickerOption(it, it) }, if (grade in grades) grade else "All", "questions_grade", Modifier.weight(1f), onGrade)
            if (units.isNotEmpty()) Picker(t("pick_unit"), listOf(PickerOption("All", t("filter_all_units"), t("filter_units_short"))) + units.map { PickerOption(it, it, shortUnitName(it)) }, unit, "questions_unit", Modifier.weight(1f), onUnit)
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ModeCard(t("mode_practice"), t("mode_practice_desc"), Icons.Default.MenuBook, "practice_mode_select_button", onPracticeSelect)
            ModeCard(t("mode_exam"), t("mode_exam_desc"), Icons.Default.Timer, "exam_mode_select_button", onExamSelect)
        }
    }
}

@Composable
private fun ModeCard(title: String, text: String, icon: ImageVector, tag: String, onClick: () -> Unit) =
    ListRow(title, text, tag, onClick, side = 0.dp, start = { RowIcon(icon) })

@Composable
fun QuestionsArena(
    subject: StudySubject,
    question: ExamQuestion?,
    index: Int,
    totalQuestions: Int,
    correctSoFar: Int,
    mode: String,
    timerSeconds: Int,
    isTimerActive: Boolean,
    selectedAnswers: Map<String, String>,
    revealedAnswers: Set<String>,
    viewModel: StudyViewModel,
    onTimerToggle: () -> Unit,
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

    // Leaving a running exam throws the answers away, so it asks first
    var asksToLeave by rememberSaveable { mutableStateOf(false) }
    fun leave() { if (isExam && selectedAnswers.isNotEmpty()) asksToLeave = true else onExit() }
    BackHandler(onBack = ::leave)
    if (asksToLeave) DangerDialog(t("exam_leave_title"), t("exam_leave_note"), t("exam_leave"), t("exam_stay"), onDanger = { asksToLeave = false; onExit() }) { asksToLeave = false }

    Column(Modifier.fillMaxSize().studyPage()) {
        TopBar(
            title = subject.name.withoutCourseCode,
            subtitle = when {
                question == null -> null
                !isExam && correctSoFar > 0 -> personal(t("questions_correct"), name).replace("{done}", "$correctSoFar")
                else -> listOfNotNull(t(if (isExam) "mode_exam" else "mode_practice"), question.grade.takeIf { grades.isNotEmpty() }).joinToString(", ")
            },
            progress = if (totalQuestions > 0) (index + 1f) / totalQuestions else null,
            onBack = ::leave,
            crumbs = listOf(Crumb(packageCrumb(subject.packageId, ::t), ::leave)),
            backLabel = t("btn_back")
        ) {
            if (isExam) {
                TextButton(onClick = onTimerToggle, colors = ButtonDefaults.textButtonColors(contentColor = accentText)) {
                    SwapIcon(if (isTimerActive) Icons.Default.PauseCircle else Icons.Default.PlayCircle, t("timer_pause"), accentText)
                    Text(
                        "%d:%02d".format(timerSeconds / 60, timerSeconds % 60),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
            // Some subjects have hundreds of questions, so a student can stop at any time
            if (index < totalQuestions - 1 && selectedAnswers.isNotEmpty()) {
                TextButton(
                    onClick = onSubmit,
                    colors = ButtonDefaults.textButtonColors(contentColor = accentText),
                    modifier = Modifier.testTag("question_finish")
                ) { Text(t("btn_finish"), fontWeight = FontWeight.Bold) }
            }
            if (question != null) {
                val isSaved = question.id in savedQuestions
                IconAction(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, t(if (isSaved) "btn_unsave" else "btn_save")) { viewModel.toggleSaveQuestion(question.id) }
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
            LaunchedEffect(isRevealed) {
                if (isRevealed) {
                    withFrameNanos { } // wait until the explanation has its place
                    scroll.animateScrollTo(scroll.maxValue)
                }
            }
            Column(
                Modifier.fillMaxSize().verticalScroll(scroll).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    t("question_position").replace("{n}", "${index + 1}"),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = mutedText
                )
                Text(
                    question.questionText,
                    // A long text in big letters would push the answers off the screen
                    style = if (question.questionText.length > 180) MaterialTheme.typography.bodyLarge
                        else MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("A" to question.optionA, "B" to question.optionB, "C" to question.optionC, "D" to question.optionD)
                        .filter { it.second.isNotBlank() }
                        .forEach { (letter, text) ->
                            AnswerRow(
                                letter = letter,
                                text = text,
                                selected = chosen == letter,
                                result = if (isRevealed) letter.equals(question.correctOption, ignoreCase = true) else null
                            ) { if (!isRevealed) onSelectOption(question.id, letter) }
                        }
                }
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
                t(if (isLast) "btn_see_result" else if (chosen == null) "btn_skip" else "btn_next"),
                null, if (isLast) "submit_exam_button" else "question_next", Modifier.weight(1f)
            ) { if (isLast) onSubmit() else onNext() }
        }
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
    LaunchedEffect(result) {
        if (result != first && (right || wrong)) {
            move.animateTo(1f, tween(if (right) 120 else 60))
            if (wrong) move.animateTo(-1f, tween(90))
            move.animateTo(0f, spring(0.35f, 600f))
        }
    }
    val look = when {
        right -> ChoiceLooks.right
        wrong -> ChoiceLooks.wrong
        selected -> ChoiceLooks.picked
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
            Box(Modifier.size(32.dp).border(2.dp, if (right || wrong) look.ink else look.edge, LabelShape), contentAlignment = Alignment.Center) {
                Text(letter, fontWeight = FontWeight.Bold)
            }
            Text(text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        }
    }
}

/** Slides up over the buttons once the student has answered: a tick or a cross, and which answer it was. */
@Composable
private fun AnswerVerdict(isShown: Boolean, isRight: Boolean, text: String) {
    AnimatedVisibility(isShown, enter = expandVertically(spring(0.75f, 500f)) + fadeIn(tween(120)), exit = shrinkVertically(tween(120))) {
        val look = if (isRight) ChoiceLooks.right else ChoiceLooks.wrong
        Row(
            Modifier.fillMaxWidth().background(look.face).padding(16.dp).semantics { liveRegion = LiveRegionMode.Polite }.testTag("answer_verdict"),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(Modifier.size(32.dp).background(Color.White, CircleShape), contentAlignment = Alignment.Center) {
                Icon(if (isRight) Icons.Default.Check else Icons.Default.Close, contentDescription = null, tint = look.face, modifier = Modifier.size(24.dp))
            }
            Text(text, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = look.ink)
        }
    }
}

@Composable
fun ScoreResultModal(percent: Int, correct: Int, total: Int, name: String = "", currentLang: String = "en", onDismiss: () -> Unit) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    val shownPercent = remember { Animatable(0f) }
    LaunchedEffect(Unit) { shownPercent.animateTo(percent.toFloat(), tween(1100, easing = FastOutSlowInEasing)) }

    PopupCard(onDismiss = onDismiss, actions = { PrimaryButton(t("result_done"), null, "result_continue_button", Modifier.fillMaxWidth(), onClick = onDismiss) }) {
        // A success moment, so this one is centred
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(Modifier.size(128.dp), contentAlignment = Alignment.Center) {
                if (percent >= 60) CompletionParticleEffect(Modifier.matchParentSize())
                CircularProgressIndicator(
                    progress = { shownPercent.value / 100f },
                    modifier = Modifier.fillMaxSize(),
                    color = if (percent >= 50) EmeraldPrimary else Color(0xFFF59E0B),
                    trackColor = lineColor,
                    strokeWidth = 10.dp,
                    strokeCap = StrokeCap.Round
                )
                Text("${shownPercent.value.toInt()}%", style = MaterialTheme.typography.displayLarge)
            }
            Text(
                personal(t(if (percent >= 75) "score_great" else if (percent >= 50) "score_good" else "score_again"), name),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), textAlign = TextAlign.Center
            )
            Text(
                t("score_line").replace("{done}", "$correct").replace("{total}", "$total").replace("{points}", "${correct * 10}"),
                style = MaterialTheme.typography.bodyLarge, color = mutedText, textAlign = TextAlign.Center
            )
        }
    }
}
