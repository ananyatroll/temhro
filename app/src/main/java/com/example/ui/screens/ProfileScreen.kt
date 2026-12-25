package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ProductCatalog
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun ProfileScreen(viewModel: StudyViewModel) {
    val progress by viewModel.userProgress.collectAsState()
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val goal by viewModel.studentGoal.collectAsState()
    val isDark by viewModel.isDarkTheme.collectAsState()
    val streak by viewModel.dailyStreakCount.collectAsState()
    val points by viewModel.totalXp.collectAsState()
    val answered by viewModel.answeredQuestionsSet.collectAsState()
    val editsName by viewModel.isProfileEditing.collectAsState()
    val newName by viewModel.profileUsernameEditInput.collectAsState()
    var choosesLanguage by remember { mutableStateOf(false) }
    fun t(key: String) = TranslationManager.get(key, lang)

    val shownName = name.ifBlank { progress.username }
    val packageId = progress.activePackageId ?: "euee"
    val isPaid = progress.paymentStatus == "approved"

    BackHandler { viewModel.currentTab.value = "home" }

    LazyColumn(Modifier.fillMaxSize().testTag("profile_page"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconAction(Icons.AutoMirrored.Filled.ArrowBack, t("btn_back"), modifier = Modifier.offset(x = (-12).dp).testTag("profile_back"), tint = MaterialTheme.colorScheme.onSurface) { viewModel.currentTab.value = "home" }
                PageTitle(t("profile_title"), Modifier.offset(x = (-8).dp))
            }
        }
        item {
            Surface(shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Box(Modifier.size(64.dp).clip(CircleShape).background(IndigoMedium), contentAlignment = Alignment.Center) {
                            Text(
                                shownName.trim().split(Regex("\\s+")).take(2).joinToString("") { it.take(1) }.uppercase(),
                                style = MaterialTheme.typography.displayMedium, color = Color.White
                            )
                        }
                        Column(Modifier.weight(1f)) {
                            // A smaller size for long names, so no name is cut in the middle of a word
                            Text(shownName, style = (if (shownName.split(" ").any { it.length > 9 }) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge).copy(fontWeight = FontWeight.Black), color = MaterialTheme.colorScheme.onSurface)
                            if (goal.isNotBlank()) Text(goal, style = MaterialTheme.typography.bodyMedium, color = mutedText)
                        }
                        IconAction(Icons.Default.Edit, t("profile_name"), modifier = Modifier.testTag("profile_edit_name"), tint = accentText) { viewModel.profileUsernameEditInput.value = shownName; viewModel.isProfileEditing.value = true }
                    }
                    Row(Modifier.padding(top = 16.dp).height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StatTile(streak, t("streak_label"), Icons.Default.LocalFireDepartment, Color(0xFFF97316), if (isDark) GoldLight else Color(0xFF9A3412), Modifier.weight(1f))
                        StatTile(points, t("points_label"), Icons.Default.Bolt, Color(0xFF3B82F6), if (isDark) Color(0xFFBFDBFE) else Color(0xFF1E40AF), Modifier.weight(1f))
                        StatTile(answered.size, t("answered_label"), Icons.Default.CheckCircle, EmeraldPrimary, accentText, Modifier.weight(1f))
                    }
                }
            }
        }
        item {
            Surface(shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        IconTile(packageLook(packageId).icon)
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(packageName(packageId, ::t), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black), color = MaterialTheme.colorScheme.onSurface)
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
        item { SectionHeading(t("settings_app"), Modifier.padding(top = 8.dp)) }
        item {
            Surface(shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.fillMaxWidth()) {
                Column {
                    SettingRow(t("profile_language"), languageOptions.firstOrNull { it.first == lang }?.second, Icons.Default.Language, "profile_language") { choosesLanguage = true }
                    Row(
                        Modifier.fillMaxWidth().toggleable(isDark, role = Role.Switch) { viewModel.setDarkTheme(it) }.heightIn(min = 64.dp).padding(horizontal = 16.dp, vertical = 8.dp).testTag("profile_dark"),
                        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        IconTile(Icons.Default.DarkMode, size = 40.dp)
                        Text(t("profile_dark"), style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f))
                        Switch(isDark, onCheckedChange = null, colors = SwitchDefaults.colors(checkedTrackColor = brandFill, checkedThumbColor = Color.White))
                    }
                }
            }
        }
        item { SectionHeading(t("settings_study"), Modifier.padding(top = 8.dp)) }
        item {
            Surface(shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.fillMaxWidth()) {
                Column {
                    SettingRow(t("tool_package"), null, Icons.Default.SwapHoriz, "profile_change_package") { viewModel.resetEnrollment() }
                    SettingRow(t("profile_answers"), null, Icons.Default.Tune, "edit_onboarding_preferences_button") { viewModel.restartOnboarding() }
                }
            }
        }
        item { SectionHeading(t("settings_about"), Modifier.padding(top = 8.dp)) }
        item { LegalLinksFooter(currentLang = lang, screenTagPrefix = "profile") }
    }

    if (choosesLanguage) LanguageDialog(viewModel) { choosesLanguage = false }
    if (editsName) {
        FormDialog(t("profile_name"), t("name_save"), t("btn_cancel"), canSave = newName.isNotBlank(), onSave = viewModel::submitUsername, onDismiss = { viewModel.isProfileEditing.value = false }) {
            TextInput(newName, { viewModel.profileUsernameEditInput.value = it }, t("your_fullname"), "username_edit_field")
        }
    }
}

private fun packageName(packageId: String, t: (String) -> String): String = when {
    ProductCatalog.familyOf(packageId) == "euee" -> t("pkg_euee_title") + " (" + t(if (packageId.endsWith("social")) "stream_social" else "stream_natural") + ")"
    else -> t(packageTitleKey(packageId))
}

@Composable
private fun SettingRow(title: String, note: String?, icon: ImageVector, tag: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(role = Role.Button, onClick = onClick).heightIn(min = 64.dp).padding(horizontal = 16.dp, vertical = 8.dp).testTag(tag),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        IconTile(icon, size = 40.dp)
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = MaterialTheme.colorScheme.onSurface)
            if (note != null) Text(note, style = MaterialTheme.typography.bodyMedium, color = mutedText)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = mutedText)
    }
}

@Composable
private fun StatTile(value: Int, label: String, icon: ImageVector, color: Color, ink: Color, modifier: Modifier) {
    Surface(shape = ControlShape, color = color.copy(alpha = 0.1f), border = BorderStroke(1.dp, color.copy(alpha = 0.35f)), modifier = modifier.fillMaxHeight()) {
        Column(Modifier.padding(12.dp)) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
            CountingText(value, MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Black), Modifier.padding(vertical = 4.dp), color = ink)
            Text(label, style = MaterialTheme.typography.bodySmall, color = mutedText)
        }
    }
}
