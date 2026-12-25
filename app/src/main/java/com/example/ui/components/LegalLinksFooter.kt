package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.ui.TranslationManager
import com.example.ui.theme.LabelShape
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
            Box(
                Modifier.clip(LabelShape).clickable(role = Role.Button) { runCatching { uriHandler.openUri(url) } }.heightIn(min = 48.dp).testTag("${screenTagPrefix}_$tag"),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(TranslationManager.get(key, currentLang), style = MaterialTheme.typography.bodyMedium.copy(textDecoration = TextDecoration.Underline), color = mutedText)
            }
        }
    }
}
