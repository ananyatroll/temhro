package com.example.ui.tools.docs

import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.InputStream
import java.util.Calendar
import java.util.GregorianCalendar
import java.util.Locale
import java.util.TimeZone
import java.util.zip.ZipEntry
import java.util.zip.ZipFile

/** [page] is what the drawing page calls it, for the kinds that are drawn as they were made. */
enum class DocKind(val page: String? = null) {
    Pdf, Word("docx"), Slides("pptx"), OldWord("html"), OldSlides("ppt"), OpenText("odt"), RichText("rtf"), Sheet, OldSheet, Table, Text, Locked, Unknown
}

/** One stretch of text that looks the same. */
data class Run(val text: String, val bold: Boolean = false, val italic: Boolean = false, val underline: Boolean = false)

sealed class Block {
    /** [level] 0 is normal text, 1 to 3 are headings. */
    data class Paragraph(val runs: List<Run>, val level: Int = 0, val isListed: Boolean = false) : Block()
    data class Grid(val rows: List<List<String>>) : Block()
    /** The picture stays inside the file until it is on the screen. */
    data class Picture(val entry: String) : Block()
    /** The start of a slide. */
    data class Page(val number: Int, val count: Int) : Block()
}

class Sheet(val name: String, val rows: List<List<String>>)

class Document(val blocks: List<Block> = emptyList(), val sheets: List<Sheet> = emptyList(), val isCut: Boolean = false)

// A file from anywhere can be made to fill the memory, so everything has an end
private const val MAX_PART = 24 * 1024 * 1024
private const val MAX_BLOCKS = 6_000
internal const val MAX_ROWS = 2_000
internal const val MAX_COLUMNS = 60
private const val MAX_TEXT = 2 * 1024 * 1024
const val MAX_FILE = 100L * 1024 * 1024

/** What a file is, by its first bytes where they tell it and by its name otherwise. */
fun kindOf(file: File, name: String): DocKind {
    val start = ByteArray(8)
    val read = file.inputStream().use { it.read(start) }
    val ending = name.substringAfterLast('.', "").lowercase(Locale.ROOT)
    return when {
        read >= 4 && String(start, 0, 4) == "%PDF" -> DocKind.Pdf
        read >= 5 && String(start, 0, 5) == "{\\rtf" -> DocKind.RichText
        read >= 4 && start[0] == 0xD0.toByte() && start[1] == 0xCF.toByte() -> oldKindOf(file)
        read >= 2 && start[0] == 'P'.code.toByte() && start[1] == 'K'.code.toByte() -> runCatching {
            ZipFile(file).use { zip ->
                when {
                    zip.getEntry("word/document.xml") != null -> DocKind.Word
                    zip.getEntry("ppt/presentation.xml") != null -> DocKind.Slides
                    zip.getEntry("xl/workbook.xml") != null -> DocKind.Sheet
                    zip.getEntry("mimetype") != null && String(zip.bytes("mimetype")!!).startsWith("application/vnd.oasis.opendocument.text") -> DocKind.OpenText
                    else -> DocKind.Unknown
                }
            }
        }.getOrDefault(DocKind.Unknown)
        ending == "csv" || ending == "tsv" -> DocKind.Table
        looksLikeText(file) -> DocKind.Text
        else -> DocKind.Unknown
    }
}

private fun looksLikeText(file: File): Boolean {
    val start = ByteArray(4096)
    val read = file.inputStream().use { it.read(start) }
    return (0 until read).none { start[it] == 0.toByte() }
}

fun readDocument(file: File, kind: DocKind): Document = when (kind) {
    DocKind.Word -> ZipFile(file).use(::readWord)
    DocKind.Slides -> ZipFile(file).use(::readSlides)
    DocKind.Sheet -> ZipFile(file).use(::readWorkbook)
    DocKind.OldSheet -> readOldWorkbook(file)
    DocKind.Table -> readTable(file)
    DocKind.Text -> readText(file)
    else -> error("Not a document that is read here")
}

/** A picture out of the file, or null when it is too big to show. */
fun readPicture(file: File, entry: String): ByteArray? = runCatching { ZipFile(file).use { it.bytes(entry) } }.getOrNull()

internal fun InputStream.upTo(limit: Int): ByteArray {
    val all = ByteArrayOutputStream()
    val piece = ByteArray(16 * 1024)
    while (true) {
        val read = read(piece)
        if (read < 0) return all.toByteArray()
        check(all.size() + read <= limit) { "Too big" }
        all.write(piece, 0, read)
    }
}

private fun ZipFile.bytes(name: String): ByteArray? {
    val entry: ZipEntry = getEntry(name) ?: return null
    return getInputStream(entry).use { it.upTo(MAX_PART) }
}

/** Walks one XML part. Names keep their prefix, such as "w:p". */
private fun ZipFile.xml(name: String, onTag: XmlPullParser.(start: Boolean) -> Unit, onText: (String) -> Unit = {}): Boolean {
    val bytes = bytes(name) ?: return false
    // Not Android's own, which would cut the "w:" off the names
    val parser = XmlPullParserFactory.newInstance().newPullParser()
    parser.setInput(bytes.inputStream(), null)
    while (true) {
        when (parser.next()) {
            XmlPullParser.START_TAG -> parser.onTag(true)
            XmlPullParser.END_TAG -> parser.onTag(false)
            XmlPullParser.TEXT -> onText(parser.text)
            XmlPullParser.END_DOCUMENT -> return true
        }
    }
}

private fun XmlPullParser.value(name: String): String? = (0 until attributeCount).firstOrNull { getAttributeName(it) == name }?.let(::getAttributeValue)

/** A switch such as <w:b/> is on unless it says it is off. */
private fun XmlPullParser.isOn(): Boolean = value("w:val") !in setOf("0", "false", "none", "off")

/** Which file inside the package each "rId" of [part] stands for. */
private fun ZipFile.links(part: String): Map<String, String> {
    val folder = part.substringBeforeLast('/')
    val links = mutableMapOf<String, String>()
    xml("$folder/_rels/${part.substringAfterLast('/')}.rels", { start ->
        if (start && name == "Relationship") {
            val id = value("Id")
            val target = value("Target")
            if (id != null && target != null && value("TargetMode") != "External") links[id] = resolve(folder, target)
        }
    })
    return links
}

private fun resolve(folder: String, target: String): String {
    if (target.startsWith("/")) return target.drop(1)
    val parts = folder.split('/').toMutableList()
    for (step in target.split('/')) if (step == "..") parts.removeLastOrNull() else parts.add(step)
    return parts.joinToString("/")
}

private fun readWord(zip: ZipFile): Document {
    val links = zip.links("word/document.xml")
    val blocks = mutableListOf<Block>()
    val runs = mutableListOf<Run>()
    var bold = false
    var italic = false
    var underline = false
    var level = 0
    var isListed = false
    var inRun = false
    var inText = false
    var tables = 0
    val rows = mutableListOf<List<String>>()
    var cells = mutableListOf<String>()
    val cell = StringBuilder()
    var isCut = false

    fun add(text: String) {
        if (tables > 0) cell.append(text) else runs.add(Run(text, bold, italic, underline))
    }

    fun put(block: Block) {
        if (blocks.size < MAX_BLOCKS) blocks.add(block) else isCut = true
    }

    zip.xml("word/document.xml", { start ->
        when (name) {
            "w:p" -> if (start) { level = 0; isListed = false } else if (tables > 0) cell.append('\n') else {
                if (runs.isNotEmpty()) put(Block.Paragraph(runs.toList(), level, isListed))
                runs.clear()
            }
            "w:pStyle" -> if (start) {
                val style = value("w:val").orEmpty()
                level = if (style == "Title") 1 else Regex("(?i)heading ?([1-9])").find(style)?.groupValues?.get(1)?.toInt()?.coerceAtMost(3) ?: 0
                if (style.startsWith("List", ignoreCase = true)) isListed = true
            }
            "w:numPr" -> if (start) isListed = true
            "w:r" -> { inRun = start; if (start) { bold = false; italic = false; underline = false } }
            "w:b" -> if (start && inRun) bold = isOn()
            "w:i" -> if (start && inRun) italic = isOn()
            "w:u" -> if (start && inRun) underline = isOn()
            "w:t" -> inText = start
            "w:tab" -> if (start && inRun) add("    ")
            "w:br", "w:cr" -> if (start && inRun) add("\n")
            "w:tbl" -> if (start) tables++ else {
                tables--
                if (tables == 0) { put(Block.Grid(rows.toList())); rows.clear() }
            }
            "w:tr" -> if (tables == 1) { if (start) cells = mutableListOf() else if (rows.size < MAX_ROWS) rows.add(cells) else isCut = true }
            "w:tc" -> if (tables == 1) { if (start) cell.clear() else cells.add(cell.toString().trim()) }
            "a:blip" -> if (start && tables == 0) value("r:embed")?.let(links::get)?.let {
                if (runs.isNotEmpty()) { put(Block.Paragraph(runs.toList(), level, isListed)); runs.clear() }
                put(Block.Picture(it))
            }
        }
    }, onText = { if (inText) add(it) })
    return Document(blocks, isCut = isCut)
}

/** The words and pictures of each slide, in order. The layout of the slide is not drawn. */
private fun readSlides(zip: ZipFile): Document {
    val links = zip.links("ppt/presentation.xml")
    val slides = mutableListOf<String>()
    zip.xml("ppt/presentation.xml", { start -> if (start && name == "p:sldId") value("r:id")?.let(links::get)?.let(slides::add) })
    val blocks = mutableListOf<Block>()
    var isCut = false
    slides.forEachIndexed { index, slide ->
        if (blocks.size >= MAX_BLOCKS) { isCut = true; return@forEachIndexed }
        blocks.add(Block.Page(index + 1, slides.size))
        val pictures = zip.links(slide)
        val runs = mutableListOf<Run>()
        var bold = false
        var italic = false
        var isTitle = false
        var inText = false
        zip.xml(slide, { start ->
            when (name) {
                "p:sp" -> if (start) isTitle = false
                "p:ph" -> if (start) isTitle = value("type") in setOf("title", "ctrTitle")
                "a:r" -> if (start) { bold = false; italic = false }
                "a:rPr" -> if (start) { bold = value("b") == "1"; italic = value("i") == "1" }
                "a:t" -> inText = start
                "a:br" -> if (start) runs.add(Run("\n"))
                "a:p" -> if (!start && runs.isNotEmpty()) {
                    blocks.add(Block.Paragraph(runs.toList(), if (isTitle) 2 else 0))
                    runs.clear()
                }
                "a:blip" -> if (start) value("r:embed")?.let(pictures::get)?.let { blocks.add(Block.Picture(it)) }
            }
        }, onText = { if (inText) runs.add(Run(it, bold, italic)) })
    }
    return Document(blocks, isCut = isCut)
}

private fun readWorkbook(zip: ZipFile): Document {
    val shared = mutableListOf<String>()
    val text = StringBuilder()
    var inText = false
    var isSound = false // how a word is pronounced, which is not part of it
    zip.xml("xl/sharedStrings.xml", { start ->
        when (name) {
            "si" -> if (start) text.clear() else shared.add(text.toString())
            "rPh" -> isSound = start
            "t" -> inText = start && !isSound
        }
    }, onText = { if (inText) text.append(it) })

    // Which looks of a cell show a number as a day, or as a part of a hundred
    val formats = mutableMapOf<Int, String>()
    val looks = mutableListOf<Int>()
    var inLooks = false
    zip.xml("xl/styles.xml", { start ->
        when (name) {
            "numFmt" -> if (start) value("numFmtId")?.toIntOrNull()?.let { formats[it] = value("formatCode").orEmpty() }
            "cellXfs" -> inLooks = start
            "xf" -> if (start && inLooks) looks.add(value("numFmtId")?.toIntOrNull() ?: 0)
        }
    })
    fun isDay(id: Int) = id in 14..17 || id == 22 || formats[id]?.replace(Regex("\"[^\"]*\"|\\[[^]]*]"), "")?.any { it in "yYdD" } == true
    fun isPercent(id: Int) = id == 9 || id == 10 || formats[id]?.contains('%') == true

    val links = zip.links("xl/workbook.xml")
    val names = mutableListOf<Pair<String, String>>()
    var is1904 = false
    zip.xml("xl/workbook.xml", { start ->
        if (start && name == "workbookPr") is1904 = value("date1904") in setOf("1", "true")
        if (start && name == "sheet") value("r:id")?.let(links::get)?.let { names.add(value("name").orEmpty() to it) }
    })

    var isCut = false
    var total = 0
    val sheets = names.map { (title, part) ->
        val rows = mutableListOf<MutableList<String>>()
        var row = 0
        var column = 0
        var type = ""
        var look = 0
        var inValue = false
        val value = StringBuilder()
        zip.xml(part, { start ->
            when (name) {
                "row" -> if (start) { row = value("r")?.toIntOrNull()?.minus(1) ?: rows.size; column = 0 }
                "c" -> if (start) {
                    value.clear()
                    type = value("t").orEmpty()
                    look = value("s")?.toIntOrNull() ?: 0
                    value("r")?.let { column = columnOf(it) }
                } else {
                    val raw = value.toString()
                    val format = looks.getOrElse(look) { 0 }
                    val number = raw.toDoubleOrNull()
                    val shown = when {
                        type == "s" -> shared.getOrNull(raw.toIntOrNull() ?: -1).orEmpty()
                        type == "b" -> if (raw == "1") "TRUE" else "FALSE"
                        type != "" && type != "n" -> raw
                        number == null -> raw
                        isDay(format) -> dayText(number, is1904)
                        isPercent(format) -> tidy(number * 100) + "%"
                        else -> tidy(number)
                    }
                    if (shown.isNotEmpty()) {
                        if (row in 0 until MAX_ROWS && column in 0 until MAX_COLUMNS && total < MAX_ROWS * 20) {
                            while (rows.size <= row) rows.add(mutableListOf())
                            while (rows[row].size <= column) rows[row].add("")
                            rows[row][column] = shown
                            total++
                        } else isCut = true
                    }
                    column++
                }
                "v", "t" -> inValue = start
            }
        }, onText = { if (inValue) value.append(it) })
        Sheet(title, rows)
    }
    return Document(sheets = sheets, isCut = isCut)
}

/** "C7" is the third column. */
private fun columnOf(cell: String): Int = cell.takeWhile(Char::isLetter).take(4).fold(0) { all, letter -> all * 26 + (letter.uppercaseChar() - 'A' + 1) } - 1

private fun tidy(number: Double): String = if (number == Math.rint(number) && Math.abs(number) < 1e15) number.toLong().toString() else java.math.BigDecimal(number).round(java.math.MathContext(10)).stripTrailingZeros().toPlainString()

/** Spreadsheets count the days from the end of 1899. */
private fun dayText(days: Double, is1904: Boolean): String {
    if (days < 0 || days > 2_958_465) return tidy(days)
    val day = GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US)
    day.clear()
    if (is1904) day.set(1904, 0, 1) else day.set(1899, 11, 30)
    day.add(Calendar.DAY_OF_MONTH, days.toInt())
    return String.format(Locale.US, "%04d-%02d-%02d", day.get(Calendar.YEAR), day.get(Calendar.MONTH) + 1, day.get(Calendar.DAY_OF_MONTH))
}

private fun File.startText(): Pair<String, Boolean> {
    val bytes = ByteArray(minOf(length(), MAX_TEXT.toLong()).toInt())
    inputStream().use { java.io.DataInputStream(it).readFully(bytes) }
    val charset = when {
        bytes.size >= 2 && bytes[0] == 0xFF.toByte() && bytes[1] == 0xFE.toByte() -> Charsets.UTF_16LE
        bytes.size >= 2 && bytes[0] == 0xFE.toByte() && bytes[1] == 0xFF.toByte() -> Charsets.UTF_16BE
        else -> Charsets.UTF_8
    }
    return String(bytes, charset).removePrefix("\uFEFF") to (length() > MAX_TEXT)
}

private fun readText(file: File): Document {
    val (text, isCut) = file.startText()
    val lines = text.lineSequence().take(MAX_BLOCKS + 1).toList()
    return Document(lines.take(MAX_BLOCKS).map { Block.Paragraph(listOf(Run(it))) }, isCut = isCut || lines.size > MAX_BLOCKS)
}

/** Rows of values with commas, semicolons or tabs between them. A value in quotes can hold any of these. */
private fun readTable(file: File): Document {
    val (text, isCut) = file.startText()
    val first = text.substringBefore('\n')
    val between = listOf('\t', ';', ',').maxBy { mark -> first.count { it == mark } }
    val rows = mutableListOf<List<String>>()
    var row = mutableListOf<String>()
    val value = StringBuilder()
    var isQuoted = false
    var at = 0
    var isLong = false
    fun endValue() {
        if (row.size < MAX_COLUMNS) row.add(value.toString()) else isLong = true
        value.clear()
    }
    while (at < text.length && rows.size < MAX_ROWS) {
        val letter = text[at]
        when {
            isQuoted && letter == '"' && text.getOrNull(at + 1) == '"' -> { value.append('"'); at++ }
            letter == '"' && (isQuoted || value.isEmpty()) -> isQuoted = !isQuoted
            !isQuoted && letter == between -> endValue()
            !isQuoted && letter == '\n' -> { endValue(); rows.add(row); row = mutableListOf() }
            letter != '\r' -> value.append(letter)
        }
        at++
    }
    if (at >= text.length && (value.isNotEmpty() || row.isNotEmpty())) { endValue(); rows.add(row) }
    return Document(sheets = listOf(Sheet("", rows)), isCut = isCut || isLong || at < text.length)
}
