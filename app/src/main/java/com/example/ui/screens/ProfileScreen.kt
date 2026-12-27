package com.example.ui.screens

import com.example.ui.components.closing
import androidx.compose.runtime.remember
import androidx.compose.foundation.interaction.MutableInteractionSource
import com.example.ui.components.controlLine
import com.example.ui.components.controlColor
import com.example.ui.components.water
import com.example.ui.components.waterButton
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import com.example.ads.AdManager
import com.example.ui.components.ListRow
import com.example.ui.components.QuietButton
import com.example.ui.components.PopupCard
import com.example.ui.widgets.TodayWidget
import com.example.ui.widgets.TasksWidget
import com.example.ui.widgets.StreakWidget
import androidx.compose.material.icons.filled.Today
import androidx.compose.material.icons.filled.TaskAlt
import com.example.ui.widgets.TimerWidget
import com.example.ui.widgets.StudyWidgets
import com.example.ui.Effects
import com.example.ui.Effect
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.Explore
import com.example.ui.components.LocalThemeWave
import com.example.ui.components.TopBar
import com.example.ui.components.RowIcon
import com.example.ui.theme.onBrand
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.data.ProductCatalog
import com.example.update.Updates
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun ProfileScreen(viewModel: StudyViewModel) {
    val wave = LocalThemeWave.current
    val progress by viewModel.userProgress.collectAsState()
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val goal by viewModel.studentGoal.collectAsState()
    val isDark by viewModel.isDarkTheme.collectAsState()
    val days by viewModel.studyDays.collectAsState()
    val points by viewModel.totalXp.collectAsState()
    val answered by viewModel.answeredQuestionsSet.collectAsState()
    val editsName by viewModel.isProfileEditing.collectAsState()
    val newName by viewModel.profileUsernameEditInput.collectAsState()
    var choosesLanguage by remember { mutableStateOf(false) }
    var choosesWidget by remember { mutableStateOf(false) }
    val view = LocalView.current
    val context = LocalContext.current
    fun t(key: String) = TranslationManager.get(key, lang)

    val shownName = name.ifBlank { progress.username }
    val packageId = progress.activePackageId ?: "euee"
    val isPaid = viewModel.ownsPackage(progress, packageId)

    BackHandler { viewModel.currentTab.value = "home" }

    Column(Modifier.fillMaxSize()) {
    TopBar(t("profile_title"), { viewModel.currentTab.value = "home" }, t("btn_back"), backTag = "profile_back")
    WaterList(Modifier.fillMaxSize().testTag("profile_page"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Box(Modifier.size(64.dp).clip(CircleShape).background(IndigoMedium), contentAlignment = Alignment.Center) {
                            Text(
                                shownName.trim().split(Regex("\\s+")).take(2).joinToString("") { it.take(1) }.uppercase(),
                                style = MaterialTheme.typography.displayMedium, color = onBrand
                            )
                        }
                        Column(Modifier.weight(1f)) {
                            // A smaller size for long names, so no name is cut in the middle of a word
                            Text(shownName, style = (if (shownName.split(" ").any { it.length > 9 }) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge).copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                            if (goal.isNotBlank()) Text(TranslationManager.goalIn(goal, lang), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                        }
                        IconAction(Icons.Default.Edit, t("profile_name"), modifier = Modifier.testTag("profile_edit_name"), tint = accentText) { viewModel.profileUsernameEditInput.value = shownName; viewModel.isProfileEditing.value = true }
                    }
                    Row(Modifier.padding(top = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Stat(days.streak, t("streak_label"), Modifier.weight(1f))
                        Stat(points, t("points_label"), Modifier.weight(1f))
                        Stat(answered.size, t("answered_label"), Modifier.weight(1f))
                    }
                }
            }
        }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        IconTile(packageLook(packageId).icon)
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(packageName(packageId, ::t), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                            GoldBadge(t(if (isPaid) "package_yours" else "package_trial"))
                        }
                    }
                    if (!isPaid) PrimaryButton(t("trial_buy"), null, "profile_package", Modifier.fillMaxWidth(), isMain = true) {
                        viewModel.paywallPackageIdForUpgrade.value = packageId
                        viewModel.showFreeTrialPaywall.value = true
                    }
                }
            }
        }
        item { SectionHeading(t("settings_app"), Modifier.padding(top = 16.dp)) }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingRow(t("profile_language"), languageOptions.firstOrNull { it.first == lang }?.second, Icons.Default.Language, "profile_language") { choosesLanguage = true }
                    SwitchRow(t("profile_dark"), Icons.Default.DarkMode, isDark, "profile_dark") { wave { viewModel.setDarkTheme(it) } }
                    SwitchRow(t("profile_sound"), Icons.Default.MusicNote, viewModel.hasSound.collectAsState().value, "profile_sound") { viewModel.setSound(it); Effects.play(view, Effect.Done) }
                    SwitchRow(t("profile_touch"), Icons.Default.Vibration, viewModel.hasTouch.collectAsState().value, "profile_touch") { viewModel.setTouch(it); Effects.play(view, Effect.Tap) }
                    SettingRow(t("widgets_title"), t("widgets_note"), Icons.Default.Widgets, "profile_widgets") { choosesWidget = true }
                }
            }
        }
        item { SectionHeading(t("settings_study"), Modifier.padding(top = 16.dp)) }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingRow(t("tool_package"), null, Icons.Default.SwapHoriz, "profile_change_package") { viewModel.resetEnrollment() }
                    SettingRow(t("profile_answers"), null, Icons.Default.Tune, "edit_onboarding_preferences_button") { viewModel.restartOnboarding() }
                }
            }
        }
        item { SectionHeading(t("settings_about"), Modifier.padding(top = 16.dp)) }
        item {
            GlassCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingRow(t("tour_again"), t("tour_again_note"), Icons.Default.Explore, "profile_tour", viewModel::showTourAgain)
                    val newer by Updates.update.collectAsState()
                    val look by Updates.look.collectAsState()
                    val found = newer?.version?.let { t("update_found").replace("{version}", it.name) } ?: t(when (look) {
                        Updates.Look.Looking -> "update_looking"
                        Updates.Look.Newest -> "update_newest"
                        Updates.Look.NoAnswer -> "update_offline"
                        null -> "update_look"
                    })
                    SettingRow(t("update_row").replace("{version}", BuildConfig.VERSION_NAME), found, Icons.Default.SystemUpdate, "profile_update") { Updates.look(context, isAsked = true) }
                }
            }
        }
        if (viewModel.isOwner.value) item { AdReport() }
        item { LegalLinksFooter(currentLang = lang, screenTagPrefix = "profile") }
        item { MadeBy(lang) }
    }
    }

    if (choosesLanguage) LanguageDialog(viewModel) { choosesLanguage = false }
    if (choosesWidget) WidgetDialog(::t) { choosesWidget = false }
    if (editsName) {
        FormDialog(t("profile_name"), t("name_save"), t("btn_cancel"), canSave = newName.isNotBlank(), onSave = viewModel::submitUsername, onDismiss = { viewModel.isProfileEditing.value = false }) {
            TextInput(newName, { viewModel.profileUsernameEditInput.value = it }, t("your_fullname"), "username_edit_field")
        }
    }
}

/** Only on the phone of the owner, so in plain English and not in the translations. */
@Composable
internal fun AdReport() {
    val report by AdManager.report.collectAsState()
    GlassCard(Modifier.fillMaxWidth().testTag("ad_report")) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Ads, only you see this", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
            report.forEach { (part, words) -> Text("$part: $words", style = MaterialTheme.typography.bodyMedium, color = mutedText) }
        }
    }
}

private fun packageName(packageId: String, t: (String) -> String): String = when {
    ProductCatalog.familyOf(packageId) == "euee" -> t("pkg_euee_title") + " (" + t(if (packageId.endsWith("social")) "stream_social" else "stream_natural") + ")"
    else -> t(packageTitleKey(packageId))
}

/** The phone asks once more before it puts the widget on its home screen. */
@Composable
private fun WidgetDialog(t: (String) -> String, onDismiss: () -> Unit) {
    val context = LocalContext.current
    PopupCard(onDismiss, actions = { QuietButton(t("btn_cancel"), "dialog_cancel", Modifier.fillMaxWidth(), onClick = closing(onDismiss)) }) {
        Text(t("widgets_title"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
        Column {
            listOf(
                Triple("widget_today", Icons.Default.Today, TodayWidget::class.java), Triple("widget_tasks", Icons.Default.TaskAlt, TasksWidget::class.java),
                Triple("widget_streak", Icons.Default.LocalFireDepartment, StreakWidget::class.java), Triple("widget_timer", Icons.Default.Timer, TimerWidget::class.java)
            ).forEach { (key, icon, widget) ->
                ListRow(t(key), t("${key}_note"), key, { if (StudyWidgets.offer(context, widget)) onDismiss() }, side = 0.dp, start = { RowIcon(icon) })
            }
        }
        Text(t("widgets_by_hand"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
    }
}

@Composable
private fun SwitchRow(title: String, icon: ImageVector, isOn: Boolean, tag: String, onChange: (Boolean) -> Unit) {
    val source = remember { MutableInteractionSource() }
    Row(
        Modifier.fillMaxWidth().focusRing().water(source, controlColor, controlLine, light = 1f).toggleable(isOn, source, null, role = Role.Switch, onValueChange = onChange).heightIn(min = 56.dp).padding(horizontal = 16.dp, vertical = 8.dp).testTag(tag),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        RowIcon(icon)
        Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f))
        LiquidSwitch(isOn)
    }
}

@Composable
private fun SettingRow(title: String, note: String?, icon: ImageVector, tag: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().waterButton(onClick = onClick).heightIn(min = 56.dp).padding(horizontal = 16.dp, vertical = 8.dp).testTag(tag),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        RowIcon(icon)
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = MaterialTheme.colorScheme.onSurface)
            if (note != null) Text(note, style = MaterialTheme.typography.bodyMedium, color = mutedText)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = mutedText)
    }
}

@Composable
private fun Stat(value: Int, label: String, modifier: Modifier) {
    Column(modifier) {
        CountingText(value, MaterialTheme.typography.displayMedium, color = MaterialTheme.colorScheme.onSurface)
        Text(label, style = MaterialTheme.typography.bodyMedium, color = mutedText)
    }
}
