package com.example.ui.screens

import com.example.ui.components.TextInput
import com.example.ui.components.focusRing
import com.example.ui.theme.onBrand
import com.example.ui.components.IconAction
import com.example.ui.components.legalPages
import com.example.ui.components.PrimaryButton
import com.example.ui.components.GlassButton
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
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.platform.LocalUriHandler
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
import com.example.ui.theme.isDarkSurface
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

private class ClassOption(val value: String, val labelKey: String, val icon: ImageVector, val goalKeys: List<String>)

private val classOptions = listOf(
    ClassOption("Grade 12 (EUEE Prep)", "class_grade12", Icons.Default.School, listOf("goal_matric_500", "goal_top_placement", "goal_classes_grades")),
    ClassOption("University Freshman", "class_freshman", Icons.Default.AccountBalance, listOf("goal_cgpa_4", "goal_top_placement", "goal_classes_grades")),
    ClassOption("Department student", "class_department", Icons.Default.MenuBook, listOf("goal_cgpa_4", "goal_exit_exam", "goal_classes_grades")),
    ClassOption("National Exit Exam Prep", "class_exit_exam", Icons.Default.WorkspacePremium, listOf("goal_exit_exam", "goal_cgpa_4", "goal_classes_grades"))
)

/** The welcome pages: one question on each, with the answer kept when going back. */
@Composable
fun StudentOnboardingScreen(viewModel: StudyViewModel) {
    val currentLang by viewModel.currentLanguage.collectAsState()
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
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
    var goal by rememberSaveable { mutableStateOf(viewModel.studentGoal.value) }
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

    BackHandler(enabled = stepIndex > 0) { goBack() }

    Box(
        modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(modifier = Modifier.widthIn(max = 560.dp).fillMaxSize().padding(horizontal = 16.dp)) {
            WelcomeProgress(stepIndex, steps.size, t("btn_previous_question"), ::goBack)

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
                        WelcomeStep.Theme -> ThemeStep(isDarkTheme, ::t) { viewModel.setDarkTheme(it) }
                        WelcomeStep.Telegram -> TelegramStep(openedTelegram, ::t) { openedTelegram = true }
                        WelcomeStep.Terms -> TermsStep(agreed, ::t) { agreed = it }
                    }
                }
            }

            PrimaryButton(t(if (isLast) "welcome_start" else "btn_continue"), null, "onboarding_continue", Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 16.dp), enabled = canContinue, isMain = true, onClick = ::goOn)
        }
    }
}

@Composable
private fun WelcomeProgress(index: Int, total: Int, backLabel: String, onBack: () -> Unit) {
    val progress by animateFloatAsState((index + 1f) / total, tween(300), label = "welcomeProgress")
    Row(
        modifier = Modifier.fillMaxWidth().height(56.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (index > 0) {
            IconAction(Icons.AutoMirrored.Filled.ArrowBack, backLabel, modifier = Modifier.testTag("onboarding_back"), tint = primaryText, onClick = onBack)
        }
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.weight(1f).height(8.dp),
            color = EmeraldPrimary,
            trackColor = if (isDarkSurface) Color(0xFF334155) else Color(0xFFCBD5E1),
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
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black),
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
    val dark = isDarkSurface
    Surface(
        shape = ControlShape,
        color = when {
            selected && dark -> Color(0xFF0B3B32)
            selected -> Color(0xFFD1FAE5)
            dark -> Color(0xFF131926)
            else -> Color.White
        },
        border = BorderStroke(2.dp, if (selected) EmeraldPrimary else if (dark) Color(0xFF334155) else Color(0xFFCBD5E1)),
        modifier = Modifier
            .fillMaxWidth()
            .focusRing()
            .clip(ControlShape)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier.heightIn(min = 60.dp).padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (icon != null) Icon(icon, contentDescription = null, tint = accentText, modifier = Modifier.size(24.dp))
            Text(
                label,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal),
                color = primaryText,
                modifier = Modifier.weight(1f)
            )
            if (selected) Icon(Icons.Default.CheckCircle, contentDescription = null, tint = accentText)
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
    val suggestions = (classOptions.firstOrNull { it.value == classLevel } ?: classOptions.first()).goalKeys.map(t)
    Question(t("pref_goal_title"))
    Options {
        suggestions.forEachIndexed { index, suggestion ->
            OptionRow(suggestion, goal == suggestion, "onboarding_goal_$index") { onChange(suggestion) }
        }
    }
    Spacer(Modifier.height(24.dp))
    TextInput(
        if (goal in suggestions) "" else goal, onChange, t("goal_own"), "onboarding_goal_field", example = t("matric_target"),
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
    GlassButton(TELEGRAM_CHANNEL, Icons.AutoMirrored.Filled.Send, "onboarding_telegram", Modifier.fillMaxWidth()) {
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
private fun TermsStep(agreed: Boolean, t: (String) -> String, onChange: (Boolean) -> Unit) {
    val uriHandler = LocalUriHandler.current
    Question(t("terms_title"))
    legalPages.forEach { (labelKey, _, url) ->
        TextButton(
            onClick = { runCatching { uriHandler.openUri(url) } },
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
        ) {
            Text(t(labelKey), color = accentText, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, tint = accentText, modifier = Modifier.size(16.dp))
        }
    }
    Spacer(Modifier.height(16.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(ControlShape)
            .toggleable(value = agreed, role = Role.Checkbox, onValueChange = onChange)
            .padding(vertical = 12.dp)
            .testTag("onboarding_agree"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Checkbox(checked = agreed, onCheckedChange = null, colors = CheckboxDefaults.colors(checkedColor = brandFill, checkmarkColor = onBrand))
        Text(t("terms_agree"), style = MaterialTheme.typography.bodyLarge, color = primaryText)
    }
}
