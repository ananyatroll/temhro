package com.example.ui.components

import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ChevronRight
import com.example.ui.theme.onBrand
import com.example.ui.theme.LabelShape
import com.example.ui.theme.CardShape
import com.example.ui.theme.ControlShape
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
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.screens.packageLook
import com.example.ui.theme.brandFill
import com.example.ui.theme.isDarkSurface
import com.example.ui.theme.mutedText

/** "{name}, you know 3 cards" with the student's name, or "You know 3 cards" when there is none. */
fun personal(text: String, name: String): String =
    if (name.isNotBlank()) text.replace("{name}", name.trim().substringBefore(' '))
    else text.replace(Regex("""\{name\}[,፣]\s*"""), "").replaceFirstChar { it.uppercase() }

/** Subject names end in a course code ("General Physics – PHYS 1011") that is too long for a title. */
val String.withoutCourseCode: String get() = substringBefore(" – ")

val cardColor: Color
    @Composable get() = if (isDarkSurface) Color(0xFF131926) else Color.White

val lineColor: Color
    @Composable get() = if (isDarkSurface) Color(0xFF334155) else Color(0xFFE2E8F0)

/** The top of every study page: the package's icon, the subject, and how far this student is. */
@Composable
fun TopBar(
    title: String,
    packageId: String,
    onBack: () -> Unit,
    backLabel: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    courseName: String? = null,
    icon: ImageVector? = null,
    progress: Float? = null,
    backTag: String = "study_page_back",
    crumbs: List<Crumb> = emptyList(),
    actions: @Composable RowScope.() -> Unit = {}
) {
    val look = packageLook(packageId)
    val shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
    Surface(
        color = brandFill,
        contentColor = onBrand,
        shape = shape,
        modifier = modifier.fillMaxWidth().underStatusBar(brandFill)
    ) {
        Column(Modifier.padding(start = 4.dp, end = 4.dp, top = 4.dp, bottom = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconAction(Icons.AutoMirrored.Filled.ArrowBack, backLabel, modifier = Modifier.testTag(backTag), onClick = onBack)
                Breadcrumbs(crumbs, Modifier.weight(1f))
                actions()
            }
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                HeaderIcon(courseName, icon ?: look.icon)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        title,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.semantics { heading() }
                    )
                    if (subtitle != null) {
                        Text(subtitle, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
            if (progress != null) {
                val shown by animateFloatAsState(progress.coerceIn(0f, 1f), tween(400), label = "studyProgress")
                LinearProgressIndicator(
                    progress = { shown },
                    modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 16.dp).height(8.dp),
                    color = onBrand,
                    trackColor = onBrand.copy(alpha = 0.3f),
                    strokeCap = StrokeCap.Round,
                    drawStopIndicator = {}
                )
            }
        }
    }
}

class Crumb(val label: String, val onClick: () -> Unit)

/** The way back through the levels, like "EUEE prep > Biology". It fills the empty space beside the back arrow. */
@Composable
private fun Breadcrumbs(crumbs: List<Crumb>, modifier: Modifier) {
    Row(modifier.horizontalScroll(rememberScrollState()), verticalAlignment = Alignment.CenterVertically) {
        crumbs.forEachIndexed { index, crumb ->
            if (index > 0) Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(16.dp))
            Box(
                Modifier.focusRing(LabelShape).clip(LabelShape).clickable(role = Role.Button, onClick = crumb.onClick).heightIn(min = 48.dp).padding(horizontal = 8.dp).testTag("crumb_$index"),
                contentAlignment = Alignment.Center
            ) { Text(crumb.label, style = MaterialTheme.typography.bodyMedium, maxLines = 1) }
        }
    }
}

@Composable
fun StudyCard(modifier: Modifier = Modifier, borderColor: Color? = null, content: @Composable ColumnScope.() -> Unit) {
    Surface(shape = CardShape, color = glassColor, border = borderColor?.let { BorderStroke(1.dp, it) } ?: glassBorder, modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), content = content)
    }
}

/** A row of choices that scrolls sideways when it does not fit. */
@Composable
fun ChipRow(modifier: Modifier = Modifier, content: @Composable RowScope.() -> Unit) {
    Row(
        modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp).selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        content = content
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ChoiceChip(label: String, selected: Boolean, color: Color, tag: String = "", onClick: () -> Unit) {
    // The chosen one may start outside the screen
    val place = remember { BringIntoViewRequester() }
    LaunchedEffect(selected) { if (selected) place.bringIntoView() }
    Surface(
        shape = CardShape,
        color = if (selected) color else glassColor,
        contentColor = if (selected) onBrand else MaterialTheme.colorScheme.onSurface,
        border = if (selected) BorderStroke(1.dp, color) else glassBorder,
        modifier = Modifier
            .bringIntoViewRequester(place)
            .focusRing(CardShape)
            .clip(CardShape)
            .selectable(selected, role = Role.Tab, onClick = onClick)
            .testTag(tag)
    ) {
        Box(Modifier.heightIn(min = 48.dp).padding(horizontal = 16.dp), contentAlignment = Alignment.Center) {
            Text(label, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), maxLines = 1)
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
    color: Color = brandFill,
    lockedLabel: String? = null,
    onToggle: () -> Unit
) {
    val turn by animateFloatAsState(if (isOpen) 180f else 0f, tween(200), label = "fold")
    Row(
        Modifier.fillMaxWidth().focusRing().clip(ControlShape).clickable(role = Role.Button, onClick = onToggle).heightIn(min = 48.dp).testTag(tag)
            .semantics { heading(); stateDescription = stateLabel },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(shape = LabelShape, color = if (lockedLabel != null) Color(0xFF475569) else color, contentColor = onBrand) {
            Text(title, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
        }
        Spacer(Modifier.weight(1f))
        if (lockedLabel != null) Icon(Icons.Default.Lock, contentDescription = lockedLabel, tint = mutedText, modifier = Modifier.size(16.dp))
        Text(note, style = MaterialTheme.typography.bodyMedium, color = mutedText)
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

/** Carries the header's colour up behind the clock and battery, and makes those icons white. */
@Composable
fun Modifier.underStatusBar(color: Color): Modifier {
    val view = LocalView.current
    val height = WindowInsets.statusBars.getTop(LocalDensity.current).toFloat()
    val isDark = isDarkSurface
    DisposableEffect(view, isDark) {
        val window = generateSequence(view.context) { (it as? ContextWrapper)?.baseContext }.filterIsInstance<Activity>().firstOrNull()?.window
        val bars = window?.let { WindowCompat.getInsetsController(it, view) }
        bars?.isAppearanceLightStatusBars = false
        onDispose { bars?.isAppearanceLightStatusBars = !isDark }
    }
    return drawBehind { drawRect(color, Offset(0f, -height), Size(size.width, height + 1f)) }
}

/** A question that matters to few students, so its answers open only on request. */
@Composable
fun FoldingQuestion(text: String, isOpen: Boolean, stateLabel: String, tag: String, onToggle: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().focusRing().clip(ControlShape).clickable(role = Role.Button, onClick = onToggle).heightIn(min = 48.dp).testTag(tag),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        SwapIcon(if (isOpen) Icons.Default.ExpandLess else Icons.Default.ExpandMore, stateLabel, mutedText)
    }
}
