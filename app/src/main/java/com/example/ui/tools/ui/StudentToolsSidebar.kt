package com.example.ui.tools.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ads.AdsManager
import com.example.ads.InterstitialAdManager
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.tools.clockText
import kotlinx.coroutines.delay

/** The menu with the student tools, opened from the logo on the home page. */
@Composable
fun StudentToolsSidebar(viewModel: StudyViewModel, isOpen: Boolean, onClose: () -> Unit) {
    AnimatedVisibility(visible = isOpen, enter = fadeIn(), exit = fadeOut()) {
        val noRipple = remember { MutableInteractionSource() }
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.55f)).clickable(noRipple, null, onClick = onClose)) {
            Box(
                Modifier
                    .animateEnterExit(slideInHorizontally { -it }, slideOutHorizontally { -it })
                    .fillMaxHeight().widthIn(max = 360.dp).fillMaxWidth(0.88f)
                    .clip(RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp))
                    .glassPage()
                    .clickable(noRipple, null) { }
            ) { ToolMenu(viewModel, onClose) }
        }
    }
}

@Composable
private fun ToolMenu(viewModel: StudyViewModel, onClose: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val xp by viewModel.totalXp.collectAsState()
    val streak by viewModel.dailyStreakCount.collectAsState()
    val timer by viewModel.focusTimer.collectAsState()
    val trialStartedAt by viewModel.freeTrialActivatedAtMillis.collectAsState()
    val context = LocalContext.current
    fun t(key: String) = TranslationManager.get(key, lang)

    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            now = System.currentTimeMillis()
        }
    }

    fun open(tool: String) {
        onClose()
        val activity = AdsManager.findActivity(context)
        if (activity != null) InterstitialAdManager.showIfAllowed(activity) { viewModel.openToolScreen(tool) } else viewModel.openToolScreen(tool)
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        TopBar(
            title = name.ifBlank { t("tools_title") },
            packageId = progress.activePackageId ?: "euee",
            onBack = onClose,
            backLabel = t("btn_back"),
            subtitle = t("tools_streak").replace("{n}", "$streak").replace("{points}", "$xp"),
            backTag = "tools_close"
        )
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            val trialLeft = remember(now, trialStartedAt) { viewModel.getFreeTrialRemainingMillis() }
            if (trialStartedAt > 0L && !viewModel.isFreeTrialExpired()) {
                Text(
                    t("tools_trial").replace("{h}", "${trialLeft / 3_600_000}").replace("{m}", "${trialLeft / 60_000 % 60}"),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), color = accentText
                )
            }
            SectionHeading(t("tools_plan"))
            MenuRow(Icons.Default.Timer, t("tab_timer_tasks"), if (timer.isRunning) clockText(timer.leftAt(now)) else t("tool_timer_note"), "tool_timer") { open("timer_tasks") }
            MenuRow(Icons.Default.CalendarMonth, t("tab_calendar_plan"), t("tool_calendar_note"), "tool_calendar") { open("calendar") }
            MenuRow(Icons.Default.Calculate, t("tab_target_grades"), t("tool_grades_note"), "tool_grades") { open("grades") }
            SectionHeading(t("tools_papers"), Modifier.padding(top = 8.dp))
            MenuRow(Icons.Default.PictureAsPdf, t("tool_photo_pdf"), t("tool_pdf_note"), "tool_photo_pdf") { open("photo_pdf") }
            MenuRow(Icons.Default.TextSnippet, t("tool_photo_text"), t("tool_text_note"), "tool_photo_text") { open("photo_text") }
            MenuRow(Icons.Default.Bookmark, t("tab_saved_materials"), t("tool_saved_note"), "tool_saved") {
                onClose()
                viewModel.showSavedMaterialPickerModal.value = true
            }
            SectionHeading(t("tools_more"), Modifier.padding(top = 8.dp))
            MenuRow(Icons.Default.Person, t("tool_profile"), t("tool_profile_note"), "tool_profile") {
                onClose()
                viewModel.currentTab.value = "profile"
            }
            MenuRow(Icons.Default.SwapHoriz, t("tool_package"), t("tool_package_note"), "tool_package") {
                onClose()
                viewModel.resetEnrollment()
            }
        }
    }
}

@Composable
private fun MenuRow(icon: ImageVector, title: String, note: String, tag: String, onClick: () -> Unit) {
    Surface(onClick = onClick, shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.fillMaxWidth().focusRing(CardShape).testTag(tag)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            IconTile(icon)
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                Text(note, style = MaterialTheme.typography.bodyMedium, color = mutedText)
            }
        }
    }
}
