package com.example.ui.tools.ui

import com.example.ui.components.tourSpot
import com.example.ui.components.RowIcon
import com.example.ui.components.ListRow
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
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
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
                    .studyPage()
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
    val days by viewModel.studyDays.collectAsState()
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
            onBack = onClose,
            backLabel = t("btn_back"),
            subtitle = t("tools_streak").replace("{n}", "${days.streak}").replace("{points}", "$xp"),
            backTag = "tools_close"
        )
        Column(Modifier.padding(bottom = 24.dp)) {
            val trialLeft = remember(now, trialStartedAt) { viewModel.getFreeTrialRemainingMillis() }
            if (trialStartedAt > 0L && !viewModel.isFreeTrialExpired()) {
                Text(
                    t("tools_trial").replace("{h}", "${trialLeft / 3_600_000}").replace("{m}", "${trialLeft / 60_000 % 60}"),
                    style = MaterialTheme.typography.bodyMedium, color = accentText, modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
            SectionHeading(t("tools_plan"), group)
            MenuRow(Icons.Default.Timer, t("tab_timer_tasks"), if (timer.isRunning) clockText(timer.leftAt(now)) else t("tool_timer_note"), "tool_timer", Modifier.tourSpot("timer")) { open("timer_tasks") }
            MenuRow(Icons.Default.CalendarMonth, t("tab_calendar_plan"), t("tool_calendar_note"), "tool_calendar", Modifier.tourSpot("calendar")) { open("calendar") }
            MenuRow(Icons.Default.Grade, t("tab_target_grades"), t("tool_grades_note"), "tool_grades", Modifier.tourSpot("grades")) { open("grades") }
            SectionHeading(t("tools_math"), group)
            MenuRow(Icons.Default.Calculate, t("tool_calculator"), t("tool_calculator_note"), "tool_calculator", Modifier.tourSpot("calculator")) { open("calculator") }
            MenuRow(Icons.Default.ShowChart, t("tool_graph"), t("tool_graph_note"), "tool_graph", Modifier.tourSpot("graph")) { open("graph") }
            MenuRow(Icons.Default.Straighten, t("tool_units"), t("tool_units_note"), "tool_units") { open("units") }
            SectionHeading(t("tools_more"), group)
            MenuRow(Icons.Default.Bookmark, t("tab_saved_materials"), t("tool_saved_note"), "tool_saved", Modifier.tourSpot("saved")) {
                onClose()
                viewModel.showSavedMaterialPickerModal.value = true
            }
            MenuRow(Icons.Default.Person, t("tool_profile"), t("tool_profile_note"), "tool_profile", Modifier.tourSpot("profile")) {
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

private val group = Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 4.dp)

@Composable
private fun MenuRow(icon: ImageVector, title: String, note: String, tag: String, modifier: Modifier = Modifier, onClick: () -> Unit) = ListRow(title, note, tag, onClick, modifier, start = { RowIcon(icon) })
