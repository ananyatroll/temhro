package com.example

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.LocalIndication
import androidx.compose.runtime.CompositionLocalProvider
import androidx.core.view.WindowCompat
import com.example.ui.components.LiquidIndication
import com.example.ui.screens.ScanScreen
import com.example.ui.theme.MyApplicationTheme

/** Scans papers and ID cards. It works on big photos, so it shares the process of the reader and not that of the studying. */
class ScanActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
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
                    ScanScreen(lang, isDark, onBack = ::finish)
                }
            }
        }
    }
}
