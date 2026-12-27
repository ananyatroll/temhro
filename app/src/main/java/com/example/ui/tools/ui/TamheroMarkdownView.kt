package com.example.ui.tools.ui

import com.example.ui.components.bounces
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

sealed interface MarkdownBlock {
    data class Header(val level: Int, val text: String) : MarkdownBlock
    data class Paragraph(val text: String) : MarkdownBlock
    data class BulletItem(val text: String) : MarkdownBlock
    data class NumberedItem(val number: String, val text: String) : MarkdownBlock
    data class Quote(val text: String) : MarkdownBlock
    data class CodeBlock(val language: String, val code: String) : MarkdownBlock
    data class ExamTip(val text: String) : MarkdownBlock
    data class Table(val headers: List<String>, val rows: List<List<String>>) : MarkdownBlock
    object Divider : MarkdownBlock
}

/**
 * Shows the Markdown of a note: headings, bold, bullets, numbered lists, tables, quotes, code and exam tips.
 */
@Composable
fun TamheroMarkdownView(
    text: String,
    isDark: Boolean,
    tipLabel: String,
    modifier: Modifier = Modifier
) {
    val blocks = remember(text) { parseMarkdownBlocks(text) }

    val baseColor = if (isDark) TextLight else Color(0xFF0F172A)
    val accentColor = if (isDark) Color(0xFF5CC9A0) else EmeraldButton
    val quoteBg = if (isDark) CardBgDark else PageBgLight

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        blocks.forEach { block ->
            when (block) {
                is MarkdownBlock.Header -> {
                    val fontSize = when (block.level) {
                        1 -> 19.sp
                        2 -> 17.sp
                        else -> 16.sp
                    }
                    Text(
                        text = parseMarkdownInline(block.text, baseColor, accentColor, isDark),
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = baseColor,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }

                is MarkdownBlock.Paragraph -> {
                    Text(
                        text = parseMarkdownInline(block.text, baseColor, accentColor, isDark),
                        fontSize = 16.sp,
                        lineHeight = 25.sp,
                        color = baseColor
                    )
                }

                is MarkdownBlock.BulletItem -> {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 4.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 8.dp)
                                .size(5.dp)
                                .background(accentColor, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = parseMarkdownInline(block.text, baseColor, accentColor, isDark),
                            fontSize = 16.sp,
                            lineHeight = 25.sp,
                            color = baseColor,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                is MarkdownBlock.NumberedItem -> {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 4.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "${block.number}.",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = accentColor,
                            modifier = Modifier.widthIn(min = 26.dp).padding(end = 4.dp)
                        )
                        Text(
                            text = parseMarkdownInline(block.text, baseColor, accentColor, isDark),
                            fontSize = 16.sp,
                            lineHeight = 25.sp,
                            color = baseColor,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                is MarkdownBlock.Quote -> {
                    Surface(shape = LabelShape, color = quoteBg, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Text(
                            text = parseMarkdownInline(block.text, baseColor, accentColor, isDark),
                            fontSize = 16.sp, lineHeight = 25.sp, color = baseColor, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }

                is MarkdownBlock.ExamTip -> {
                    Surface(
                        shape = LabelShape,
                        color = if (isDark) Color(0xFF78350F).copy(alpha = 0.25f) else Color(0xFFFEF3C7),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isDark) Color(0xFFB45309) else Color(0xFFF59E0B)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lightbulb,
                                contentDescription = null,
                                tint = if (isDark) Color(0xFFFBBF24) else Color(0xFFD97706),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = tipLabel,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Color(0xFFFBBF24) else Color(0xFFB45309)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = parseMarkdownInline(block.text, baseColor, accentColor, isDark),
                                    fontSize = 14.sp,
                                    lineHeight = 21.sp,
                                    color = if (isDark) TextLight else Color(0xFF78350F)
                                )
                            }
                        }
                    }
                }

                is MarkdownBlock.CodeBlock -> {
                    Surface(
                        shape = LabelShape,
                        color = if (isDark) PopupBgDark else CardBgDark,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            if (block.language.isNotBlank()) {
                                Text(
                                    text = block.language,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = HolographicAqua
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                            }
                            Text(
                                text = block.code,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 14.sp,
                                lineHeight = 20.sp,
                                color = Color(0xFFE2E8F0)
                            )
                        }
                    }
                }

                MarkdownBlock.Divider -> {
                    Spacer(Modifier.height(8.dp))
                }

                is MarkdownBlock.Table -> MarkdownTable(block, isDark, baseColor, accentColor)
            }
        }
    }
}

/** Every column is as wide as its longest cell, within reason, so the cells of a column stand under each other. */
@Composable
private fun MarkdownTable(table: MarkdownBlock.Table, isDark: Boolean, baseColor: Color, accentColor: Color) {
    val line = if (isDark) Color(0xFF3A4861) else Color(0xFFE2E8F0)
    // Letters grow with the text size, and the columns with them
    val scale = LocalDensity.current.fontScale
    val widths = remember(table, scale) {
        table.headers.indices.map { column ->
            val longest = (table.rows + listOf(table.headers)).maxOf { it.getOrElse(column) { "" }.length }
            (longest * 8 * scale).dp.coerceIn(72.dp, 220.dp * scale.coerceIn(1f, 1.3f)) + 16.dp
        }
    }
    @Composable
    fun Cells(cells: List<String>, isHeader: Boolean, background: Color) = Row(Modifier.background(background).padding(horizontal = 8.dp, vertical = 8.dp)) {
        widths.forEachIndexed { column, width ->
            Text(
                text = parseMarkdownInline(cells.getOrElse(column) { "" }, if (isHeader) accentColor else baseColor, accentColor, isDark),
                fontWeight = if (isHeader) FontWeight.Bold else null, fontSize = 14.sp, lineHeight = 20.sp, color = baseColor,
                modifier = Modifier.width(width).padding(horizontal = 8.dp)
            )
        }
    }
    Surface(
        shape = LabelShape, color = if (isDark) CardBgDark else Color.White, border = BorderStroke(1.dp, line),
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
    ) {
        Column(Modifier.fillMaxWidth().bounces(false).horizontalScroll(rememberScrollState())) {
            val whole = Modifier.width(widths.fold(16.dp) { all, width -> all + width })
            if (table.headers.any { it.isNotEmpty() }) {
                Cells(table.headers, true, if (isDark) PopupBgDark else PageBgLight)
                HorizontalDivider(whole, 1.dp, line)
            }
            table.rows.forEachIndexed { index, row ->
                Cells(row, false, if (index % 2 == 0) Color.Transparent else if (isDark) Color.White.copy(alpha = 0.03f) else PageBgLight.copy(alpha = 0.6f))
                if (index < table.rows.lastIndex) HorizontalDivider(whole, 0.5.dp, line)
            }
        }
    }
}

/** The bytes of Windows-1252 from 0x80 to 0x9F. The rest of it is the same as Unicode. */
private const val CP1252_LETTERS = "€\u0081‚ƒ„…†‡ˆ‰Š‹Œ\u008DŽ\u008F\u0090‘’“”•–—˜™š›œ\u009DžŸ"
private const val TAIL = "[\u0080-\u00BF€‚ƒ„…†‡ˆ‰Š‹ŒŽ‘’“”•–—˜™š›œžŸ]"
private const val BULLET = "• "

private fun byteOf(letter: Char): Int {
    val place = CP1252_LETTERS.indexOf(letter)
    return if (place >= 0) 0x80 + place else letter.code
}

/** What a letter of two, three or four bytes looks like after it was read as Windows-1252. */
private val brokenLetter = Regex("[\u00C2-\u00DF]$TAIL|[\u00E0-\u00EF]$TAIL{2}|[\u00F0-\u00F4]$TAIL{3}")

/** Signs of the old Symbol and Wingdings fonts. Phones do not have them and show an empty box. */
private val symbolFont = mapOf(
    0x20 to " ", 0x22 to "∀", 0x24 to "∃", 0x28 to "(", 0x29 to ")", 0x2A to "∗", 0x2B to "+", 0x2C to ",", 0x2D to "−", 0x2E to ".", 0x2F to "/",
    0x3A to ":", 0x3B to ";", 0x3C to "<", 0x3D to "=", 0x3E to ">", 0x44 to "Δ", 0x46 to "Φ", 0x47 to "Γ", 0x4C to "Λ", 0x50 to "Π", 0x51 to "Θ",
    0x53 to "Σ", 0x57 to "Ω", 0x5B to "[", 0x5C to "∴", 0x5D to "]", 0x61 to "α", 0x62 to "β", 0x63 to "χ", 0x64 to "δ", 0x65 to "ε", 0x66 to "φ",
    0x67 to "γ", 0x68 to "η", 0x6B to "κ", 0x6C to "λ", 0x6D to "μ", 0x6E to "ν", 0x70 to "π", 0x71 to "θ", 0x72 to "ρ", 0x73 to "σ", 0x74 to "τ",
    0x76 to BULLET, 0x77 to "ω", 0x78 to "ξ", 0x79 to "ψ", 0x7A to "ζ", 0x7B to "{", 0x7C to "|", 0x7D to "}", 0xA2 to "′", 0xA3 to "≤", 0xA5 to "∞",
    0xA7 to BULLET, 0xAB to "↔", 0xAC to "←", 0xAE to "→", 0xB0 to "°", 0xB1 to "±", 0xB2 to "″", 0xB3 to "≥", 0xB4 to "×", 0xB5 to "∝", 0xB6 to "∂",
    0xB7 to BULLET, 0xB8 to "÷", 0xB9 to "≠", 0xBA to "≡", 0xBB to "≈", 0xBC to "…", 0xC6 to "∅", 0xC7 to "∩", 0xC8 to "∪", 0xC9 to "⊃", 0xCC to "⊂",
    0xCD to "⊆", 0xCE to "∈", 0xCF to "∉", 0xD0 to "∠", 0xD1 to "∇", 0xD6 to "√", 0xD7 to "⋅", 0xD8 to BULLET, 0xD9 to "∧", 0xDA to "∨",
    0xDB to "⇔", 0xDC to "⇐", 0xDE to "⇒", 0xE5 to "∑", 0xE6 to "(", 0xE9 to "[", 0xEC to "{", 0xF2 to "∫", 0xF6 to ")", 0xF9 to "]", 0xFC to BULLET
)
private val otherSigns = mapOf('\uE3A2' to BULLET, '\uE3FC' to BULLET, '\uE3D8' to BULLET, '\uE376' to BULLET, '\uF8EB' to "(", '\uF8F6' to ")", '\uF8EE' to "[", '\uF8F9' to "]")

private val ownSign = Regex("[\uE000-\uF8FF]")
private val glyphNumber = Regex("""\(cid:\d+\)""")
private val leadingBullet = Regex("""(?m)^([ \t]*\|?[ \t]*)[•❖➢✓❑●▪][ \t]*""")

/** The converted course books have letters that were broken on the way. The files stay as they are; the reader shows what was meant. */
fun sanitizeMarkdownText(text: String): String {
    if (text.all { it.code < 0x80 }) return text
    return text
        .replace(brokenLetter) { found ->
            val bytes = ByteArray(found.value.length) { byteOf(found.value[it]).toByte() }
            String(bytes, Charsets.UTF_8).takeIf { '\uFFFD' !in it } ?: found.value
        }
        .replace(ownSign) { otherSigns[it.value[0]] ?: symbolFont[it.value[0].code - 0xF000].orEmpty() }
        .replace(glyphNumber, "")
        .replace(leadingBullet, "$1• ")
        .replace("Â", "")
        .replace("\u000C", "")
}

private val RULE_CELL = Regex(":?-+:?")
private val startsPoint = Regex("""^(?:•|[-*] |\d+[.)]|[a-z][.)] ).*""")

private fun isTableLine(line: String) = line.trim().let { it.length > 1 && it.startsWith("|") }

/** The cells of every row. An empty cell keeps its place; the line under the heads is not a row. */
private fun cellsOf(lines: List<String>): List<List<String>> = lines
    .map { line -> line.trim().removePrefix("|").removeSuffix("|").split("|").map { it.trim() } }
    .filterNot { row -> row.any { it.isNotEmpty() } && row.all { it.isEmpty() || RULE_CELL.matches(it) } }
    .filter { row -> row.any { it.isNotEmpty() } }

/** The converter took many plain sentences for a table, with a word in each cell. Such a row goes on in the middle of a sentence from cell to cell. */
private fun isBrokenSentence(rows: List<List<String>>): Boolean {
    if (rows.size == 1) return true
    val cells = rows.map { row -> row.filter { it.isNotEmpty() } }
    val steps = cells.flatMap { it.zipWithNext() }
    if (steps.isEmpty()) return rows.all { it.size > 2 }
    val goesOn = steps.count { (_, next) -> next.first().isLowerCase() }
    val words = cells.flatten().map { it.split(' ').size }.average()
    val hasGaps = rows.sumOf { row -> row.count { it.isEmpty() } } > rows.sumOf { it.size } * 0.2
    return goesOn >= steps.size * 0.6 && words < 2.5 && hasGaps
}

/** Puts the sentences together again, so the rules for text and lists see them like any other line. */
private fun withoutBrokenTables(lines: List<String>): List<String> {
    val result = mutableListOf<String>()
    var i = 0
    while (i < lines.size) {
        if (!isTableLine(lines[i])) {
            result.add(lines[i++])
            continue
        }
        val start = i
        while (i < lines.size && isTableLine(lines[i])) i++
        val table = lines.subList(start, i)
        val rows = cellsOf(table)
        if (rows.isEmpty()) continue
        if (!isBrokenSentence(rows)) {
            result.addAll(table)
            continue
        }
        val texts = mutableListOf<String>()
        rows.map { row -> row.filter { it.isNotEmpty() }.joinToString(" ") }.forEach { text ->
            if (texts.isEmpty() || startsPoint.matches(text)) texts.add(text) else texts[texts.lastIndex] += " $text"
        }
        result.addAll(texts)
    }
    return result
}

/** The books end a line where their paper ended, often in the middle of a sentence. A line that goes on with a small letter belongs to the one before. */
private fun withoutBrokenLines(lines: List<String>): List<String> {
    val result = mutableListOf<String>()
    var isCode = false
    for (line in lines) {
        val text = line.trim()
        val before = result.lastOrNull()?.trim().orEmpty()
        if (text.startsWith("```")) isCode = !isCode
        val goesOn = !isCode && text.isNotEmpty() && !isTableLine(text) && (before == "•" || (before.length > 25 && before.last() !in ".:;?!" && !before.startsWith("#") && !before.startsWith("```") &&
            !isTableLine(before) && text.first().isLowerCase() && !startsPoint.matches(text)))
        if (goesOn) result[result.lastIndex] = "$before $text" else result.add(line)
    }
    return result
}

/**
 * Parses raw text lines into typed Markdown blocks.
 */
fun parseMarkdownBlocks(rawText: String): List<MarkdownBlock> {
    val cleanText = sanitizeMarkdownText(rawText)
    val lines = withoutBrokenLines(withoutBrokenTables(cleanText.lines()))
    val blocks = mutableListOf<MarkdownBlock>()
    var i = 0
    val total = lines.size

    val bulletRegex = Regex("""^(?:[-*+•–—]|\u2022)\s+(.*)$""")

    while (i < total) {
        val line = lines[i]
        val trimmed = line.trim()

        if (trimmed.isEmpty()) {
            i++
            continue
        }

        // 1. Code Block ```
        if (trimmed.startsWith("```")) {
            val lang = trimmed.removePrefix("```").trim()
            val codeLines = mutableListOf<String>()
            i++
            while (i < total && !lines[i].trim().startsWith("```")) {
                codeLines.add(lines[i])
                i++
            }
            if (i < total) i++ // skip closing ```
            blocks.add(MarkdownBlock.CodeBlock(lang, codeLines.joinToString("\n")))
            continue
        }

        // 2. Horizontal Rule
        if (trimmed == "---" || trimmed == "***" || trimmed == "___") {
            blocks.add(MarkdownBlock.Divider)
            i++
            continue
        }

        // 3. Exam Tip Callout
        if (trimmed.startsWith("EXAM TIP:", ignoreCase = true) || trimmed.startsWith("TIP:", ignoreCase = true)) {
            val content = trimmed.substringAfter(":").trim()
            blocks.add(MarkdownBlock.ExamTip(content))
            i++
            continue
        }

        // 4. Header: e.g. "# ", "## ", "### "
        if (trimmed.startsWith("#")) {
            val level = trimmed.takeWhile { it == '#' }.length
            val text = trimmed.drop(level).trim()
            if (text.isNotBlank()) {
                blocks.add(MarkdownBlock.Header(level, text))
                i++
                continue
            }
        }

        // 5. Quote: e.g. "> "
        if (trimmed.startsWith(">")) {
            val quoteText = trimmed.removePrefix(">").trim()
            blocks.add(MarkdownBlock.Quote(quoteText))
            i++
            continue
        }

        // 6. Bullet Item: "- ", "* ", "+ ", "• ", "– ", "— "
        val bulletMatch = bulletRegex.find(trimmed)
        if (bulletMatch != null) {
            val bulletText = bulletMatch.groupValues[1].trim()
            blocks.add(MarkdownBlock.BulletItem(bulletText))
            i++
            continue
        }

        // 7. Numbered Item: "1. " or "2) "
        val numberMatch = Regex("""^(\d+)[\.\)]\s+(.*)$""").find(trimmed)
        if (numberMatch != null) {
            val number = numberMatch.groupValues[1]
            val itemText = numberMatch.groupValues[2]
            blocks.add(MarkdownBlock.NumberedItem(number, itemText))
            i++
            continue
        }

        // 8. Markdown Table: starts with '|' and contains '|'
        if (isTableLine(trimmed)) {
            val tableLines = mutableListOf<String>()
            while (i < total && isTableLine(lines[i])) {
                tableLines.add(lines[i].trim())
                i++
            }
            blocks.add(tableOf(tableLines) ?: continue)
            continue
        }

        // 9. Normal Paragraph
        blocks.add(MarkdownBlock.Paragraph(trimmed))
        i++
    }

    return blocks
}

/** Columns with nothing in them, which converted books are full of, are left out. */
private fun tableOf(lines: List<String>): MarkdownBlock.Table? {
    val rows = cellsOf(lines)
    if (rows.isEmpty()) return null
    val columns = (0 until rows.maxOf { it.size }).filter { column -> rows.any { it.getOrElse(column) { "" }.isNotEmpty() } }
    val filled = rows.map { row -> columns.map { row.getOrElse(it) { "" } } }
    return MarkdownBlock.Table(filled.first(), filled.drop(1))
}

/**
 * Parses inline markdown (bold, italic, inline code, clean tokens) into an [AnnotatedString],
 * strictly ensuring raw markdown artifacts are never presented to the user.
 */
fun parseMarkdownInline(
    text: String,
    baseColor: Color,
    accentColor: Color,
    isDark: Boolean
): AnnotatedString {
    @Suppress("NAME_SHADOWING")
    val text = sanitizeMarkdownText(text)

    /** a_n and is_even are names, so an underscore only starts or ends slanted text at the edge of a word. */
    fun isEdge(at: Int) = text.getOrNull(at)?.isLetterOrDigit() != true
    fun isGap(at: Int) = text.getOrNull(at)?.isWhitespace() != false

    return buildAnnotatedString {
        var i = 0
        val len = text.length

        while (i < len) {
            // Bold Italic: ***text***
            if (i + 2 < len && text[i] == '*' && text[i + 1] == '*' && text[i + 2] == '*') {
                val end = text.indexOf("***", i + 3)
                if (end != -1) {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic, color = baseColor)) {
                        append(text.substring(i + 3, end))
                    }
                    i = end + 3
                    continue
                }
            }

            // Bold: **text**
            if (i + 1 < len && text[i] == '*' && text[i + 1] == '*') {
                val end = text.indexOf("**", i + 2)
                if (end != -1) {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = baseColor)) {
                        append(text.substring(i + 2, end))
                    }
                    i = end + 2
                    continue
                }
            }

            // Bold: __text__
            if (i + 1 < len && text[i] == '_' && text[i + 1] == '_' && isEdge(i - 1)) {
                val end = text.indexOf("__", i + 2)
                if (end != -1) {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = baseColor)) {
                        append(text.substring(i + 2, end))
                    }
                    i = end + 2
                    continue
                }
            }

            // Inline Code: `code`
            if (text[i] == '`') {
                val end = text.indexOf('`', i + 1)
                if (end != -1) {
                    withStyle(
                        SpanStyle(
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.SemiBold,
                            color = accentColor,
                            background = if (isDark) Color(0xFF3A4861) else Color(0xFFE2E8F0)
                        )
                    ) {
                        append(" ${text.substring(i + 1, end)} ")
                    }
                    i = end + 1
                    continue
                }
            }

            // Italic: *text*
            if (text[i] == '*' && isEdge(i - 1) && (i == 0 || text[i - 1] != '*') && (i + 1 == len || text[i + 1] != '*') && !isGap(i + 1)) {
                val end = text.indexOf('*', i + 1)
                if (end != -1 && !isGap(end - 1) && isEdge(end + 1) && (end + 1 == len || text[end + 1] != '*')) {
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic, color = baseColor)) {
                        append(text.substring(i + 1, end))
                    }
                    i = end + 1
                    continue
                }
            }

            // Italic: _text_
            if (text[i] == '_' && isEdge(i - 1) && !isGap(i + 1) && (i == 0 || text[i - 1] != '_') && (i + 1 == len || text[i + 1] != '_')) {
                val end = text.indexOf('_', i + 1)
                if (end != -1 && isEdge(end + 1) && (end + 1 == len || text[end + 1] != '_')) {
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic, color = baseColor)) {
                        append(text.substring(i + 1, end))
                    }
                    i = end + 1
                    continue
                }
            }

            // A lone sign left over from the formatting says nothing, but 2 * 3, 2*x and a_n need theirs
            val isSign = when (text[i]) {
                '*' -> !isEdge(i - 1) && !isEdge(i + 1) || isGap(i - 1) && isGap(i + 1)
                '_' -> !isEdge(i - 1) || !isEdge(i + 1) || text.getOrNull(i + 1) == '_' || text.getOrNull(i - 1) == '_'
                else -> false
            }
            if ((text[i] == '*' || text[i] == '_' || text[i] == '`') && !isSign) {
                i++
                continue
            }

            append(text[i])
            i++
        }
    }
}
