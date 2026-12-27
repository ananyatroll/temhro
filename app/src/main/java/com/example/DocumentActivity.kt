package com.example

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.webkit.WebView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.LocalIndication
import androidx.compose.runtime.CompositionLocalProvider
import androidx.core.content.IntentCompat
import androidx.core.view.WindowCompat
import com.example.ui.components.LiquidIndication
import com.example.ui.screens.DocumentScreen
import com.example.ui.theme.MyApplicationTheme

/** The document reader on its own, so a file tapped anywhere on the phone can open in Temhiro. */
class DocumentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // This page runs in its own process, and two processes may not share the browser's files
        if (Build.VERSION.SDK_INT >= 28) runCatching { WebView.setDataDirectorySuffix("reader") }
        enableEdgeToEdge()
        // Only files another app lends through Android are taken, never a path into this app's own storage
        val given = (if (intent.action == Intent.ACTION_SEND) IntentCompat.getParcelableExtra(intent, Intent.EXTRA_STREAM, Uri::class.java) else intent.data)
            ?.takeIf { it.scheme == "content" && it.authority?.startsWith(packageName) != true }
        val saved = getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
        val lang = saved.getString("user_selected_lang", "en") ?: "en"
        val isDark = saved.getBoolean("user_is_dark_theme", false)
        com.example.ui.components.prepareBackdrops(resources, isDark)
        com.example.ui.Effects.prepare(this)
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = !isDark
            isAppearanceLightNavigationBars = !isDark
        }
        setContent {
            MyApplicationTheme(darkTheme = isDark) {
                CompositionLocalProvider(LocalIndication provides LiquidIndication()) {
                    DocumentScreen(given, lang, isDark, onBack = ::finish)
                }
            }
        }
    }
}
