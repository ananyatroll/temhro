package com.example.ui.components

import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.ui.draw.clipToBounds
import com.example.ui.theme.accentText
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.drawBehind
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.SouthEast
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.clickable
import androidx.compose.foundation.BorderStroke
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.togetherWith
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.fadeOut
import androidx.compose.animation.fadeIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ControlShape
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.LabelShape
import com.example.ui.theme.brandFill
import com.example.ui.theme.dangerText
import com.example.ui.theme.focusColor
import com.example.ui.theme.mutedText
import com.example.ui.theme.onBrand
import com.example.ui.theme.tabular
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import kotlin.math.abs

/** Shows where a keyboard or switch user is. Nothing moves, the ring is drawn on top. */
fun Modifier.focusRing(shape: Shape = ControlShape): Modifier = composed {
    var hasFocus by remember { mutableStateOf(false) }
    onFocusChanged { hasFocus = it.hasFocus }.then(if (hasFocus) Modifier.border(3.dp, focusColor, shape) else Modifier)
}

/** The button gives a little under the finger and springs back. */
@Composable
private fun Modifier.springs(source: MutableInteractionSource): Modifier {
    val isPressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(if (isPressed) 0.96f else 1f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium), label = "press")
    return graphicsLayer { scaleX = scale; scaleY = scale }
}

/** A light band runs across the pressed button from the left and back again. */
@Composable
private fun Modifier.pressSweep(source: MutableInteractionSource): Modifier {
    val isPressed by source.collectIsPressedAsState()
    val fill by animateFloatAsState(if (isPressed) 1f else 0f, tween(180), label = "sweep")
    val band = LocalContentColor.current.copy(alpha = 0.14f)
    return clip(ControlShape).drawWithContent {
        drawContent()
        if (fill > 0f) drawRect(band, size = Size(size.width * fill, size.height))
    }
}

/** One line, always. Long translations get a little smaller before they are cut. */
@Composable
fun OneLineText(text: String, style: TextStyle, modifier: Modifier = Modifier, color: Color = Color.Unspecified) {
    var size by remember(text, style) { mutableStateOf(style.fontSize) }
    Text(
        text, modifier, color, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis, style = style.copy(fontSize = size),
        onTextLayout = { if (it.hasVisualOverflow && size > 13.sp) size *= 0.94f }
    )
}

private val buttonPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)

/** The one thing to do on a page. [isMain] is for pages that exist for this button only: welcome, buying, unlocking. */
@Composable
fun PrimaryButton(
    label: String, icon: ImageVector?, tag: String, modifier: Modifier = Modifier, enabled: Boolean = true, isMain: Boolean = false, onClick: () -> Unit
) {
    val source = remember { MutableInteractionSource() }
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = ControlShape,
        colors = ButtonDefaults.buttonColors(containerColor = brandFill, contentColor = onBrand),
        contentPadding = buttonPadding,
        interactionSource = source,
        modifier = modifier.springs(source).focusRing().pressSweep(source).glassLight(ControlShape, if (enabled) 0.4f else 0f).heightIn(min = if (isMain) 64.dp else 48.dp).testTag(tag)
    ) { ButtonContent(label, icon, isMain) }
}

@Composable
fun OutlineButton(label: String, icon: ImageVector?, tag: String, modifier: Modifier = Modifier, enabled: Boolean = true, leavesApp: Boolean = false, onClick: () -> Unit) {
    val source = remember { MutableInteractionSource() }
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = ControlShape,
        border = BorderStroke(1.dp, if (enabled) controlLine else lineColor),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = controlColor, contentColor = MaterialTheme.colorScheme.onSurface),
        contentPadding = buttonPadding,
        interactionSource = source,
        modifier = modifier.springs(source).focusRing().pressSweep(source).heightIn(min = 48.dp).testTag(tag)
    ) {
        ButtonContent(label, icon, false)
        if (leavesApp) LeavingArrow(source, Modifier.padding(start = 8.dp))
    }
}

/** The way out of a popup, or an action that matters less. */
@Composable
fun QuietButton(label: String, tag: String, modifier: Modifier = Modifier, isDanger: Boolean = false, onClick: () -> Unit) {
    TextButton(onClick = onClick, shape = ControlShape, border = BorderStroke(1.dp, if (isDanger) dangerText else controlLine), contentPadding = buttonPadding, modifier = modifier.focusRing().heightIn(min = 48.dp).testTag(tag)) {
        OneLineText(label, MaterialTheme.typography.titleMedium, color = if (isDanger) dangerText else MaterialTheme.colorScheme.onSurface)
    }
}

/** Diagonal arrow, only on what opens another app: when pressed it leaves up and right, and a new one follows from below. */
@Composable
fun LeavingArrow(source: InteractionSource, modifier: Modifier = Modifier) {
    val isPressed by source.collectIsPressedAsState()
    val way = remember { Animatable(0f) }
    LaunchedEffect(isPressed) { if (isPressed) { way.snapTo(0f); way.animateTo(1f, tween(240, easing = FastOutSlowInEasing)) } }
    Box(modifier.size(20.dp).clipToBounds()) {
        Icon(Icons.Default.ArrowOutward, contentDescription = null, modifier = Modifier.graphicsLayer { translationX = way.value * size.width; translationY = -way.value * size.height })
        Icon(Icons.Default.ArrowOutward, contentDescription = null, modifier = Modifier.graphicsLayer { translationX = (way.value - 1f) * size.width; translationY = (1f - way.value) * size.height })
    }
}

@Composable
fun Modifier.dripUnderline(source: InteractionSource, color: Color, rests: Boolean = false): Modifier {
    val isPressed by source.collectIsPressedAsState()
    val drawn = remember { Animatable(if (rests) 1f else 0f) }
    LaunchedEffect(isPressed) {
        if (isPressed) { drawn.snapTo(0f); drawn.animateTo(1f, tween(220, easing = FastOutSlowInEasing)) }
        else drawn.animateTo(if (rests) 1f else 0f, tween(160))
    }
    return drawBehind { if (drawn.value > 0f) drawLine(color, Offset(0f, size.height), Offset(size.width * drawn.value, size.height), 1.5.dp.toPx()) }
}

@Composable
private fun RowScope.ButtonContent(label: String, icon: ImageVector?, isMain: Boolean) {
    if (icon != null) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(8.dp))
    }
    // When the button starts to mean something else, the new words push the old ones up
    AnimatedContent(
        label, Modifier.weight(1f, fill = false), contentAlignment = Alignment.Center, label = "buttonLabel",
        transitionSpec = { (slideInVertically(tween(160)) { it / 2 } + fadeIn(tween(160))) togetherWith (slideOutVertically(tween(120)) { -it / 2 } + fadeOut(tween(120))) }
    ) { OneLineText(it, MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = if (isMain) 20.sp else 17.sp, lineHeight = if (isMain) 30.sp else 24.sp)) }
}

/** A button that is only an icon. Holding it says in words what it does. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IconAction(
    icon: ImageVector, label: String, modifier: Modifier = Modifier, tint: Color = Color.Unspecified, enabled: Boolean = true, onClick: () -> Unit
) {
    TooltipBox(TooltipDefaults.rememberPlainTooltipPositionProvider(), tooltip = { PlainTooltip { Text(label, style = MaterialTheme.typography.bodyMedium) } }, state = rememberTooltipState()) {
        IconButton(onClick = onClick, enabled = enabled, modifier = modifier.pressBounce(0.82f, stiffness = Spring.StiffnessMedium).focusRing()) {
            SwapIcon(icon, label, if (tint == Color.Unspecified) LocalContentColor.current else tint, turns = icon == Icons.Default.Bookmark || icon == Icons.Default.BookmarkBorder)
        }
    }
}

@Composable
fun SectionHeading(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier.semantics { heading() }
    )
}

/** A question and the choices that answer it, close together. */
@Composable
fun Labelled(label: String, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
        content()
    }
}

/** The outline that says: this can be pressed. For everything that opens something and is not a filled button. */
@Composable
fun Modifier.buttonFace(enabled: Boolean = true): Modifier =
    clip(ControlShape).background(controlColor).border(1.dp, if (enabled) controlLine else lineColor, ControlShape)

/** One line of a list: what it is, a note under it, and at the end a count or a sign. It is a button and looks like one. */
@Composable
fun ListRow(
    title: String, note: String?, tag: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, isMuted: Boolean = !enabled, side: Dp = 16.dp,
    start: @Composable () -> Unit, end: (@Composable () -> Unit)? = null
) {
    Row(
        modifier.fillMaxWidth().padding(horizontal = side, vertical = 4.dp).then(if (enabled) Modifier.pressBounce(0.97f, stiffness = Spring.StiffnessMedium) else Modifier).focusRing().buttonFace(enabled)
            .clickable(enabled, role = Role.Button, onClick = onClick).heightIn(min = 56.dp).padding(horizontal = 16.dp, vertical = 8.dp).testTag(tag),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        start()
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = if (isMuted) mutedText else MaterialTheme.colorScheme.onSurface)
            if (!note.isNullOrBlank()) Text(note, style = MaterialTheme.typography.bodyMedium, color = mutedText)
        }
        if (end != null) end() else if (enabled) Icon(Icons.Default.ChevronRight, contentDescription = null, tint = mutedText)
    }
}

/**
 * The label stays above the field. What is inside the empty field is only an example.
 * A [problem] stands in words under the field, and the field blinks twice when it appears.
 */
@Composable
fun TextInput(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    tag: String,
    modifier: Modifier = Modifier,
    number: Boolean = false,
    singleLine: Boolean = true,
    example: String = "",
    keyboard: KeyboardType = if (number) KeyboardType.Decimal else KeyboardType.Text,
    capitals: KeyboardCapitalization = KeyboardCapitalization.None,
    ime: ImeAction = ImeAction.Default,
    isCode: Boolean = false,
    leading: ImageVector? = null,
    clearLabel: String? = null,
    fieldModifier: Modifier = Modifier,
    problem: String? = null,
    problemTag: String = "",
    cursor: FieldCursor? = null,
    onFocus: () -> Unit = {},
    onDone: (() -> Unit)? = null
) {
    var hasFocus by remember { mutableStateOf(false) }
    val blink = remember { Animatable(1f) }
    LaunchedEffect(problem) {
        if (problem != null) repeat(2) { blink.animateTo(0.3f, tween(110)); blink.animateTo(1f, tween(110)) }
    }
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(label, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f, fill = false))
            AnimatedVisibility(hasFocus, enter = slideInHorizontally(tween(180)) { -it } + fadeIn(tween(180)), exit = slideOutHorizontally(tween(120)) { -it } + fadeOut(tween(120))) {
                Icon(Icons.Default.SouthEast, contentDescription = null, tint = accentText, modifier = Modifier.padding(start = 4.dp).size(16.dp))
            }
        }
        if (cursor == null) OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = if (example.isEmpty()) null else ({ Text(example, color = mutedText) }),
            leadingIcon = leading?.let { { Icon(it, contentDescription = null, tint = mutedText) } },
            trailingIcon = if (clearLabel == null || value.isEmpty()) null else ({ IconAction(Icons.Default.Clear, clearLabel, tint = mutedText) { onValueChange("") } }),
            singleLine = singleLine,
            isError = problem != null,
            shape = ControlShape,
            textStyle = MaterialTheme.typography.bodyLarge.let { if (isCode) it.copy(fontFamily = com.example.ui.theme.CodeFontFamily) else it },
            keyboardOptions = KeyboardOptions(capitals, keyboardType = keyboard, imeAction = ime),
            // Without an action of its own the key still closes the keyboard
            keyboardActions = onDone?.let { act -> KeyboardActions(onDone = { act() }, onSearch = { act() }) } ?: KeyboardActions.Default,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = controlColor, unfocusedContainerColor = controlColor, errorContainerColor = controlColor, errorBorderColor = dangerText,
                focusedBorderColor = EmeraldPrimary, cursorColor = EmeraldPrimary,
                unfocusedBorderColor = controlLine
            ),
            modifier = fieldModifier.fillMaxWidth().onFocusChanged { if (it.isFocused && !hasFocus) onFocus(); hasFocus = it.isFocused }.graphicsLayer { alpha = blink.value }.semantics { contentDescription = label }.testTag(tag)
        )
        else {
            val field = TextFieldValue(value, cursor.selected(value))
            OutlinedTextField(
                value = field,
                onValueChange = { cursor.selection = it.selection; if (it.text != value) onValueChange(it.text) },
                placeholder = if (example.isEmpty()) null else ({ Text(example, color = mutedText) }),
                leadingIcon = leading?.let { { Icon(it, contentDescription = null, tint = mutedText) } },
                trailingIcon = if (clearLabel == null || value.isEmpty()) null else ({ IconAction(Icons.Default.Clear, clearLabel, tint = mutedText) { onValueChange("") } }),
                singleLine = singleLine,
                isError = problem != null,
                shape = ControlShape,
                textStyle = MaterialTheme.typography.bodyLarge.let { if (isCode) it.copy(fontFamily = com.example.ui.theme.CodeFontFamily) else it },
                keyboardOptions = KeyboardOptions(capitals, keyboardType = keyboard, imeAction = ime),
                // Without an action of its own the key still closes the keyboard
                keyboardActions = onDone?.let { act -> KeyboardActions(onDone = { act() }, onSearch = { act() }) } ?: KeyboardActions.Default,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = controlColor, unfocusedContainerColor = controlColor, errorContainerColor = controlColor, errorBorderColor = dangerText,
                    focusedBorderColor = EmeraldPrimary, cursorColor = EmeraldPrimary,
                    unfocusedBorderColor = controlLine
                ),
                modifier = fieldModifier.fillMaxWidth().onFocusChanged { if (it.isFocused && !hasFocus) onFocus(); hasFocus = it.isFocused }.graphicsLayer { alpha = blink.value }.semantics { contentDescription = label }.testTag(tag)
            )
        }
        if (problem != null) Text(problem, style = MaterialTheme.typography.bodyMedium, color = dangerText, modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }.testTag(problemTag))
    }
}

/** Where the writing goes on in a field, for keys on the page that put in a sign there. */
class FieldCursor {
    var selection by mutableStateOf<TextRange?>(null)

    fun selected(text: String): TextRange = (selection ?: TextRange(text.length)).let { TextRange(it.start.coerceIn(0, text.length), it.end.coerceIn(0, text.length)) }
}

/** Finds while typing. An empty field offers the last three searches made at this place. */
@Composable
fun SearchBar(value: String, onValueChange: (String) -> Unit, label: String, example: String, clearLabel: String, tag: String, modifier: Modifier = Modifier) {
    val prefs = LocalContext.current.let { context -> remember { context.getSharedPreferences("recent_searches", android.content.Context.MODE_PRIVATE) } }
    val focus = LocalFocusManager.current
    var recent by remember { mutableStateOf(prefs.getString(tag, "").orEmpty().split('\n').filter { it.isNotBlank() }) }
    fun keep() {
        val word = value.trim()
        if (word.length < 2) return
        recent = (listOf(word) + recent.filterNot { it.equals(word, ignoreCase = true) }).take(3)
        prefs.edit().putString(tag, recent.joinToString("\n")).apply()
    }
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextInput(
            value, onValueChange, label, tag, example = example, ime = ImeAction.Search, leading = Icons.Default.Search, clearLabel = clearLabel,
            fieldModifier = Modifier.onFocusChanged { if (!it.hasFocus) keep() }
        ) { keep(); focus.clearFocus() }
        if (value.isEmpty() && recent.isNotEmpty()) {
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) { recent.forEach { word -> ChoiceChip(word, false, "recent_$word") { onValueChange(word) } } }
        }
    }
}

/** Two or three views of the same page. The highlight slides over and stretches on its way. */
@Composable
fun SlidingTabs(tabs: List<Pair<String, String>>, chosen: Int, modifier: Modifier = Modifier, onChoose: (Int) -> Unit) {
    Surface(shape = ControlShape, color = controlColor, border = cardBorder, modifier = modifier.fillMaxWidth()) {
        BoxWithConstraints(Modifier.padding(4.dp).height(48.dp)) {
            val width = maxWidth / tabs.size
            var before by remember { mutableStateOf(chosen) }
            val goesRight = chosen >= before
            LaunchedEffect(chosen) { before = chosen }
            val fast = spring<androidx.compose.ui.unit.Dp>(0.85f, 700f)
            val slow = spring<androidx.compose.ui.unit.Dp>(0.85f, 300f)
            val left by animateDpAsState(width * chosen, if (goesRight) slow else fast, label = "tabLeft")
            val right by animateDpAsState(width * (chosen + 1), if (goesRight) fast else slow, label = "tabRight")
            Box(Modifier.offset(x = left).width((right - left).coerceAtLeast(0.dp)).fillMaxHeight().clip(ControlShape).background(brandFill))
            Row(Modifier.selectableGroup()) {
                tabs.forEachIndexed { index, (label, tag) ->
                    Box(
                        Modifier.weight(1f).fillMaxHeight().focusRing(ControlShape).clip(ControlShape).selectable(index == chosen, role = Role.Tab) { onChoose(index) }.testTag(tag).padding(horizontal = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        OneLineText(label, MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = if (index == chosen) onBrand else MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }
    }
}

/** An important number that counts to its new value. */
@Composable
fun CountingText(value: Int, style: TextStyle, modifier: Modifier = Modifier, color: Color = Color.Unspecified) {
    val shown by animateIntAsState(value, tween(400), label = "count")
    Text("$shown", modifier, color, style = style.tabular)
}

/** A value to feel, not to type. What is chosen stands next to the name while sliding. */
@Composable
fun ValueSlider(label: String, valueText: String, value: Float, range: ClosedFloatingPointRange<Float>, steps: Int, tag: String, modifier: Modifier = Modifier, ink: Color = Color.Unspecified, onChange: (Float) -> Unit) {
    Column(modifier) {
        Row(Modifier.fillMaxWidth()) {
            Text(label, style = MaterialTheme.typography.bodyLarge, color = ink, modifier = Modifier.weight(1f).alignByBaseline())
            Text(valueText, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold).tabular, color = ink, modifier = Modifier.alignByBaseline())
        }
        Slider(
            value = value, onValueChange = onChange, valueRange = range, steps = steps,
            colors = SliderDefaults.colors(
                thumbColor = brandFill, activeTrackColor = brandFill, inactiveTrackColor = lineColor, activeTickColor = Color.Transparent, inactiveTickColor = Color.Transparent
            ),
            modifier = Modifier.semantics { contentDescription = label; stateDescription = valueText }.testTag(tag)
        )
    }
}

/** A short list in order, like the hours of a day. It snaps, and a tap on a neighbour works too. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun WheelPicker(values: List<String>, chosen: Int, tag: String, modifier: Modifier = Modifier, onChoose: (Int) -> Unit) {
    val list = rememberLazyListState(chosen)
    val scope = rememberCoroutineScope()
    val haptics = LocalHapticFeedback.current
    val choose by rememberUpdatedState(onChoose)
    val centre by remember {
        derivedStateOf {
            val layout = list.layoutInfo
            val middle = (layout.viewportStartOffset + layout.viewportEndOffset) / 2
            layout.visibleItemsInfo.minByOrNull { abs(it.offset + it.size / 2 - middle) }?.index ?: chosen
        }
    }
    LaunchedEffect(list) {
        snapshotFlow { centre }.distinctUntilChanged().drop(1).collect {
            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            choose(it)
        }
    }
    Box(modifier.fillMaxWidth().height(144.dp), contentAlignment = Alignment.Center) {
        Box(Modifier.fillMaxWidth().height(48.dp).clip(ControlShape).background(brandFill.copy(alpha = 0.16f)).border(1.dp, brandFill, ControlShape))
        LazyColumn(
            state = list, contentPadding = PaddingValues(vertical = 48.dp), flingBehavior = rememberSnapFlingBehavior(list),
            horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().selectableGroup().testTag(tag)
        ) {
            items(values.size) { index ->
                val isChosen = index == centre
                Box(
                    Modifier.fillMaxWidth().height(48.dp).selectable(isChosen, role = Role.RadioButton) { scope.launch { list.animateScrollToItem(index) } }.testTag("${tag}_$index"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        values[index], style = MaterialTheme.typography.titleLarge.tabular,
                        color = if (isChosen) MaterialTheme.colorScheme.onSurface else mutedText, modifier = Modifier.graphicsLayer { alpha = if (isChosen) 1f else 0.7f }
                    )
                }
            }
        }
    }
}

class MenuAction(val icon: ImageVector, val label: String, val tag: String, val isDanger: Boolean = false, val onClick: () -> Unit)

/** Tap opens, holding shows the menu. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun Modifier.tapOrHold(holdLabel: String, enabled: Boolean = true, onHold: () -> Unit, onTap: () -> Unit): Modifier {
    val haptics = LocalHapticFeedback.current
    return combinedClickable(enabled = enabled, role = Role.Button, onLongClickLabel = holdLabel, onLongClick = {
        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        onHold()
    }, onClick = onTap)
}

/** What can be done with the thing that was held. Removing is always last and in red. */
@Composable
fun ContextMenu(isOpen: Boolean, onDismiss: () -> Unit, actions: List<MenuAction>) {
    DropdownMenu(isOpen, onDismiss, Modifier.behindGlass(strength = 0.35f), shape = ControlShape, containerColor = popupColor) {
        actions.sortedBy { it.isDanger }.forEach { action ->
            val ink = if (action.isDanger) dangerText else MaterialTheme.colorScheme.onSurface
            DropdownMenuItem(
                text = { Text(action.label, style = MaterialTheme.typography.bodyLarge, color = ink) },
                leadingIcon = { Icon(action.icon, contentDescription = null, tint = ink) },
                onClick = { onDismiss(); action.onClick() },
                modifier = Modifier.testTag(action.tag)
            )
        }
    }
}

@Composable
fun FormDialog(
    title: String,
    saveLabel: String,
    cancelLabel: String,
    canSave: Boolean,
    onSave: () -> Unit,
    onDismiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    PopupCard(
        onDismiss = onDismiss,
        actions = {
            PrimaryButton(saveLabel, null, "dialog_save", Modifier.fillMaxWidth(), enabled = canSave, onClick = onSave)
            QuietButton(cancelLabel, "dialog_cancel", Modifier.fillMaxWidth(), onClick = onDismiss)
        }
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.semantics { heading() })
        Column(verticalArrangement = Arrangement.spacedBy(16.dp), content = content)
    }
}

/** One clear question before something is lost. The safe answer is the big one. */
@Composable
fun DangerDialog(title: String, text: String, dangerLabel: String, safeLabel: String, onDanger: () -> Unit, onDismiss: () -> Unit) {
    PopupCard(
        onDismiss = onDismiss,
        actions = {
            PrimaryButton(safeLabel, null, "danger_cancel", Modifier.fillMaxWidth(), onClick = onDismiss)
            QuietButton(dangerLabel, "danger_confirm", Modifier.fillMaxWidth().padding(top = 8.dp), isDanger = true, onClick = onDanger)
        }
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.semantics { heading() })
        Text(text, style = MaterialTheme.typography.bodyLarge, color = mutedText)
    }
}
