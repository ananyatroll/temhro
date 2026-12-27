package com.example.ui.components

import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlin.math.roundToInt
import com.example.ui.theme.ControlShape
import androidx.compose.ui.unit.toSize
import androidx.compose.ui.layout.positionOnScreen
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.layout.layout
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.material3.LocalContentColor
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTapGestures
import com.example.ui.theme.isDarkSurface
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.runtime.CompositionLocalProvider
import android.os.Build
import android.view.Window
import android.view.WindowManager
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import com.example.ui.theme.CardShape

/**
 * Every popup of the app: the lightest surface there is. The page behind it is dimmed, and blurred on phones that can do that.
 * It is glass like the pages: the blurred page shines through. Phones that cannot blur get a pane that is almost solid, so the words stay readable.
 * It pours out of the button that was pressed, [growsFrom], and runs back into it. [actions] stay in sight while [content] scrolls.
 */
@Composable
fun PopupCard(
    onDismiss: () -> Unit,
    growsFrom: Rect? = remember { TappedCard.recent() },
    actions: (@Composable ColumnScope.() -> Unit)? = null,
    overlay: @Composable () -> Unit = {},
    content: @Composable ColumnScope.() -> Unit
) {
    Dialog(onDismiss, DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false, dismissOnBackPress = false)) {
        val hasBlur = blurBehind(dim = 0.3f)
        Poured(growsFrom, onDismiss) { water, dismiss ->
            // Not clickable: a screen reader would read the whole popup as one button
            Box(
                Modifier.fillMaxSize().pointerInput(Unit) { detectTapGestures { dismiss() } }.systemBarsPadding().imePadding().padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    Modifier.widthIn(max = 480.dp).fillMaxWidth().then(water(CardShape, MaterialTheme.colorScheme.background.copy(alpha = if (hasBlur) 0.86f else 0.98f)))
                        .keepsTaps().frosted(strength = 0.75f).glassLight(CardShape, hasRim = false).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(Modifier.weight(1f, fill = false).bounces().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp), content = content)
                    if (actions != null) Column(verticalArrangement = Arrangement.spacedBy(8.dp), content = actions)
                }
            }
        }
        overlay()
    }
}

/** A small menu that pours out of the button that was pressed and stays beside it. */
@Composable
fun PouredMenu(onDismiss: () -> Unit, share: Float = 0.67f, overlay: @Composable () -> Unit = {}, content: @Composable ColumnScope.() -> Unit) {
    val button = remember { TappedCard.recent() }
    Dialog(onDismiss, DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false, dismissOnBackPress = false)) {
        val window = (LocalView.current.parent as? DialogWindowProvider)?.window
        SideEffect { window?.dim(0.12f) }
        Poured(button, onDismiss) { water, dismiss ->
            Box(Modifier.fillMaxSize().pointerInput(Unit) { detectTapGestures { dismiss() } }.systemBarsPadding().padding(8.dp)) {
                var room by remember { mutableStateOf(Offset.Zero) }
                Column(
                    Modifier.onPlaced { room = it.parentLayoutCoordinates?.positionOnScreen() ?: Offset.Zero }.layout { measurable, constraints ->
                        val menu = measurable.measure(constraints.copy(minWidth = 0, minHeight = 0, maxHeight = (constraints.maxHeight * share).toInt()))
                        layout(constraints.maxWidth, constraints.maxHeight) {
                            val gap = 4.dp.toPx()
                            val space = constraints.maxHeight - menu.height
                            val at = button?.translate(-room)
                            if (at == null) menu.place((constraints.maxWidth - menu.width) / 2, space / 2)
                            else {
                                val x = if (at.center.x > constraints.maxWidth / 2) at.right - menu.width else at.left
                                val y = if (at.bottom + gap <= space) at.bottom + gap else at.top - gap - menu.height
                                menu.place(x.roundToInt().coerceIn(0, (constraints.maxWidth - menu.width).coerceAtLeast(0)), y.roundToInt().coerceIn(0, space.coerceAtLeast(0)))
                            }
                        }
                    }.widthIn(min = 160.dp, max = 320.dp).then(water(ControlShape, MaterialTheme.colorScheme.background))
                        .keepsTaps().frosted(strength = 0.4f).width(IntrinsicSize.Max).bounces().verticalScroll(rememberScrollState()).padding(vertical = 8.dp),
                    content = content
                )
            }
        }
        overlay()
    }
}

/** Opens, and closes again before [onDismiss] takes the popup away. */
@Composable
private fun Poured(from: Rect?, onDismiss: () -> Unit, content: @Composable (water: @Composable (CornerBasedShape, Color) -> Modifier, dismiss: () -> Unit) -> Unit) {
    val pouring = remember { Pouring() }
    val scope = rememberCoroutineScope()
    val isDark = isDarkSurface
    var place by remember { mutableStateOf<Rect?>(null) }
    var isClosing by remember { mutableStateOf(false) }
    LaunchedEffect(place != null) { if (place != null) pouring.open() }
    val origin by rememberUpdatedState(from)
    val close: (() -> Unit) -> Unit = remember {
        { then ->
            if (!isClosing) {
                isClosing = true
                scope.launch {
                    pouring.close()
                    // What opens next comes out of the same button, not out of the popup that is gone
                    if (origin != null) TappedCard.bounds = origin
                    then()
                    // Still here: what was asked for could not be done
                    delay(100)
                    isClosing = false
                    pouring.open()
                }
            }
        }
    }
    val leave by rememberUpdatedState(onDismiss)
    val dismiss = remember { { close { leave() } } }
    BackHandler(onBack = dismiss)
    CompositionLocalProvider(LocalOnSurface provides true, LocalContentColor provides MaterialTheme.colorScheme.onSurface, LocalClose provides close) {
        content({ shape, color ->
            Modifier.onGloballyPositioned { place = Rect(it.positionOnScreen(), it.size.toSize()) }.drawWithContent {
                val end = place ?: return@drawWithContent
                val all = Rect(Offset.Zero, size)
                val start = from?.translate(-end.topLeft) ?: Rect(all.center, 24.dp.toPx())
                val path = pouring.path(start, all, shape.topStart.toPx(size, this), 7.dp.toPx())
                drawPath(path, color)
                clipPath(path) { this@drawWithContent.drawContent() }
                glassRim(path, 1f, isDark)
            }.graphicsLayer { alpha = pouring.words }
        }, dismiss)
    }
}

/** Some phones do not dim behind a window that fills the screen unless they are told to. */
private fun Window.dim(amount: Float) {
    addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
    setDimAmount(amount)
}

/** Dims and blurs what is behind the popup, so only the popup is in focus. False on phones without blur. */
@Composable
private fun blurBehind(dim: Float): Boolean {
    val window = (LocalView.current.parent as? DialogWindowProvider)?.window
    val radius = with(LocalDensity.current) { 24.dp.roundToPx() }
    val canBlur = Build.VERSION.SDK_INT >= 31 && window?.windowManager?.isCrossWindowBlurEnabled == true
    SideEffect {
        window?.dim(if (canBlur) dim else 0.6f)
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
