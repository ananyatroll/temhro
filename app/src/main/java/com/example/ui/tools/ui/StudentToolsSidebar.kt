package com.example.ui.tools.ui

import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTapGestures
import com.example.ads.AdManager
import android.content.Intent
import com.example.DocumentActivity
import com.example.ScanActivity
import com.example.ui.components.tourSpot
import com.example.ui.components.RowIcon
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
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
        val close by rememberUpdatedState(onClose)
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.55f)).pointerInput(Unit) { detectTapGestures { close() } }) {
            Box(
                Modifier
                    .animateEnterExit(slideInHorizontally { -it }, slideOutHorizontally { -it })
                    .fillMaxHeight().widthIn(max = 360.dp).fillMaxWidth(0.88f)
                    .clip(RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp))
                    .studyPage()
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
    LaunchedEffect(timer.isRunning) {
        while (true) {
            now = System.currentTimeMillis()
            delay(if (timer.isRunning) 1000L else 30_000L)
        }
    }

    fun open(tool: String) {
        onClose()
        AdManager.showAdThen(context) { viewModel.openToolScreen(tool) }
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
            ToolGroup {
                MenuRow(Icons.Default.Timer, if (timer.isRunning) clockText(timer.leftAt(now)) else t("tab_timer_tasks"), "tool_timer", Modifier.tourSpot("timer")) { open("timer_tasks") }
                MenuRow(Icons.Default.CalendarMonth, t("tab_calendar_plan"), "tool_calendar", Modifier.tourSpot("calendar")) { open("calendar") }
                MenuRow(Icons.Default.Grade, t("tab_target_grades"), "tool_grades", Modifier.tourSpot("grades")) { open("grades") }
            }
            SectionHeading(t("tools_math"), group)
            ToolGroup {
                MenuRow(Icons.Default.Calculate, t("tool_calculator"), "tool_calculator", Modifier.tourSpot("calculator")) { open("calculator") }
                MenuRow(Icons.Default.ShowChart, t("tool_graph"), "tool_graph", Modifier.tourSpot("graph")) { open("graph") }
                MenuRow(Icons.Default.Straighten, t("tool_units"), "tool_units") { open("units") }
            }
            SectionHeading(t("tools_more"), group)
            ToolGroup {
                MenuRow(Icons.Default.Description, t("tool_documents"), "tool_documents", Modifier.tourSpot("documents")) {
                    onClose()
                    AdManager.showAdThen(context) { context.startActivity(Intent(context, DocumentActivity::class.java)) }
                }
                MenuRow(Icons.Default.DocumentScanner, t("tool_scanner"), "tool_scanner", Modifier.tourSpot("scanner")) {
                    onClose()
                    AdManager.showAdThen(context) { context.startActivity(Intent(context, ScanActivity::class.java)) }
                }
                MenuRow(Icons.Default.Bookmark, t("tab_saved_materials"), "tool_saved", Modifier.tourSpot("saved")) {
                    onClose()
                    viewModel.showSavedMaterialPickerModal.value = true
                }
                MenuRow(Icons.Default.Person, t("tool_profile"), "tool_profile", Modifier.tourSpot("profile")) {
                    onClose()
                    viewModel.currentTab.value = "profile"
                }
                MenuRow(Icons.Default.SwapHoriz, t("tool_package"), "tool_package") {
                    onClose()
                    viewModel.resetEnrollment()
                }
            }
            MadeBy(lang, Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp))
        }
    }
}

private val group = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)

@Composable
private fun ToolGroup(content: @Composable ColumnScope.() -> Unit) =
    Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = content)

/** Just the icon and the name. A little glass without a line around it is enough to see that it is a button. */
@Composable
private fun MenuRow(icon: ImageVector, name: String, tag: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Row(
        modifier.fillMaxWidth().pressBounce(0.97f).focusRing().clip(ControlShape).background(cardColor).clickable(role = Role.Button, onClick = onClick)
            .heightIn(min = 48.dp).padding(horizontal = 12.dp, vertical = 8.dp).testTag(tag),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        RowIcon(icon)
        Text(name, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium), color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f))
    }
}
