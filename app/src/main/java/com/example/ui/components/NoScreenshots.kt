package com.example.ui.components

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext

internal fun findActivity(context: Context): Activity? =
    generateSequence(context) { (it as? ContextWrapper)?.baseContext }.filterIsInstance<Activity>().firstOrNull()

/** While this is on the page, Android gives a black picture to screenshots, screen recorders and the list of open apps. */
@Composable
fun NoScreenshots() {
    val window = findActivity(LocalContext.current)?.window ?: return
    DisposableEffect(window) {
        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        users[window] = (users[window] ?: 0) + 1
        onDispose {
            val left = (users[window] ?: 1) - 1
            users[window] = left
            if (left == 0) window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
    }
}

/** A note can be open on top of the flashcards. When it closes, the cards are still protected. */
private val users = java.util.WeakHashMap<android.view.Window, Int>()
