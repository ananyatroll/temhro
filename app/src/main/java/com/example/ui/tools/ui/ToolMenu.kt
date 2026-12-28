package com.example.ui.tools.ui

import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.heading
import android.content.Intent
import com.example.DocumentActivity
import com.example.ScanActivity
import com.example.ui.components.tourSpot
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.tools.clockText
import kotlinx.coroutines.delay

/** The student tools. The menu pours out of the logo on the home page: what each tool is called, and what it is for. */
@Composable
fun ToolMenu(viewModel: StudyViewModel) {
    if (viewModel.isToolsSidebarOpen.collectAsState().value) PouredMenu(viewModel::closeToolsSidebar, share = 0.86f, overlay = { TourOverlay(viewModel) }) { Tools(viewModel) }
}

@Composable
private fun Tools(viewModel: StudyViewModel) {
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

    val close = LocalClose.current
    fun leave(then: () -> Unit) = close { viewModel.closeToolsSidebar(); then() }
    fun open(tool: String) = leave { viewModel.openToolScreen(tool) }

    Column(Modifier.width(304.dp).testTag("tool_menu")) {
        Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)) {
            Text(name.ifBlank { t("tools_title") }, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
            Text(t("tools_streak").replace("{n}", "${days.streak}").replace("{points}", "$xp"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
            val trialLeft = remember(now, trialStartedAt) { viewModel.getFreeTrialRemainingMillis() }
            if (trialStartedAt > 0L && !viewModel.isFreeTrialExpired()) Text(
                t("tools_trial").replace("{h}", "${trialLeft / 3_600_000}").replace("{m}", "${trialLeft / 60_000 % 60}"),
                style = MaterialTheme.typography.bodyMedium, color = accentText
            )
        }
        val timerName = if (timer.isRunning) clockText(timer.leftAt(now)) else t("tab_timer_tasks")
        ToolRow(Icons.Default.Timer, timerName, t("menu_timer"), "timer") { open("timer_tasks") }
        ToolRow(Icons.Default.CalendarMonth, t("tab_calendar_plan"), t("menu_calendar"), "calendar") { open("calendar") }
        ToolRow(Icons.Default.Grade, t("tab_target_grades"), t("menu_grades"), "grades") { open("grades") }
        ToolRow(Icons.Default.Calculate, t("tool_calculator"), t("menu_calculator"), "calculator") { open("calculator") }
        ToolRow(Icons.Default.Description, t("tool_documents"), t("menu_documents"), "documents") { leave { context.startActivity(Intent(context, DocumentActivity::class.java)) } }
        ToolRow(Icons.Default.DocumentScanner, t("tool_scanner"), t("menu_scanner"), "scanner") { leave { context.startActivity(Intent(context, ScanActivity::class.java)) } }
        ToolRow(Icons.Default.Bookmark, t("tab_saved_materials"), t("menu_saved"), "saved") { leave { viewModel.showSavedMaterialPickerModal.value = true } }
        if (progress.activePackageId == "department") ToolRow(Icons.Default.School, t("tool_semester"), t("menu_semester"), "semester") { leave { viewModel.currentTab.value = "home"; viewModel.isChangingSemester.value = true } }
        ToolRow(Icons.Default.Person, t("tool_profile"), t("menu_profile"), "profile") { leave { viewModel.currentTab.value = "profile" } }
        ToolRow(Icons.Default.SwapHoriz, t("tool_package"), t("menu_package"), "package") { leave { viewModel.resetEnrollment() } }
        MadeBy(lang, Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
    }
}

@Composable
private fun ToolRow(icon: ImageVector, name: String, job: String, id: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 8.dp).tourSpot(id).bareWater(onClick = onClick).heightIn(min = 52.dp).padding(horizontal = 8.dp, vertical = 6.dp).testTag("tool_$id"),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        IconTile(icon, size = 36.dp)
        Column(Modifier.weight(1f)) {
            Text(name, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = MaterialTheme.colorScheme.onSurface)
            Text(job, style = MaterialTheme.typography.bodySmall, color = mutedText)
        }
    }
}
