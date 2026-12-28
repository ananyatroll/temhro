package com.example.ui.components

import androidx.compose.foundation.ScrollState
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.layout.onPlaced
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.foundation.border
import androidx.compose.ui.geometry.Rect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.ui.theme.accentText
import com.example.ui.theme.EmeraldPrimary
import androidx.compose.material3.LocalContentColor
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.animation.core.Animatable
import androidx.compose.ui.graphics.luminance
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ChevronRight
import com.example.ui.theme.LabelShape
import android.app.Activity
import android.content.ContextWrapper
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lock
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontStyle
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldLight
import com.example.ui.theme.IndigoSecondary
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.theme.isDarkSurface
import com.example.ui.theme.mutedText

/** "{name}, you know 3 cards" with the student's name, or "You know 3 cards" when there is none. */
fun personal(text: String, name: String): String =
    if (name.isNotBlank()) text.replace("{name}", name.trim().substringBefore(' '))
    else text.replace(Regex("""\{name\}[,፣]\s*"""), "").replaceFirstChar { it.uppercase() }

/** Subject names end in a course code ("General Physics – PHYS 1011") that is too long for a title. */
val String.withoutCourseCode: String get() = substringBefore(" – ")

/** The top of every page, on the page's own colour: the way back, the title, and how far this student is. */
@Composable
fun TopBar(
    title: String?,
    onBack: () -> Unit,
    backLabel: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    progress: Float? = null,
    backTag: String = "study_page_back",
    crumbs: List<Crumb> = emptyList(),
    surface: Color = Color.Transparent,
    isClear: Boolean = false, // [surface] is then already drawn by the page, and only decides the colour of the clock
    ink: Color = MaterialTheme.colorScheme.onSurface,
    note: Color = mutedText,
    actions: @Composable RowScope.() -> Unit = {}
) {
    @Composable
    fun Title(modifier: Modifier) {
        Column(modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                title.orEmpty(), style = MaterialTheme.typography.headlineLarge, maxLines = 2, overflow = TextOverflow.Ellipsis,
                modifier = Modifier.semantics { heading() }
            )
            if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = note, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
    Surface(color = if (isClear) Color.Transparent else surface, contentColor = ink, modifier = modifier.fillMaxWidth().underStatusBar(surface, isClear)) {
        Column(Modifier.padding(top = if (crumbs.isEmpty()) 12.dp else 4.dp, bottom = 8.dp)) {
            Row(Modifier.padding(horizontal = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                IconAction(Icons.AutoMirrored.Filled.ArrowBack, backLabel, modifier = Modifier.testTag(backTag), onClick = onBack)
                if (crumbs.isEmpty()) Title(Modifier.weight(1f).padding(horizontal = 4.dp)) else Breadcrumbs(crumbs, note, Modifier.weight(1f))
                actions()
            }
            if (crumbs.isNotEmpty() && title != null) Title(Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 4.dp))
            if (progress != null) {
                LiquidBar(progress, EmeraldPrimary, note.copy(alpha = 0.25f), Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 8.dp).height(4.dp))
            }
        }
    }
}

/** Views of one list, such as the grades. The chosen one is underlined, and the line draws itself in like ink. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun UnderlineTabs(tabs: List<Pair<String, String>>, chosen: Int, modifier: Modifier = Modifier, onChoose: (Int) -> Unit) {
    val color = accentText
    val density = LocalDensity.current.density
    val places = remember(tabs.size) { mutableStateMapOf<Int, ClosedFloatingPointRange<Float>>() }
    val left = remember { Animatable(0f) }
    val right = remember { Animatable(0f) }
    val goal = places[chosen]
    LaunchedEffect(goal) {
        if (goal == null) return@LaunchedEffect
        if (right.value == 0f) { // first there is nothing to flow from
            left.snapTo(goal.start)
            right.snapTo(goal.endInclusive)
        }
        // The end in front is quicker, so the line stretches on its way and draws together again
        launch { left.animateTo(goal.start, if (goal.start < left.value) frontSpring else backSpring) }
        launch { right.animateTo(goal.endInclusive, if (goal.endInclusive > right.value) frontSpring else backSpring) }
    }
    Row(
        modifier.fillMaxWidth().bounces(false).horizontalScroll(rememberScrollState()).drawBehind {
            val y = size.height - 6.dp.toPx()
            val wide = places[chosen]?.let { it.endInclusive - it.start } ?: return@drawBehind
            val thick = 2.dp.toPx()
            fun end(from: Float) = Rect(from, y - thick, from + minOf(wide, right.value - left.value), y + thick)
            if (right.value > left.value) drawPath(flowPath(end(left.value), end(right.value - minOf(wide, right.value - left.value)), thick, thick), color)
        }.padding(horizontal = 8.dp).selectableGroup()
    ) {
        tabs.forEachIndexed { index, (label, tag) ->
            val isChosen = index == chosen
            val source = remember { MutableInteractionSource() }
            val place = remember { BringIntoViewRequester() }
            LaunchedEffect(isChosen) { if (isChosen) place.bringIntoView() }
            Box(
                Modifier.onPlaced { val inset = 12.dp.value * density; val x = it.positionInParent().x + 8.dp.value * density; places[index] = (x + inset)..(x + it.size.width - inset) }.bringIntoViewRequester(place).focusRing(LabelShape).water(source, glassUnder(color), shape = LabelShape, ink = color, rim = 0.6f, bare = true).selectable(isChosen, source, null, role = Role.Tab) { onChoose(index) }
                    .heightIn(min = 48.dp).padding(horizontal = 12.dp).testTag(tag),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    label, style = MaterialTheme.typography.titleSmall.copy(fontWeight = if (isChosen) FontWeight.Bold else FontWeight.Medium), maxLines = 1,
                    color = if (isChosen) color else mutedText,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}

class Crumb(val label: String, val onClick: () -> Unit)

/** The way back through the levels, like "EUEE prep > Biology". It fills the empty space beside the back arrow. */
@Composable
private fun Breadcrumbs(crumbs: List<Crumb>, color: Color, modifier: Modifier) {
    // When not everything fits, the end is what tells where the student is, so the levels before it are shortened
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        crumbs.forEachIndexed { index, crumb ->
            if (index > 0) Icon(Icons.Default.ChevronRight, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
            val source = remember { MutableInteractionSource() }
            Box(
                (if (index < crumbs.lastIndex) Modifier.weight(1f, fill = false) else Modifier).focusRing(LabelShape).clip(LabelShape).clickable(source, null, role = Role.Button, onClick = crumb.onClick).heightIn(min = 48.dp).padding(horizontal = 8.dp).testTag("crumb_$index"),
                contentAlignment = Alignment.Center
            ) { Text(crumb.label, style = MaterialTheme.typography.bodyMedium, color = color, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.dripUnderline(source, color)) }
        }
    }
}

@Composable
fun StudyCard(modifier: Modifier = Modifier, borderColor: Color? = null, content: @Composable ColumnScope.() -> Unit) {
    GlassCard(modifier.fillMaxWidth(), border = borderColor?.let { BorderStroke(1.dp, it) }) { Column(Modifier.padding(16.dp), content = content) }
}

private val LocalChipScroll = compositionLocalOf<ScrollState?> { null }

/** A row of choices that scrolls sideways when it does not fit. */
@Composable
fun ChipRow(modifier: Modifier = Modifier, content: @Composable RowScope.() -> Unit) {
    val scroll = rememberScrollState()
    CompositionLocalProvider(LocalChipScroll provides scroll) { TakingTurns {
        Row(
            modifier.fillMaxWidth().bounces(false).horizontalScroll(scroll).padding(horizontal = if (LocalOnSurface.current) 0.dp else 16.dp).selectableGroup(), // a card has its own edge
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            content = content
        )
    } }
}

/** The line runs through the words from left to right. */
@Composable
fun Modifier.struck(isStruck: Boolean): Modifier {
    val drawn = remember { Animatable(0f) }
    val color = LocalContentColor.current
    LaunchedEffect(isStruck) { drawn.animateTo(if (isStruck) 1f else 0f, tween(240)) }
    return drawWithContent {
        drawContent()
        if (drawn.value > 0f) drawLine(color, Offset(0f, size.height / 2), Offset(size.width * drawn.value, size.height / 2), 1.5.dp.toPx())
    }
}

/** A choice that is [takenReason] is struck through and says why. */
@Composable
fun ChoiceChip(label: String, selected: Boolean, tag: String = "", takenReason: String? = null, onClick: () -> Unit) {
    // The chosen one may start outside the screen. Only its own row moves: a request to be seen would also scroll the page down to it.
    val scroll = LocalChipScroll.current
    val place = remember { mutableStateOf<ClosedFloatingPointRange<Float>?>(null) }
    LaunchedEffect(selected) {
        if (!selected || scroll == null) return@LaunchedEffect
        val at = snapshotFlow { place.value }.filterNotNull().first()
        if (at.start < scroll.value) scroll.animateScrollTo(at.start.toInt())
        else if (at.endInclusive > scroll.value + scroll.viewportSize) scroll.animateScrollTo((at.endInclusive - scroll.viewportSize).toInt())
    }
    ChoiceButton(
        selected, tag, onClick, Modifier.onPlaced { val start = it.positionInParent().x; place.value = start..start + it.size.width }, enabled = takenReason == null, role = Role.Tab,
        look = when { takenReason != null -> ChoiceLooks.off; selected -> ChoiceLooks.picked; else -> ChoiceLooks.idle }
    ) {
        Box(Modifier.heightIn(min = 48.dp).padding(horizontal = 16.dp), contentAlignment = Alignment.Center) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(label, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), maxLines = 1, modifier = Modifier.struck(takenReason != null))
                if (takenReason != null) Text(takenReason, style = MaterialTheme.typography.titleSmall, maxLines = 1)
            }
        }
    }
}

class PickerOption(val id: String, val label: String, val shortLabel: String = label)

/** A small button that shows the choice; the whole list opens only when it is tapped. */
@Composable
fun Picker(title: String, options: List<PickerOption>, chosen: String, tag: String, modifier: Modifier = Modifier, onChoose: (String) -> Unit) {
    var isOpen by rememberSaveable { mutableStateOf(false) }
    var place by remember { mutableStateOf<Rect?>(null) }
    val current = options.firstOrNull { it.id == chosen } ?: options.first()
    val source = remember { MutableInteractionSource() }
    Row(
        modifier.focusRing(LabelShape).clickable(source, null, role = Role.DropdownList, onClickLabel = title) { isOpen = true }
            .onGloballyPositioned { place = it.boundsOnScreen() }
            .heightIn(min = 48.dp).padding(vertical = 4.dp)
            .water(source, controlColor, controlLine, LabelShape, light = 1f).padding(start = 12.dp, end = 4.dp).testTag(tag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            current.shortLabel, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f)
        )
        Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = mutedText)
    }
    if (isOpen) PopupCard(onDismiss = { isOpen = false }, growsFrom = place) {
        val close = LocalClose.current
        Text(title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
        Column(Modifier.selectableGroup()) {
            options.forEach { option ->
                val isChosen = option.id == current.id
                Row(
                    Modifier.fillMaxWidth().focusRing(LabelShape).clip(LabelShape).selectable(isChosen, role = Role.RadioButton) { close { isOpen = false; onChoose(option.id) } }
                        .heightIn(min = 48.dp).padding(horizontal = 8.dp, vertical = 8.dp).testTag("${tag}_${option.id}"),
                    horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        option.label, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = if (isChosen) FontWeight.Bold else FontWeight.Normal),
                        color = if (isChosen) accentText else MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f)
                    )
                    if (isChosen) Icon(Icons.Default.Check, contentDescription = null, tint = accentText)
                }
            }
        }
    }
}

@Composable
fun EmptyStudyPage(text: String, icon: ImageVector, modifier: Modifier = Modifier, action: String? = null, onAction: () -> Unit = {}) {
    Column(
        modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(icon, contentDescription = null, tint = mutedText, modifier = Modifier.size(48.dp))
        Text(text, style = MaterialTheme.typography.bodyLarge, color = mutedText, textAlign = TextAlign.Center)
        if (action != null) PrimaryButton(action, null, "empty_action", Modifier.padding(top = 8.dp), onClick = onAction)
    }
}

/** The slanted, heavy title of the main pages. */
@Composable
fun PageTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        style = MaterialTheme.typography.displayLarge.copy(fontStyle = FontStyle.Italic),
        color = if (isDarkSurface) Color.White else IndigoSecondary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier.semantics { heading() }
    )
}

/** A year or a semester: its name on a ribbon, a line, and an arrow that folds away what is under it. */
@Composable
fun FoldingTitle(
    title: String,
    note: String,
    isOpen: Boolean,
    stateLabel: String,
    tag: String,
    lockedLabel: String? = null,
    onToggle: () -> Unit
) {
    val turn by animateFloatAsState(if (isOpen) 180f else 0f, tween(200), label = "fold")
    Row(
        Modifier.fillMaxWidth().waterButton(onClick = onToggle).heightIn(min = 48.dp).testTag(tag)
            .semantics { heading(); stateDescription = stateLabel }.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f))
        if (lockedLabel != null) Icon(Icons.Default.Lock, contentDescription = lockedLabel, tint = mutedText, modifier = Modifier.size(16.dp))
        Text(note, style = MaterialTheme.typography.bodyMedium, color = mutedText, textAlign = TextAlign.End, modifier = Modifier.widthIn(max = 140.dp))
        Icon(Icons.Default.ExpandMore, contentDescription = null, tint = mutedText, modifier = Modifier.rotate(turn))
    }
}

/** A few words about something. Not a button. */
@Composable
fun GoldBadge(text: String) {
    Surface(
        shape = LabelShape,
        color = if (isDarkSurface) Color(0xFF78350F).copy(alpha = 0.6f) else GoldLight,
        contentColor = if (isDarkSurface) GoldLight else Color(0xFF92400E),
        border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f))
    ) { Text(text, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) }
}

/** Carries the page's colour up behind the clock and battery, and keeps those icons readable on it. */
@Composable
fun Modifier.underStatusBar(color: Color, isClear: Boolean = false): Modifier {
    val view = LocalView.current
    val height = WindowInsets.statusBars.getTop(LocalDensity.current).toFloat()
    val isDark = isDarkSurface
    val isLightPage = if (color.alpha == 0f) !isDark else color.luminance() > 0.5f
    DisposableEffect(view, isDark, isLightPage) {
        val window = generateSequence(view.context) { (it as? ContextWrapper)?.baseContext }.filterIsInstance<Activity>().firstOrNull()?.window
        val bars = window?.let { WindowCompat.getInsetsController(it, view) }
        bars?.isAppearanceLightStatusBars = isLightPage
        onDispose { bars?.isAppearanceLightStatusBars = !isDark }
    }
    return if (isClear) this else drawBehind { drawRect(color, Offset(0f, -height), Size(size.width, height + 1f)) }
}

/** A question that matters to few students, so its answers open only on request. */
@Composable
fun FoldingQuestion(text: String, isOpen: Boolean, stateLabel: String, tag: String, onToggle: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().waterButton(onClick = onToggle).heightIn(min = 48.dp).testTag(tag).padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        SwapIcon(if (isOpen) Icons.Default.ExpandLess else Icons.Default.ExpandMore, stateLabel, mutedText)
    }
}
