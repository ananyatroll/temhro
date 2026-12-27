package com.example.ui.screens

import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.semantics.heading
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.LocalContentColor
import com.example.ui.components.lineColor
import com.example.ui.components.waterButton
import com.example.ui.components.FieldCursor
import androidx.compose.ui.text.TextRange
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import android.content.Context
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.tools.math.Formula
import com.example.ui.tools.math.convert
import com.example.ui.tools.math.formulaFrom
import com.example.ui.tools.math.numberText
import com.example.ui.tools.math.unitKinds
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.pow

// The 2nd key swaps the two top rows, so one keypad reaches the advanced functions too
private val firstFunctionRows = listOf(
    listOf("sin", "cos", "tan", "ln", "log"),
    listOf("sin⁻¹", "cos⁻¹", "tan⁻¹", "√", "^")
)
private val secondFunctionRows = listOf(
    listOf("sinh", "cosh", "tanh", "eˣ", "logₙ"),
    listOf("nCr", "nPr", "∛", ",", "mod")
)
private val baseRows = listOf(
    listOf("π", "e", "x!", "(", ")"),
    listOf("7", "8", "9", "⌫", "C"),
    listOf("4", "5", "6", "×", "÷"),
    listOf("1", "2", "3", "+", "−"),
    listOf("0", ".", "%", "Ans", "=")
)
private val functions = setOf("sin", "cos", "tan", "ln", "log", "sin⁻¹", "cos⁻¹", "tan⁻¹", "√", "sinh", "cosh", "tanh")
private val betweenTwo = setOf("+", "−", "×", "÷", "^", "x!", "%")

/** What a key puts into the line. Most keys put themselves; a function also opens its bracket. */
private fun tokenFor(key: String): String = when (key) {
    in functions -> "$key("
    "eˣ" -> "exp("
    "logₙ" -> "logb("
    "nCr" -> "ncr("
    "nPr" -> "npr("
    "mod" -> "mod("
    "∛" -> "∛("
    "x!" -> "!"
    else -> key
}

/** One tool for everything with numbers: the sums, the graphs and the units. Each keeps what was typed while another is open. */
@Composable
fun MathScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    Column(Modifier.fillMaxSize().studyPage().testTag("math_screen")) {
        TopBar(TranslationManager.get("tool_calculator", lang), onBack, TranslationManager.get("btn_back", lang))
        Column(Modifier.fillMaxSize().bounces().verticalScroll(rememberScrollState()).padding(16.dp).widthIn(max = 560.dp).align(Alignment.CenterHorizontally)) { MathTools(lang) }
    }
}

/** The same tool on top of a page that is being studied. */
@Composable
fun MathPopup(viewModel: StudyViewModel, onClose: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(TranslationManager.get("tool_calculator", lang), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.weight(1f).semantics { heading() })
        IconAction(Icons.Default.Close, TranslationManager.get("btn_close_panel", lang), modifier = Modifier.testTag("math_close"), tint = mutedText, onClick = onClose)
    }
    MathTools(lang)
}

@Composable
private fun MathTools(lang: String) {
    fun t(key: String) = TranslationManager.get(key, lang)
    var tab by rememberSaveable { mutableIntStateOf(0) }
    val kept = rememberSaveableStateHolder()
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SlidingTabs(listOf(t("math_calc") to "math_calc", t("tool_graph") to "math_graph", t("math_units") to "math_units"), tab) { tab = it }
        StepSlider(tab, { it }) { shown ->
            kept.SaveableStateProvider(shown) { when (shown) { 0 -> Calculator(::t); 1 -> Graph(::t); else -> Units(::t) } }
        }
    }
}

@Composable
private fun Calculator(t: (String) -> String) {
    // Each key is one piece, so one tap on ⌫ takes away a whole "sin("
    var pieces by rememberSaveable { mutableStateOf(listOf<String>()) }
    var answer by rememberSaveable { mutableDoubleStateOf(0.0) }
    var isDone by rememberSaveable { mutableStateOf(false) }
    // What "Ans" was in the line on the screen; after "=" it is already the new answer
    var answerInLine by rememberSaveable { mutableDoubleStateOf(0.0) }
    var inDegrees by rememberSaveable { mutableStateOf(true) }

    val typed = pieces.joinToString("")
    val result = remember(typed, inDegrees, answer, isDone) { if (isDone) answer else formulaFrom(typed, inDegrees, answer)?.at(0.0) }

    val context = LocalContext.current
    val store = remember { context.getSharedPreferences("calculator", Context.MODE_PRIVATE) }
    // Past sums, newest first, each kept as "line\u0001value" so the value comes back exactly
    var history by rememberSaveable { mutableStateOf(store.getString("history", "")!!.split("\n").filter { it.isNotBlank() }) }
    var second by rememberSaveable { mutableStateOf(false) }

    fun saveHistory(entry: String) {
        history = (listOf(entry) + history).take(30)
        store.edit().putString("history", history.joinToString("\n")).apply()
    }

    fun changeLine() {
        if (isDone) answer = answerInLine
        isDone = false
    }

    fun press(key: String) {
        when (key) {
            "C" -> { pieces = emptyList(); isDone = false }
            "⌫" -> { pieces = pieces.dropLast(1); changeLine() }
            "=" -> if (!isDone && result != null && result.isFinite()) {
                saveHistory("$typed\u0001$result")
                answerInLine = answer; answer = result; isDone = true
            }
            else -> {
                // After "=" a sign goes on with the answer, and anything else starts again
                val before = if (!isDone) pieces else if (key in betweenTwo) listOf("Ans") else emptyList()
                pieces = before + tokenFor(key)
                isDone = false
            }
        }
    }

    // A past sum goes back in as Ans, ready to carry on with
    fun reuse(value: Double) {
        answer = value; answerInLine = value; pieces = listOf("Ans"); isDone = false
    }

    Column(Modifier.testTag("calculator_screen"), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        StudyCard {
            val scroll = rememberScrollState()
            LaunchedEffect(scroll) { snapshotFlow { scroll.maxValue }.collect { scroll.scrollTo(it) } }
            Row(Modifier.fillMaxWidth().bounces(false).horizontalScroll(scroll, reverseScrolling = false), horizontalArrangement = Arrangement.End) {
                LiquidText(typed.ifEmpty { "0" }, MaterialTheme.typography.titleLarge.tabular, color = mutedText, modifier = Modifier.testTag("calc_typed"))
            }
            val shown = when {
                typed.isEmpty() -> ""
                result == null -> "" // still typing
                !result.isFinite() -> t("calc_no_answer")
                else -> "= " + numberText(result)
            }
            Row(Modifier.fillMaxWidth().heightIn(min = 40.dp).bounces(false).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
                LiquidText(
                    shown, MaterialTheme.typography.displayLarge.tabular, color = if (isDone) accentText else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.testTag("calc_result").semantics { if (isDone) liveRegion = LiveRegionMode.Polite }
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ChoiceChip(t("calc_degrees"), inDegrees, "calc_degrees") { if (!inDegrees) { inDegrees = true; changeLine() } }
            ChoiceChip(t("calc_radians"), !inDegrees, "calc_radians") { if (inDegrees) { inDegrees = false; changeLine() } }
            ChoiceChip(t("calc_second"), second, "calc_second") { second = !second }
        }
        val keys: @Composable (List<List<String>>) -> Unit = { rows ->
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                rows.forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { key -> MathKey(key, when (key) { "⌫" -> t("calc_delete"); "C" -> t("calc_clear"); else -> key }, Modifier.weight(1f), isMain = key == "=", isNumber = key[0].isDigit() || key == ".") { press(key) } }
                    }
                }
            }
        }
        StepSlider(second, position = { if (it) 1 else 0 }) { keys(if (it) secondFunctionRows else firstFunctionRows) }
        keys(baseRows)
        if (history.isNotEmpty()) {
            Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                SectionHeading(t("calc_history"))
                QuietButton(t("calc_clear"), "calc_history_clear") { history = emptyList(); store.edit().remove("history").apply() }
            }
            history.take(8).forEachIndexed { i, entry ->
                val value = entry.substringAfter('\u0001').toDoubleOrNull() ?: 0.0
                ListRow("= " + numberText(value), entry.substringBefore('\u0001'), "history_$i", { reuse(value) }, side = 0.dp, start = {}, end = {})
            }
        }
    }
}

@Composable
private fun MathKey(key: String, name: String, modifier: Modifier = Modifier, isMain: Boolean = false, isNumber: Boolean = false, onClick: () -> Unit) {
    CompositionLocalProvider(LocalContentColor provides if (isMain) onBrand else MaterialTheme.colorScheme.onSurface) {
        Box(
            modifier.testTag("key_$key").semantics { contentDescription = name }
                .waterButton(face = if (isMain) brandFill else if (isNumber) cardColor else controlColor, edge = if (isMain) Color.Unspecified else lineColor, onClick = onClick)
                .heightIn(min = 48.dp).padding(horizontal = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            if (key == "⌫") Icon(Icons.AutoMirrored.Filled.Backspace, contentDescription = null, modifier = Modifier.size(24.dp))
            else Text(key, style = MaterialTheme.typography.titleMedium.copy(fontWeight = if (isNumber || isMain) FontWeight.Bold else FontWeight.Medium), maxLines = 1)
        }
    }
}

/** The part of the plane on the screen: the middle, and how many units fit across. */
private data class Window(val x: Double = 0.0, val y: Double = 0.0, val width: Double = 20.0)

private val windowSaver = listSaver<Window, Double>({ listOf(it.x, it.y, it.width) }, { Window(it[0], it[1], it[2]) })

private const val MAX_LINES = 3

@Composable
private fun Graph(t: (String) -> String) {
    var typed by rememberSaveable { mutableStateOf(listOf("x^2 - 4")) }
    var active by rememberSaveable { mutableIntStateOf(0) }
    var window by rememberSaveable(stateSaver = windowSaver) { mutableStateOf(Window()) }
    var marked by rememberSaveable { mutableStateOf<Double?>(null) }
    val cursors = remember { List(MAX_LINES) { FieldCursor() } }
    val formulas = remember(typed) { typed.map { formulaFrom(it, inDegrees = false) } }
    val colors = if (isDarkSurface) listOf(Color(0xFF34D399), Color(0xFFFBBF24), Color(0xFF93C5FD)) else listOf(Color(0xFF047857), Color(0xFFB45309), Color(0xFF1D4ED8))
    fun change(index: Int, text: String) { typed = typed.toMutableList().also { it[index] = text } }

    Column(Modifier.testTag("graph_screen"), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        val measurer = rememberTextMeasurer()
        val labelStyle = MaterialTheme.typography.bodySmall.copy(color = mutedText)
        val axis = MaterialTheme.colorScheme.onSurface
        val grid = lineColor
        GlassCard(Modifier.fillMaxWidth()) {
            Canvas(
                Modifier.widthIn(max = 462.dp).fillMaxWidth().aspectRatio(1.1f).clipToBounds().testTag("graph_page").semantics { contentDescription = t("graph_hint") }
                    .pointerInput(Unit) {
                        detectTransformGestures { _, move, zoom, _ ->
                            val unit = window.width / size.width
                            window = Window(window.x - move.x * unit, window.y + move.y * unit, (window.width / zoom).coerceIn(0.01, 100_000.0))
                        }
                    }
                    .pointerInput(Unit) { detectTapGestures { marked = window.x + (it.x - size.width / 2.0) * window.width / size.width } }
            ) {
                drawGrid(window, measurer, labelStyle, grid, axis)
                formulas.forEachIndexed { index, formula -> if (formula != null) drawFormula(formula, window, colors[index]) }
                marked?.let { x ->
                    val across = ((x - window.x) / window.width * size.width + size.width / 2).toFloat()
                    drawLine(axis.copy(alpha = 0.4f), Offset(across, 0f), Offset(across, size.height), 1.dp.toPx())
                    formulas.forEachIndexed { index, formula ->
                        val y = formula?.at(x) ?: Double.NaN
                        if (y.isFinite()) drawCircle(colors[index], 6.dp.toPx(), Offset(across, down(y, window)))
                    }
                }
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f)) {
                val x = marked
                if (x == null) {
                    Text(t("graph_hint"), style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier)
                } else Column(Modifier.testTag("graph_values")) {
                    val near = nearest(x, window)
                    formulas.forEachIndexed { index, formula ->
                        if (formula != null) Text(
                            "x = ${numberText(near)}, y = ${formula.at(near).let { if (it.isFinite()) numberText(roundTo(it, window)) else t("calc_no_answer") }}",
                            style = MaterialTheme.typography.titleMedium.tabular, color = colors[index]
                        )
                    }
                }
            }
            IconAction(Icons.Default.CenterFocusStrong, t("graph_reset"), modifier = Modifier.testTag("graph_reset")) { window = Window(); marked = null }
        }
        typed.forEachIndexed { index, text ->
            Row(Modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(Modifier.padding(top = 48.dp).size(16.dp)) { Canvas(Modifier.fillMaxSize()) { drawCircle(colors[index]) } }
                TextInput(
                    text, { change(index, it) }, "y =", "graph_formula_$index", Modifier.weight(1f), example = "sin(x)", onFocus = { active = index }, cursor = cursors[index],
                    problem = if (text.isNotBlank() && formulas[index] == null) t("graph_problem") else null, problemTag = "graph_problem_$index"
                )
                if (typed.size > 1) IconAction(Icons.Default.DeleteOutline, t("btn_delete"), modifier = Modifier.padding(top = 32.dp).testTag("graph_remove_$index"), tint = mutedText) {
                    typed = typed.filterIndexed { i, _ -> i != index }
                    cursors.forEach { it.selection = null }
                    active = (if (index < active) active - 1 else active).coerceIn(0, typed.lastIndex)
                }
            }
        }
        // Signs that are hard to find on a phone keyboard
        Row(Modifier.fillMaxWidth().bounces(false).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("x", "^", "(", ")", "√(", "sin(", "cos(", "tan(", "ln(", "π", "/").forEach { sign ->
                MathKey(sign, sign, Modifier.widthIn(min = 48.dp)) {
                    val cursor = cursors[active]
                    val at = cursor.selected(typed[active])
                    change(active, typed[active].replaceRange(at.min, at.max, sign))
                    cursor.selection = TextRange(at.min + sign.length)
                }
            }
        }
        if (typed.size < MAX_LINES) OutlineButton(t("graph_add"), Icons.Default.Add, "graph_add", Modifier.fillMaxWidth()) { typed = typed + ""; active = typed.lastIndex }
    }
}

private fun DrawScope.down(y: Double, window: Window): Float {
    val height = window.width * size.height / size.width
    return ((window.y - y) / height * size.height + size.height / 2).coerceIn(-1e5, 1e5).toFloat()
}

/** 1, 2 or 5 times a power of ten, so that about eight lines fit. */
private fun stepFor(width: Double): Double {
    val rough = width / 8
    val power = 10.0.pow(floor(log10(rough)))
    return power * when { rough / power < 1.5 -> 1; rough / power < 3.5 -> 2; rough / power < 7.5 -> 5; else -> 10 }
}

/** A finger is not exact, so the marked place is rounded to what can be seen. */
private fun nearest(x: Double, window: Window): Double = (stepFor(window.width) / 10).let { Math.round(x / it) * it }

private fun roundTo(y: Double, window: Window): Double = (stepFor(window.width) / 1000).let { if (abs(y) / it < 1e12) Math.round(y / it) * it else y }

private fun DrawScope.drawGrid(window: Window, measurer: TextMeasurer, style: TextStyle, grid: Color, axis: Color) {
    val step = stepFor(window.width)
    val line = 1.dp.toPx()
    val height = window.width * size.height / size.width
    fun across(x: Double) = ((x - window.x) / window.width * size.width + size.width / 2).toFloat()
    val axisX = across(0.0)
    val axisY = down(0.0, window)
    val first = floor((window.x - window.width / 2) / step).toLong()
    for (n in first..first + 14) {
        val x = across(n * step)
        drawLine(if (n == 0L) axis else grid, Offset(x, 0f), Offset(x, size.height), if (n == 0L) line * 1.5f else line)
        val label = measurer.measure(numberText(n * step), style)
        // The numbers stay on the page when the axis is outside it
        if (n != 0L && x > 0 && x + label.size.width / 2 < size.width) drawText(label, topLeft = Offset(x - label.size.width / 2, (axisY + line * 4).coerceIn(0f, size.height - label.size.height)))
    }
    val low = floor((window.y - height / 2) / step).toLong()
    for (n in low..low + 14) {
        val y = down(n * step, window)
        drawLine(if (n == 0L) axis else grid, Offset(0f, y), Offset(size.width, y), if (n == 0L) line * 1.5f else line)
        val label = measurer.measure(numberText(n * step), style)
        if (n != 0L && y > label.size.height / 2 && y + label.size.height / 2 < size.height) drawText(label, topLeft = Offset((axisX + line * 4).coerceIn(0f, size.width - label.size.width), y - label.size.height / 2))
    }
}

private fun DrawScope.drawFormula(formula: Formula, window: Window, color: Color) {
    val path = Path()
    var isDown = false
    var last = Double.NaN
    val height = window.width * size.height / size.width
    var pixel = 0f
    while (pixel <= size.width) {
        val y = formula.at(window.x + (pixel - size.width / 2.0) * window.width / size.width)
        // tan(x) and 1/x jump from the top to the bottom, and no line belongs there
        val jumps = (y > 0) != (last > 0) && abs(y - last) > height
        if (!y.isFinite()) isDown = false
        else if (isDown && !jumps) path.lineTo(pixel, down(y, window))
        else { path.moveTo(pixel, down(y, window)); isDown = true }
        last = y
        pixel += 2f
    }
    drawPath(path, color, style = Stroke(2.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
}

@Composable
private fun Units(t: (String) -> String) {
    var kindId by rememberSaveable { mutableStateOf(unitKinds.first().id) }
    var symbol by rememberSaveable { mutableStateOf(unitKinds.first().units.first().symbol) }
    var typed by rememberSaveable { mutableStateOf("1") }
    val kind = unitKinds.first { it.id == kindId }
    val from = kind.units.firstOrNull { it.symbol == symbol } ?: kind.units.first()
    val value = numberFrom(typed.replace('−', '-'))

    Column(Modifier.testTag("units_screen"), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Box(Modifier.toTheEdge()) { ChipRow { unitKinds.forEach { ChoiceChip(t("units_${it.id}"), it === kind, "units_${it.id}") { kindId = it.id; symbol = it.units.first().symbol } } } }
        TextInput(typed, { typed = it }, t("units_value"), "units_value", number = true)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(t("units_from"), style = MaterialTheme.typography.titleSmall)
            Box(Modifier.toTheEdge()) { ChipRow { kind.units.forEach { ChoiceChip(it.symbol, it === from, "unit_${it.symbol}") { symbol = it.symbol } } } }
        }
        if (value == null) Text(t("units_hint"), style = MaterialTheme.typography.bodyLarge, color = mutedText)
        else StudyCard {
            kind.units.filter { it !== from }.forEach { unit ->
                Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.weight(1f)) { LiquidText(numberText(convert(value, from, unit)), MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold).tabular, Modifier.testTag("result_${unit.symbol}")) }
                    Text(unit.symbol, style = MaterialTheme.typography.titleMedium, color = mutedText)
                }
            }
        }
    }
}
