package com.example.ui.screens

import androidx.compose.foundation.layout.offset
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Psychology
import com.example.ui.components.ChoiceButton
import com.example.ui.components.LocalThemeWave
import com.example.ui.components.lineColor
import com.example.ui.components.TextInput
import com.example.ui.theme.onBrand
import com.example.ui.components.IconAction
import com.example.ui.components.LegalLinksFooter
import com.example.ui.components.PrimaryButton
import com.example.ui.components.OutlineButton
import com.example.ui.theme.ControlShape
import android.content.ActivityNotFoundException
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.example.R
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.theme.brandFill
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.accentText
import com.example.ui.theme.mutedText

private enum class WelcomeStep { Language, Name, ClassLevel, Goal, Theme, Telegram, Terms }

private const val TELEGRAM_CHANNEL = "@temhiroapp_official"

val languageOptions = listOf(
    "en" to "English",
    "am" to "አማርኛ (Amharic)",
    "om" to "Afaan Oromoo",
    "so" to "Soomaali (Somali)",
    "ti" to "ትግርኛ (Tigrigna)"
)

/** The goals of a class are about that class only. */
private class ClassOption(val value: String, val labelKey: String, val icon: ImageVector, val questionKey: String, val exampleKey: String, val goalKeys: List<String>)

// In the order students go through them
private val classOptions = listOf(
    ClassOption("Grade 12 (EUEE Prep)", "class_grade12", Icons.Default.School, "goal_ask_euee", "matric_target", listOf("goal_matric_500", "goal_euee_half", "goal_euee_university", "goal_euee_department")),
    ClassOption("UAT Exam Prep", "class_uat", Icons.Default.Psychology, "goal_ask_uat", "goal_uat_example", listOf("goal_uat_score", "goal_uat_aau", "goal_uat_tech", "goal_uat_department")),
    ClassOption("University Freshman", "class_freshman", Icons.Default.AccountBalance, "goal_ask_freshman", "goal_freshman_example", listOf("goal_freshman_4", "goal_freshman_35", "goal_freshman_department", "goal_freshman_pass")),
    ClassOption("COC Exam Prep", "class_coc", Icons.Default.MedicalServices, "goal_ask_coc", "goal_coc_example", listOf("goal_coc_score", "goal_coc_medicine", "goal_coc_law_eng", "goal_coc_first")),
    ClassOption("Department student", "class_department", Icons.Default.MenuBook, "goal_ask_department", "goal_department_example", listOf("goal_distinction", "goal_department_35", "goal_department_courses", "goal_department_project")),
    ClassOption("National Exit Exam Prep", "class_exit_exam", Icons.Default.WorkspacePremium, "goal_ask_exit", "goal_exit_example", listOf("goal_exit_exam", "goal_exit_80", "goal_exit_first", "goal_exit_job"))
)

/** The welcome pages: one question on each, with the answer kept when going back. */
@Composable
fun StudentOnboardingScreen(viewModel: StudyViewModel) {
    val currentLang by viewModel.currentLanguage.collectAsState()
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
    val wave = LocalThemeWave.current
    fun t(key: String): String = TranslationManager.get(key, currentLang)

    // Someone who comes back from the profile page has already joined and agreed
    val steps = rememberSaveable {
        if (viewModel.studentName.value.isBlank()) WelcomeStep.entries.map { it.name }
        else (WelcomeStep.entries - WelcomeStep.Telegram - WelcomeStep.Terms).map { it.name }
    }
    var stepIndex by rememberSaveable { mutableIntStateOf(0) }
    val step = WelcomeStep.valueOf(steps[stepIndex])

    var name by rememberSaveable { mutableStateOf(viewModel.studentName.value) }
    var classLevel by rememberSaveable {
        val saved = viewModel.studentClassLevel.value
        mutableStateOf(if (steps.size < WelcomeStep.entries.size && classOptions.any { it.value == saved }) saved else "")
    }
    var goal by rememberSaveable { mutableStateOf(TranslationManager.goalIn(viewModel.studentGoal.value, currentLang)) }
    var openedTelegram by rememberSaveable { mutableStateOf(false) }
    var agreed by rememberSaveable { mutableStateOf(false) }

    val canContinue = when (step) {
        WelcomeStep.Language, WelcomeStep.Theme -> true
        WelcomeStep.Name -> name.isNotBlank()
        WelcomeStep.ClassLevel -> classLevel.isNotEmpty()
        WelcomeStep.Goal -> goal.isNotBlank()
        WelcomeStep.Telegram -> openedTelegram
        WelcomeStep.Terms -> agreed
    }
    val isLast = stepIndex == steps.lastIndex
    val focusManager = LocalFocusManager.current

    fun goBack() {
        focusManager.clearFocus()
        stepIndex -= 1
    }

    fun goOn() {
        if (!canContinue) return
        focusManager.clearFocus()
        if (!isLast) {
            stepIndex += 1
        } else {
            viewModel.saveStudentProfile(
                name = name,
                email = viewModel.studentEmail.value,
                goal = goal,
                language = currentLang,
                isDark = isDarkTheme,
                classLevel = classLevel
            )
        }
    }

    val isVisitor = steps.size < WelcomeStep.entries.size
    BackHandler(enabled = stepIndex > 0 || isVisitor) { if (stepIndex > 0) goBack() else viewModel.leaveOnboarding() }

    Box(
        modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(modifier = Modifier.widthIn(max = 560.dp).fillMaxSize().padding(horizontal = 16.dp)) {
            WelcomeProgress(stepIndex, steps.size, t(if (stepIndex > 0) "btn_previous_question" else "btn_back"), if (stepIndex > 0) ::goBack else if (isVisitor) viewModel::leaveOnboarding else null)

            AnimatedContent(
                targetState = stepIndex,
                transitionSpec = {
                    val direction = if (targetState > initialState) 1 else -1
                    (slideInHorizontally(tween(200)) { direction * it / 4 } + fadeIn(tween(200))) togetherWith
                        (slideOutHorizontally(tween(160)) { -direction * it / 4 } + fadeOut(tween(160)))
                },
                label = "welcomeStep",
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) { shownIndex ->
                Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(vertical = 16.dp)) {
                    when (WelcomeStep.valueOf(steps[shownIndex])) {
                        WelcomeStep.Language -> LanguageStep(currentLang, ::t) { viewModel.setLanguage(it) }
                        WelcomeStep.Name -> NameStep(name, ::t, onChange = { name = it }, onDone = ::goOn)
                        WelcomeStep.ClassLevel -> ClassStep(classLevel, ::t) {
                            if (it != classLevel) goal = "" // the suggested goals depend on the class
                            classLevel = it
                        }
                        WelcomeStep.Goal -> GoalStep(classLevel, goal, ::t, onChange = { goal = it }, onDone = ::goOn)
                        WelcomeStep.Theme -> ThemeStep(isDarkTheme, ::t) { if (it != isDarkTheme) wave { viewModel.setDarkTheme(it) } }
                        WelcomeStep.Telegram -> TelegramStep(openedTelegram, ::t) { openedTelegram = true }
                        WelcomeStep.Terms -> TermsStep(agreed, currentLang, ::t) { agreed = it }
                    }
                }
            }

            PrimaryButton(t(if (isLast) "welcome_start" else "btn_continue"), null, "onboarding_continue", Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 16.dp), enabled = canContinue, isMain = true, onClick = ::goOn)
        }
    }
}

@Composable
private fun WelcomeProgress(index: Int, total: Int, backLabel: String, onBack: (() -> Unit)?) {
    val progress by animateFloatAsState((index + 1f) / total, tween(300), label = "welcomeProgress")
    Row(
        modifier = Modifier.fillMaxWidth().height(56.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (onBack != null) {
            IconAction(Icons.AutoMirrored.Filled.ArrowBack, backLabel, modifier = Modifier.testTag("onboarding_back"), tint = primaryText, onClick = onBack)
        }
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.weight(1f).height(8.dp),
            color = EmeraldPrimary,
            trackColor = lineColor,
            strokeCap = StrokeCap.Round,
            drawStopIndicator = {}
        )
        Text("${index + 1}/$total", style = MaterialTheme.typography.labelLarge, color = mutedText)
    }
}

private val primaryText: Color
    @Composable get() = MaterialTheme.colorScheme.onBackground

@Composable
private fun Question(title: String, hint: String? = null) {
    Text(
        title,
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
        color = primaryText,
        modifier = Modifier.semantics { heading() }
    )
    if (hint != null) {
        Text(hint, style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.padding(top = 8.dp))
    }
    Spacer(Modifier.height(24.dp))
}

@Composable
private fun Options(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp), content = content)
}

@Composable
fun OptionRow(label: String, selected: Boolean, tag: String, icon: ImageVector? = null, onClick: () -> Unit) {
    ChoiceButton(selected, tag, onClick, Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.heightIn(min = 56.dp).padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (icon != null) Icon(icon, contentDescription = null, modifier = Modifier.size(24.dp))
            Text(label, style = MaterialTheme.typography.titleMedium.copy(fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium), modifier = Modifier.weight(1f))
            if (selected) Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(24.dp))
        }
    }
}

@Composable
private fun LanguageStep(selected: String, t: (String) -> String, onSelect: (String) -> Unit) {
    Image(
        painter = painterResource(R.drawable.img_app_icon),
        contentDescription = null,
        modifier = Modifier.size(64.dp).clip(ControlShape)
    )
    Spacer(Modifier.height(16.dp))
    Question(t("onboarding_title"), t("pref_lang_title"))
    Options {
        languageOptions.forEach { (code, label) ->
            OptionRow(label, selected == code, "onboarding_lang_$code") { onSelect(code) }
        }
    }
}

@Composable
private fun NameStep(name: String, t: (String) -> String, onChange: (String) -> Unit, onDone: () -> Unit) {
    val focus = remember { FocusRequester() }
    LaunchedEffect(Unit) { focus.requestFocus() }
    Question(t("pref_name_question"))
    TextInput(name, onChange, t("your_fullname"), "onboarding_name_field", example = t("name_example"), capitals = KeyboardCapitalization.Words, ime = ImeAction.Done, fieldModifier = Modifier.focusRequester(focus), onDone = onDone)
}

@Composable
private fun ClassStep(selected: String, t: (String) -> String, onSelect: (String) -> Unit) {
    Question(t("pref_class_title"))
    Options {
        classOptions.forEachIndexed { index, option ->
            OptionRow(t(option.labelKey), selected == option.value, "onboarding_class_$index", option.icon) { onSelect(option.value) }
        }
    }
}

@Composable
private fun GoalStep(classLevel: String, goal: String, t: (String) -> String, onChange: (String) -> Unit, onDone: () -> Unit) {
    val option = classOptions.firstOrNull { it.value == classLevel } ?: classOptions.first()
    val suggestions = option.goalKeys.map(t)
    Question(t(option.questionKey))
    Options {
        suggestions.forEachIndexed { index, suggestion ->
            OptionRow(suggestion, goal == suggestion, "onboarding_goal_$index") { onChange(suggestion) }
        }
    }
    Spacer(Modifier.height(24.dp))
    TextInput(
        if (goal in suggestions) "" else goal, onChange, t("goal_own"), "onboarding_goal_field", example = t(option.exampleKey),
        capitals = KeyboardCapitalization.Sentences, ime = ImeAction.Done, onDone = onDone
    )
}

@Composable
private fun ThemeStep(isDark: Boolean, t: (String) -> String, onSelect: (Boolean) -> Unit) {
    Question(t("pref_theme_title"))
    Options {
        OptionRow(t("theme_light_title"), !isDark, "onboarding_theme_light", Icons.Default.WbSunny) { onSelect(false) }
        OptionRow(t("theme_dark_title"), isDark, "onboarding_theme_dark", Icons.Default.DarkMode) { onSelect(true) }
    }
}

@Composable
private fun TelegramStep(opened: Boolean, t: (String) -> String, onOpened: () -> Unit) {
    val context = LocalContext.current
    Question(t("telegram_title"), t("telegram_desc"))
    OutlineButton(TELEGRAM_CHANNEL, Icons.AutoMirrored.Filled.Send, "onboarding_telegram", Modifier.fillMaxWidth(), leavesApp = true) {
        onOpened()
        try {
            context.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, "https://t.me/${TELEGRAM_CHANNEL.drop(1)}".toUri()))
        } catch (_: ActivityNotFoundException) {
            // No Telegram and no browser: the student can still go on
        }
    }
    if (opened) {
        Row(
            modifier = Modifier.padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = accentText, modifier = Modifier.size(24.dp))
            Text(t("telegram_opened"), style = MaterialTheme.typography.bodyMedium, color = primaryText)
        }
    }
}

@Composable
private fun TermsStep(agreed: Boolean, lang: String, t: (String) -> String, onChange: (Boolean) -> Unit) {
    Question(t("terms_title"))
    LegalLinksFooter(lang, Modifier.offset(x = (-8).dp), "onboarding", Arrangement.Start)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(ControlShape)
            .toggleable(value = agreed, role = Role.Checkbox, onValueChange = onChange)
            .padding(vertical = 16.dp)
            .testTag("onboarding_agree"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Checkbox(checked = agreed, onCheckedChange = null, colors = CheckboxDefaults.colors(checkedColor = brandFill, checkmarkColor = onBrand))
        Text(t("terms_agree"), style = MaterialTheme.typography.bodyLarge, color = primaryText)
    }
}
