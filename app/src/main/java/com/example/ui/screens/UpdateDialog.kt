package com.example.ui.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.example.ui.TranslationManager
import com.example.ui.components.FillingTank
import com.example.ui.components.PopupCard
import com.example.ui.components.PrimaryButton
import com.example.ui.components.QuietButton
import com.example.ui.components.closing
import com.example.ui.theme.dangerText
import com.example.ui.theme.mutedText
import com.example.update.Update
import com.example.update.Updates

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

    PopupCard(leave, actions = {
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
