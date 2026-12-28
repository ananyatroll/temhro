package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.example.ui.TranslationManager
import com.example.ui.components.FillingTank
import com.example.ui.components.IconAction
import com.example.ui.components.PopupCard
import com.example.ui.components.PrimaryButton
import com.example.ui.components.QuietButton
import com.example.ui.components.TappedCard
import com.example.ui.components.closing
import com.example.ui.components.lineColor
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.accentText
import com.example.ui.theme.dangerText
import com.example.ui.theme.mutedText
import com.example.update.Update
import com.example.update.Updates
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull

/** A newer app is on the website: the student decides, sees it come in, and hands it to the installer of the phone. */
@Composable
fun UpdateDialog(lang: String) {
    val update by Updates.update.collectAsState()
    val now = update ?: return
    val context = LocalContext.current
    fun t(key: String) = TranslationManager.get(key, lang)
    val leave = { Updates.later(context) }

    LifecycleResumeEffect(now.step) {
        if (now.step == Update.Step.Ready && Updates.goesOn(context)) Updates.install(context)
        onPauseOrDispose { }
    }

    // Into the button at the top, where the update waits from now on. On a page without it, back to what was tapped
    val tapped = remember { TappedCard.recent() }
    PopupCard(leave, growsFrom = UpdateButtonPlace.bounds ?: tapped, actions = {
        when (now.step) {
            Update.Step.Offered -> PrimaryButton(t("update_now"), Icons.Default.Download, "update_now", Modifier.fillMaxWidth()) { Updates.download(context) }
            Update.Step.Failed -> PrimaryButton(t("btn_try_again"), Icons.Default.Download, "update_now", Modifier.fillMaxWidth()) { Updates.download(context) }
            Update.Step.Ready -> PrimaryButton(t("update_install"), Icons.Default.SystemUpdate, "update_install", Modifier.fillMaxWidth()) { Updates.install(context) }
            Update.Step.Loading -> {}
        }
        if (now.step == Update.Step.Ready || now.step == Update.Step.Failed) QuietButton(t("update_site"), "update_site", Modifier.fillMaxWidth()) { Updates.openSite(context) }
        QuietButton(t(if (now.step == Update.Step.Loading) "update_hide" else "btn_cancel_back"), "update_later", Modifier.fillMaxWidth(), onClick = closing(leave))
    }) {
        Text(t("update_title"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
        Text(
            t("update_text").replace("{version}", now.version.name).replace("{size}", "${(now.version.size + 524_288) / 1_048_576}"),
            style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface
        )
        when (now.step) {
            Update.Step.Loading -> FillingTank(now.percent, true, t("update_loading").replace("{percent}", "${now.percent}"), Modifier.fillMaxWidth())
            Update.Step.Ready -> Text(t("update_ready"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
            Update.Step.Failed -> Text(t("update_failed"), style = MaterialTheme.typography.bodyMedium, color = dangerText)
            Update.Step.Offered -> {}
        }
    }
}

/** Waits until the phone keeps up with drawing, but not forever. */
private suspend fun smoothFrames() {
    withTimeoutOrNull(15_000) {
        var last = withFrameNanos { it }
        var smooth = 0
        while (smooth < 5) {
            val now = withFrameNanos { it }
            smooth = if (now - last < 200_000_000L) smooth + 1 else 0
            last = now
        }
    }
}

/** The first seconds after the app was opened. It closes by itself; when there is an update, its own popup comes next, also for who closed this one. */
@Composable
fun CheckingDialog(lang: String) {
    val look by Updates.look.collectAsState()
    val update by Updates.update.collectAsState()
    val leave = { Updates.isChecking.value = false }
    // On a slow phone the first seconds go into drawing the home page
    var isCalm by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        smoothFrames()
        isCalm = true
    }
    if (!isCalm) return
    fun t(key: String) = TranslationManager.get(key, lang)
    val found = update
    val words = when {
        look == Updates.Look.Looking || look == null -> t("update_checking")
        found != null -> t("update_title")
        look == Updates.Look.Newest -> t("update_newest")
        else -> t("update_no_answer")
    }
    PopupCard(leave) {
        val close by rememberUpdatedState(closing(leave))
        // Its time starts when it can be seen, not when it begins to open
        LaunchedEffect(Unit) {
            smoothFrames()
            delay(2_600)
            withTimeoutOrNull(600) { Updates.look.first { it != Updates.Look.Looking } }
            delay(800)
            close()
        }
        Row(Modifier.testTag("update_checking"), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(Modifier.size(32.dp), contentAlignment = Alignment.Center) {
                if (look == Updates.Look.Looking || look == null) CircularProgressIndicator(Modifier.size(28.dp), color = EmeraldPrimary, trackColor = lineColor, strokeWidth = 3.dp, strokeCap = StrokeCap.Round)
                else Icon(if (found != null) Icons.Default.SystemUpdate else if (look == Updates.Look.Newest) Icons.Default.CheckCircle else Icons.Default.CloudOff, null, tint = if (look == Updates.Look.NoAnswer) mutedText else accentText, modifier = Modifier.size(28.dp))
            }
            Text(words, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f).semantics { liveRegion = LiveRegionMode.Polite })
            IconAction(Icons.Default.Close, t("btn_cancel_back"), Modifier.testTag("update_checking_close"), tint = mutedText, onClick = closing(leave))
        }
    }
}
