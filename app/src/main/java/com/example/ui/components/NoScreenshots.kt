package com.example.ui.components

import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import com.example.ads.AdsManager

/** While this is on the page, Android gives a black picture to screenshots, screen recorders and the list of open apps. */
@Composable
fun NoScreenshots() {
    val window = AdsManager.findActivity(LocalContext.current)?.window ?: return
    DisposableEffect(window) {
        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        onDispose { window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE) }
    }
}
