package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import com.example.ui.TranslationManager
import com.example.ui.theme.mutedText

/** Text key, test tag, address. */
val legalPages = listOf(
    Triple("privacy_policy", "privacy_policy_link", "https://tinatapprivacy.netlify.app"),
    Triple("terms_of_service", "terms_link", "https://tinatappterms.vercel.app"),
    Triple("eula", "eula_link", "https://tinatappeula.vercel.app")
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LegalLinksFooter(currentLang: String, modifier: Modifier = Modifier, screenTagPrefix: String = "general") {
    val uriHandler = LocalUriHandler.current
    FlowRow(modifier, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        legalPages.forEach { (key, tag, url) ->
            LinkText(TranslationManager.get(key, currentLang), "${screenTagPrefix}_$tag", color = mutedText) { runCatching { uriHandler.openUri(url) } }
        }
    }
}
