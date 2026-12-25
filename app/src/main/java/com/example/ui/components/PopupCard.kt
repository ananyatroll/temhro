package com.example.ui.components

import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTapGestures
import com.example.ui.theme.isDarkSurface
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.runtime.CompositionLocalProvider
import android.os.Build
import android.view.WindowManager
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import com.example.ui.theme.CardShape

/** Where the last tapped card is on the screen, so its popup can grow out of it. */
object TappedCard {
    var bounds: Rect? = null
}

/**
 * Every popup of the app: the lightest surface there is. The page behind it is dimmed, and blurred on phones that can do that.
 * [isGlass] is for buying: the blurred page shines through. Phones that cannot blur get a pane that is almost solid, so the words stay readable.
 * With [growsFrom] it opens out of the card that was tapped. [actions] stay in sight while [content] scrolls.
 */
@Composable
fun PopupCard(
    onDismiss: () -> Unit,
    growsFrom: Rect? = null,
    isGlass: Boolean = false,
    actions: (@Composable ColumnScope.() -> Unit)? = null,
    overlay: @Composable () -> Unit = {},
    content: @Composable ColumnScope.() -> Unit
) {
    Dialog(onDismiss, DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)) {
        val hasBlur = blurBehind(dim = if (isGlass) 0.25f else 0.4f)
        val opened = remember { Animatable(0f) }
        var place by remember { mutableStateOf<Rect?>(null) }
        LaunchedEffect(place != null) { if (place != null) opened.animateTo(1f, tween(240, easing = FastOutSlowInEasing)) }

        // Not clickable: a screen reader would read the whole popup as one button
        val dismiss by rememberUpdatedState(onDismiss)
        Box(
            Modifier.fillMaxSize().pointerInput(Unit) { detectTapGestures { dismiss() } }.systemBarsPadding().imePadding().padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                shape = CardShape,
                color = if (isGlass) popupColor.copy(alpha = if (hasBlur) 0.82f else 0.97f) else popupColor,
                contentColor = MaterialTheme.colorScheme.onSurface,
                border = if (isGlass) null else cardBorder,
                modifier = Modifier
                    .widthIn(max = 480.dp).fillMaxWidth()
                    .onGloballyPositioned { if (place == null) place = it.boundsInWindow() }
                    .graphicsLayer {
                        val end = place
                        val start = growsFrom
                        alpha = (opened.value * 2.5f).coerceAtMost(1f)
                        if (end != null && start != null && end.width > 0f && end.height > 0f) {
                            transformOrigin = TransformOrigin(0f, 0f)
                            scaleX = lerp(start.width / end.width, 1f, opened.value)
                            scaleY = lerp(start.height / end.height, 1f, opened.value)
                            translationX = lerp(start.left - end.left, 0f, opened.value)
                            translationY = lerp(start.top - end.top, 0f, opened.value)
                        } else {
                            val scale = lerp(0.94f, 1f, opened.value)
                            scaleX = scale
                            scaleY = scale
                        }
                    }
                    .keepsTaps()
            ) {
                CompositionLocalProvider(LocalOnSurface provides true) { Column((if (isGlass) Modifier.behindGlass(strength = if (isDarkSurface) 0.08f else 0.25f).glassLight(CardShape, if (isDarkSurface) 0.3f else 1f) else Modifier).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp), content = content)
                    if (actions != null) Column(verticalArrangement = Arrangement.spacedBy(8.dp), content = actions)
                } }
            }
        }
        overlay()
    }
}

/** Dims and blurs what is behind the popup, so only the popup is in focus. False on phones without blur. */
@Composable
private fun blurBehind(dim: Float): Boolean {
    val window = (LocalView.current.parent as? DialogWindowProvider)?.window
    val radius = with(LocalDensity.current) { 24.dp.roundToPx() }
    val canBlur = Build.VERSION.SDK_INT >= 31 && window?.windowManager?.isCrossWindowBlurEnabled == true
    SideEffect {
        window?.setDimAmount(if (canBlur) dim else 0.6f)
        if (canBlur && Build.VERSION.SDK_INT >= 31) {
            window?.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window?.attributes = window?.attributes?.apply { blurBehindRadius = radius }
        }
    }
    return canBlur
}

/** An icon that changes with its state: the old one blurs away while the new one comes in. It turns a little on the way in, and with [turns] a whole quarter: that means saved. */
@Composable
fun SwapIcon(icon: ImageVector, contentDescription: String?, tint: Color, modifier: Modifier = Modifier, turns: Boolean = false) {
    val color by animateColorAsState(tint, tween(160), label = "swapColor")
    AnimatedContent(
        targetState = icon,
        transitionSpec = { (fadeIn(tween(160)) + scaleIn(tween(160), 0.6f)) togetherWith (fadeOut(tween(160)) + scaleOut(tween(160), 0.6f)) },
        label = "swapIcon"
    ) { shown ->
        val blur by transition.animateDp({ tween(160) }, label = "swapBlur") { if (it == EnterExitState.Visible) 0.dp else 6.dp }
        val turn by transition.animateFloat({ spring(0.45f, 500f) }, label = "swapTurn") { if (it == EnterExitState.PreEnter) (if (turns) -90f else -45f) else 0f }
        Icon(shown, contentDescription, tint = color, modifier = modifier.graphicsLayer { rotationZ = turn }.blur(blur))
    }
}
