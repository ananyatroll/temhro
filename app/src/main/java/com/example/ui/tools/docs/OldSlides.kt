package com.example.ui.tools.docs

import android.util.Base64
import org.apache.poi.EncryptedDocumentException
import org.apache.poi.poifs.filesystem.DirectoryNode
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.Locale
import java.util.zip.InflaterInputStream
import kotlin.math.abs

/**
 * Draws the slides of an old .ppt file as a page. The file is a tree of records; every record says its type and its length.
 * The numbers of the types are those of Microsoft's published description, MS-PPT and MS-ODRAW.
 */
class OldSlides(folder: DirectoryNode) {
    private val main = folder.bytes("PowerPoint Document")
    private val pictures = if (folder.hasEntry("Pictures")) folder.bytes("Pictures") else ByteArray(0)
    private val places = mutableMapOf<Int, Int>()
    private val document: Record
    private val fonts = mutableListOf<String>()
    private val blips = mutableListOf<Int>()
    private var budget = 40 * 1024 * 1024 // of picture bytes, so the page still fits in the memory
    private var width = 5760
    private var height = 4320

    init {
        val edits = folder.bytes("Current User").let { ByteBuffer.wrap(it).order(ByteOrder.LITTLE_ENDIAN) }
        var edit = edits.getInt(16)
        var documentId = 0
        val seen = mutableSetOf<Int>()
        // Each save adds its changes at the end, so the newest place of a record counts
        while (edit > 0 && seen.add(edit)) {
            val atom = recordAt(edit)
            if (documentId == 0) documentId = atom.int(16)
            readPlaces(recordAt(atom.int(12)))
            edit = atom.int(8)
        }
        if (edits.getInt(12) == 0xF3D1C4DF.toInt()) throw EncryptedDocumentException("A password")
        document = recordAt(places.getValue(documentId))
        document.child(1001)?.let { width = it.int(0).coerceIn(576, 57_600); height = it.int(4).coerceIn(576, 57_600) }
        document.child(1010)?.child(2005)?.children?.filter { it.type == 4023 }?.forEach { fonts.add(String(main, it.start, 64, Charsets.UTF_16LE).substringBefore('\u0000')) }
        document.child(1035)?.child(0xF000)?.child(0xF001)?.children?.forEach { blips.add(if (it.type == 0xF007 && it.length >= 36) it.int(28) else -1) }
    }

    private fun readPlaces(atom: Record) {
        var at = 0
        while (at + 4 <= atom.length) {
            val head = atom.int(at)
            at += 4
            repeat(head ushr 20) { i ->
                if (at + 4 <= atom.length) places.getOrPut((head and 0xFFFFF) + i) { atom.int(at) }
                at += 4
            }
        }
    }

    private fun recordAt(place: Int): Record {
        val head = ByteBuffer.wrap(main).order(ByteOrder.LITTLE_ENDIAN)
        val first = head.getShort(place).toInt() and 0xFFFF
        return Record(first and 0xF, first ushr 4, head.getShort(place + 2).toInt() and 0xFFFF, place + 8, head.getInt(place + 4).coerceIn(0, main.size - place - 8))
    }

    private inner class Record(val version: Int, val instance: Int, val type: Int, val start: Int, val length: Int) {
        val children: List<Record> by lazy {
            val all = mutableListOf<Record>()
            var at = start
            while (at + 8 <= start + length) {
                val next = recordAt(at)
                all.add(next)
                at = next.start + next.length
            }
            all
        }

        fun child(type: Int) = children.firstOrNull { it.type == type }
        fun byte(at: Int) = main[start + at].toInt() and 0xFF
        fun short(at: Int) = byte(at) or (byte(at + 1) shl 8)
        fun signed(at: Int) = short(at).toShort().toInt()
        fun int(at: Int) = short(at) or (short(at + 2) shl 16)
    }

    private class Look(
        var size: Int? = null, var color: Int? = null, var font: Int? = null, var style: Int = 0, var styleMask: Int = 0, var raised: Int = 0,
        var align: Int? = null, var hasBullet: Boolean? = null, var bullet: Char? = null, var bulletColor: Int? = null, var line: Int? = null, var before: Int? = null, var after: Int? = null,
        var margin: Int? = null, var indent: Int? = null
    ) {
        fun over(below: Look?) = if (below == null) this else Look(
            size ?: below.size, color ?: below.color, font ?: below.font, (style and styleMask) or (below.style and styleMask.inv()), styleMask or below.styleMask, raised,
            align ?: below.align, hasBullet ?: below.hasBullet, bullet ?: below.bullet, bulletColor ?: below.bulletColor, line ?: below.line, before ?: below.before, after ?: below.after,
            margin ?: below.margin, indent ?: below.indent
        )
    }

    private inner class Cursor(val record: Record, var at: Int = 0) {
        val hasMore get() = at + 4 <= record.length
        fun short() = record.signed(at).also { at += 2 }
        fun int() = record.int(at).also { at += 4 }

        fun paragraph(look: Look) {
            val mask = int()
            fun has(bit: Int) = mask and (1 shl bit) != 0
            if (mask and 0xF != 0) { val flags = short(); if (has(0)) look.hasBullet = flags and 1 != 0 }
            if (has(7)) look.bullet = short().toChar()
            if (has(4)) short()
            if (has(6)) short()
            if (has(5)) look.bulletColor = int()
            if (has(11)) look.align = short()
            if (has(12)) look.line = short()
            if (has(13)) look.before = short()
            if (has(14)) look.after = short()
            if (has(8)) look.margin = short()
            if (has(10)) look.indent = short()
            if (has(15)) short()
            if (has(20)) { val stops = short(); at += stops.coerceAtLeast(0) * 4 }
            if (has(16)) short()
            if (mask and 0xE0000 != 0) short()
            if (has(21)) short()
        }

        fun letters(look: Look) {
            val mask = int()
            fun has(bit: Int) = mask and (1 shl bit) != 0
            if (mask and 0xFFFF != 0) { look.style = short(); look.styleMask = mask and 0xFFFF }
            if (has(16)) look.font = short()
            for (bit in 21..23) if (has(bit)) short()
            if (has(17)) look.size = short()
            if (has(18)) look.color = int()
            if (has(19)) look.raised = short()
        }
    }

    /** What a slide takes from the slide under it: its colours, and how each kind of text looks at each level. */
    private inner class Master(val record: Record, below: Master?) {
        val colors: IntArray = record.children.firstOrNull { it.type == 2032 && it.instance == 1 }?.let { atom -> IntArray(8) { atom.int(it * 4) and 0xFFFFFF } } ?: below?.colors ?: intArrayOf(0xFFFFFF, 0, 0x808080, 0, 0x99CC00, 0xCC3333, 0xFFCCCC, 0xB2B2B2)
        val looks: Map<Int, List<Look>> = (below?.looks ?: emptyMap()) + record.children.filter { it.type == 4003 }.mapNotNull { atom -> runCatching { atom.instance to levels(atom) }.getOrNull() }
        private fun levels(atom: Record): List<Look> {
            val cursor = Cursor(atom)
            val all = mutableListOf<Look>()
            repeat(cursor.short().coerceIn(0, 5)) {
                if (atom.instance >= 5) cursor.short()
                val look = Look()
                cursor.paragraph(look)
                cursor.letters(look)
                all.add(look.over(all.lastOrNull()))
            }
            return all
        }
    }

    private val masters = mutableMapOf<Int, Master>()

    private fun list(kind: Int) = document.children.filter { it.type == 4080 && it.instance == kind }.flatMap { it.children }

    private val masterPlaces = list(1).filter { it.type == 1011 }.associate { it.int(12) to it.int(0) }

    private fun masterOf(id: Int, depth: Int = 0): Master? {
        masters[id]?.let { return it }
        val record = masterPlaces[id]?.let(places::get)?.let(::recordAt) ?: return null
        val below = record.child(1007)?.int(12)?.takeIf { it != 0 && it != id && depth < 4 }?.let { masterOf(it, depth + 1) }
        val common = document.child(1010)?.children?.filter { it.type == 4003 }
        return Master(record, below ?: if (common.isNullOrEmpty()) null else Master(document.child(1010)!!, null)).also { masters[id] = it }
    }

    fun html(): String {
        val page = StringBuilder("<body>")
        // The outline holds the words of the titles and lists, one group for each slide
        val slides = mutableListOf<Pair<Record, MutableList<MutableList<Record>>>>()
        for (atom in list(0)) when (atom.type) {
            1011 -> slides.add(atom to mutableListOf())
            3999 -> slides.lastOrNull()?.second?.add(mutableListOf(atom))
            else -> slides.lastOrNull()?.second?.lastOrNull()?.add(atom)
        }
        check(slides.isNotEmpty())
        for ((atom, outline) in slides.take(500)) {
            val slide = places[atom.int(0)]?.let(::recordAt) ?: continue
            val info = slide.child(1007)
            val master = info?.int(12)?.let(::masterOf)
            val flags = info?.int(20) ?: 7
            val look = Master(slide, master).let { own -> if (flags and 2 != 0 && master != null) master else own }
            page.append("<div class=\"slide\" style=\"position:relative;overflow:hidden;font-family:sans-serif;margin:0 auto 12px;box-shadow:0 2px 10px rgba(0,0,0,.18);width:${px(width)};height:${px(height)};")
            val ground = (if (flags and 4 != 0) master?.record else slide)?.let(::drawing)
            page.append(background(ground?.child(0xF004), look)).append("\">")
            if (flags and 1 != 0 && master != null) shapes(drawing(master.record)?.child(0xF003), look, emptyList(), page, isMaster = true)
            shapes(drawing(slide)?.child(0xF003), look, outline, page, isMaster = false)
            page.append("</div>")
        }
        return page.append("</body>").toString()
    }

    private fun drawing(slide: Record) = slide.child(1036)?.child(0xF002)

    /** Slides are measured in 576ths of an inch. */
    private fun px(value: Number) = String.format(Locale.US, "%.1fpx", value.toDouble() / 6)

    private fun rgb(color: Int) = String.format(Locale.US, "#%02x%02x%02x", color and 0xFF, color shr 8 and 0xFF, color shr 16 and 0xFF)

    /** A colour of a drawing: either itself, or one of the eight colours of the slide. */
    private fun paint(value: Int, look: Master) = rgb(if (value ushr 24 == 0x08) look.colors[value and 7] else value and 0xFFFFFF)

    private fun ink(value: Int, look: Master) = rgb(if (value ushr 24 in 0..7) look.colors[value ushr 24] else value and 0xFFFFFF)

    private inner class Options(shape: Record) {
        val values = mutableMapOf<Int, Int>()
        val extra = mutableMapOf<Int, Pair<Int, Int>>() // the place and length of longer values

        init {
            for (table in shape.children.filter { it.type == 0xF00B || it.type == 0xF122 }) {
                var more = table.instance * 6
                repeat(table.instance) { i ->
                    if (i * 6 + 6 > table.length) return@repeat
                    val id = table.short(i * 6)
                    val value = table.int(i * 6 + 2)
                    values[id and 0x3FFF] = value
                    if (id and 0x8000 != 0) {
                        if (value > 0 && more + value <= table.length) extra[id and 0x3FFF] = table.start + more to value
                        more += value.coerceAtLeast(0)
                    }
                }
            }
        }

        operator fun get(id: Int) = values[id]
        fun isOn(id: Int, bit: Int, normally: Boolean) = values[id]?.let { if (it and (1 shl (bit + 16)) != 0) it and (1 shl bit) != 0 else null } ?: normally
        val alpha get() = values[0x182]?.let { it / 65536.0 } ?: 1.0
    }

    private fun background(shape: Record?, look: Master): String {
        val options = shape?.let(::Options) ?: return "background:${rgb(look.colors[0])};"
        return "background:${fill(options, look, isShape = false) ?: rgb(look.colors[0])};"
    }

    private fun fill(options: Options, look: Master, isShape: Boolean): String? {
        if (isShape && !options.isOn(0x1BF, 4, true)) return null
        val first = options[0x181]?.let { paint(it, look) } ?: if (isShape) "#ffffff" else rgb(look.colors[0])
        return when (options[0x180] ?: 0) {
            2, 3 -> picture(options[0x186])?.let { "$first url($it) ${if (options[0x180] == 3) "0 0/100% 100% no-repeat" else "repeat"}" } ?: first
            4, 5, 6, 7 -> {
                val second = options[0x183]?.let { value -> if (value ushr 24 == 0x10) null else paint(value, look) } ?: "#ffffff"
                val angle = 180 - (options[0x18B] ?: 0) / 65536
                if (options[0x180] == 7 || options[0x180] == 4) {
                    val middle = options[0x18C] ?: 0
                    if (middle in 1..99) "linear-gradient(${angle}deg,$first,$second $middle%,$first)" else if (middle >= 100) "linear-gradient(${angle}deg,$first,$second)" else "linear-gradient(${angle}deg,$second,$first)"
                } else "radial-gradient($second,$first)"
            }
            else -> first
        }
    }

    private fun picture(number: Int?): String? = runCatching {
        val at = blips.getOrNull((number ?: return null) - 1) ?: return null
        if (at < 0) return null
        val head = ByteBuffer.wrap(pictures).order(ByteOrder.LITTLE_ENDIAN)
        val instance = (head.getShort(at).toInt() and 0xFFFF) ushr 4
        val type = head.getShort(at + 2).toInt() and 0xFFFF
        val length = head.getInt(at + 4)
        val ids = if (instance and 1 != 0) 32 else 16
        val start = at + 8 + ids
        val (kind, bytes) = when (type) {
            0xF01A, 0xF01B -> (if (type == 0xF01A) "x-emf" else "x-wmf") to pictures.copyOfRange(start + 34, at + 8 + length).let { data ->
                if (pictures[start + 32].toInt() == 0) InflaterInputStream(data.inputStream()).use { it.upTo(8 * 1024 * 1024) } else data
            }
            0xF01D, 0xF02A -> "jpeg" to pictures.copyOfRange(start + 1, at + 8 + length)
            0xF01E -> "png" to pictures.copyOfRange(start + 1, at + 8 + length)
            0xF01F -> "bmp" to bmp(pictures.copyOfRange(start + 1, at + 8 + length))
            else -> return null
        }
        budget -= bytes.size
        if (budget < 0) null else "data:image/$kind;base64," + Base64.encodeToString(bytes, Base64.NO_WRAP)
    }.getOrNull()

    /** These pictures come without the first 14 bytes of a .bmp file. */
    private fun bmp(data: ByteArray): ByteArray {
        val head = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN)
        val bits = head.getShort(14).toInt()
        val colors = head.getInt(32).let { if (it == 0 && bits <= 8) 1 shl bits else it }
        return ByteBuffer.allocate(14 + data.size).order(ByteOrder.LITTLE_ENDIAN).put('B'.code.toByte()).put('M'.code.toByte()).putInt(14 + data.size).putInt(0).putInt(14 + head.getInt(0) + colors * 4).put(data).array()
    }

    private class Place(val x: Double, val y: Double, val width: Double, val height: Double)

    private fun shapes(group: Record?, look: Master, outline: List<List<Record>>, page: StringBuilder, isMaster: Boolean, depth: Int = 0, inside: (Place) -> Place = { it }) {
        if (group == null || depth > 12) return
        group.children.forEachIndexed { index, item ->
            // One shape that cannot be read must not take the whole slide with it
            val length = page.length
            runCatching {
                if (item.type == 0xF004 && (index > 0)) shape(item, look, outline, page, isMaster, inside)
                if (item.type == 0xF003) {
                    val head = item.children.first()
                    val outer = place(head)?.let(inside)
                    val own = head.child(0xF009)
                    val into: (Place) -> Place = if (outer == null || own == null) inside else { place ->
                        val x = own.int(0); val y = own.int(4)
                        val across = outer.width / (own.int(8) - x).coerceAtLeast(1)
                        val down = outer.height / (own.int(12) - y).coerceAtLeast(1)
                        Place(outer.x + (place.x - x) * across, outer.y + (place.y - y) * down, place.width * across, place.height * down)
                    }
                    shapes(item, look, outline, page, isMaster, depth + 1, into)
                }
            }.onFailure { page.setLength(length) }
        }
    }

    private fun place(shape: Record): Place? {
        fun made(left: Int, top: Int, right: Int, bottom: Int) = Place(left.toDouble(), top.toDouble(), (right - left).toDouble(), (bottom - top).toDouble())
        shape.child(0xF00F)?.let { return made(it.int(0), it.int(4), it.int(8), it.int(12)) }
        val anchor = shape.child(0xF010) ?: return null
        return if (anchor.length >= 16) made(anchor.int(4), anchor.int(0), anchor.int(8), anchor.int(12)) else made(anchor.signed(2), anchor.signed(0), anchor.signed(4), anchor.signed(6))
    }

    private fun shape(shape: Record, look: Master, outline: List<List<Record>>, page: StringBuilder, isMaster: Boolean, inside: (Place) -> Place) {
        val head = shape.child(0xF00A) ?: return
        val flags = head.int(4)
        if (flags and 8 != 0) return // deleted
        val placeholder = shape.child(0xF011)?.child(3011)
        if (isMaster && placeholder != null) return // only shows where the slide puts its own text
        var place = place(shape)?.let(inside) ?: return
        val options = Options(shape)
        if (options.isOn(0x3BF, 1, false)) return // hidden
        val turn = (options[4] ?: 0) / 65536.0
        // The box of a shape that lies on its side is written down as if it stood upright
        if (abs(turn % 180).let { it in 45.0..135.0 }) place = Place(place.x + (place.width - place.height) / 2, place.y + (place.height - place.width) / 2, place.height, place.width)
        val type = head.instance
        val box = shape.child(0xF00D)
        val isText = box != null
        page.append("<div style=\"position:absolute;left:${px(place.x)};top:${px(place.y)};width:${px(place.width)};height:${px(place.height)};")
        if (turn != 0.0) page.append("transform:rotate(${String.format(Locale.US, "%.1f", turn)}deg);")
        page.append("\">")

        val flip = if (flags and 0xC0 != 0) "transform:scale(${if (flags and 0x40 != 0) -1 else 1},${if (flags and 0x80 != 0) -1 else 1});" else ""
        val blip = picture(options[0x104])
        if (blip != null) {
            val crop = (0x100..0x103).map { (options[it] ?: 0) / 65536.0 } // top, bottom, left, right
            val across = 1 / (1 - crop[2] - crop[3]).coerceAtLeast(0.01)
            val down = 1 / (1 - crop[0] - crop[1]).coerceAtLeast(0.01)
            page.append("<div style=\"position:absolute;inset:0;top:0;left:0;width:100%;height:100%;overflow:hidden;$flip\"><img src=\"$blip\" style=\"position:absolute;")
            page.append(String.format(Locale.US, "width:%.2f%%;height:%.2f%%;left:%.2f%%;top:%.2f%%\"></div>", across * 100, down * 100, -crop[2] * across * 100, -crop[0] * down * 100))
        } else figure(type, options, look, place, flip, isText, placeholder != null, page)
        if (box != null) text(box, options, look, outline, placeholder, page)
        page.append("</div>")
    }

    /** The outline of a shape in a box of 100 by 100. */
    private fun figure(type: Int, options: Options, look: Master, place: Place, flip: String, isText: Boolean, isPlaceholder: Boolean, page: StringBuilder) {
        // A plain text box has neither colour nor border until it is given one
        val isPlain = isPlaceholder || type == 202 || (type == 1 && isText && options[0x1BF] == null && options[0x181] == null)
        val isLine = type == 20 || type in 32..40
        val fill = if (isLine || (isPlain && options[0x1BF] == null && options[0x181] == null) || (type == 0 && options.extra[0x145] == null) || type == 75) null else fill(options, look, isShape = true)
        val hasLine = options.isOn(0x1FF, 3, !isPlain && type != 75 && type != 0 || (options[0x1C0] != null && !isPlaceholder))
        if (fill == null && !hasLine) return
        val line = if (hasLine) paint(options[0x1C0] ?: 0x08000001, look) else "none"
        val thick = (options[0x1CB] ?: 9525) / 9525.0
        val path = when (type) {
            0 -> freehand(options)
            3 -> "M0 50A50 50 0 1 1 100 50A50 50 0 1 1 0 50Z"
            4 -> "M50 0L100 50L50 100L0 50Z"
            5 -> "M50 0L100 100L0 100Z"
            6 -> "M0 0L100 100L0 100Z"
            7 -> "M25 0L100 0L75 100L0 100Z"
            8 -> "M0 0L100 0L78 100L22 100Z"
            9 -> "M25 0L75 0L100 50L75 100L25 100L0 50Z"
            10 -> "M29 0L71 0L100 29L100 71L71 100L29 100L0 71L0 29Z"
            11 -> "M25 0L75 0L75 25L100 25L100 75L75 75L75 100L25 100L25 75L0 75L0 25L25 25Z"
            12 -> "M50 0L61 38L100 38L69 62L81 100L50 77L19 100L31 62L0 38L39 38Z"
            13 -> "M0 25L75 25L75 0L100 50L75 100L75 75L0 75Z"
            15 -> "M0 0L75 0L100 50L75 100L0 100Z"
            55 -> "M0 0L75 0L100 50L75 100L0 100L25 50Z"
            66 -> "M100 25L25 25L25 0L0 50L25 100L25 75L100 75Z"
            67 -> "M25 0L25 75L0 75L50 100L100 75L75 75L75 0Z"
            68 -> "M25 100L25 25L0 25L50 0L100 25L75 25L75 100Z"
            69 -> "M0 50L20 0L20 25L80 25L80 0L100 50L80 100L80 75L20 75L20 100Z"
            20, 32 -> "M0 0L100 100"
            in 33..36 -> "M0 0L50 0L50 100L100 100"
            in 37..40 -> "M0 0C50 0 50 100 100 100"
            else -> null
        }
        if (path == null) {
            // A box, with round corners where it asks for them
            val round = if (type == 2) minOf(place.width, place.height) * ((options[0x147] ?: 3600) / 21600.0) else 0.0
            page.append("<div style=\"position:absolute;top:0;left:0;width:100%;height:100%;box-sizing:border-box;opacity:${options.alpha};$flip")
            if (fill != null) page.append("background:$fill;")
            if (hasLine) page.append(String.format(Locale.US, "border:%.1fpx solid %s;", thick, line))
            page.append("border-radius:${px(round)}\"></div>")
            return
        }
        // Inside a drawing there are no gradients of the page, so it takes the first colour
        val inner = fill?.let { if (it.startsWith("#")) it.take(7) else paint(options[0x181] ?: 0xFFFFFF, look) } ?: "none"
        page.append("<svg viewBox=\"0 0 100 100\" preserveAspectRatio=\"none\" style=\"position:absolute;top:0;left:0;width:100%;height:100%;overflow:visible;$flip\"><path d=\"$path\" fill=\"$inner\" fill-opacity=\"${options.alpha}\" stroke=\"$line\" ")
        page.append(String.format(Locale.US, "stroke-width=\"%.1f\" vector-effect=\"non-scaling-stroke\"/></svg>", thick))
    }

    private fun freehand(options: Options): String? {
        val (at, length) = options.extra[0x145] ?: return null
        val data = ByteBuffer.wrap(main).order(ByteOrder.LITTLE_ENDIAN)
        val count = data.getShort(at).toInt() and 0xFFFF
        val size = data.getShort(at + 4).toInt() and 0xFFFF
        val isSmall = size == 0xFFF0 || size == 4
        val left = options[0x140] ?: 0; val top = options[0x141] ?: 0
        val across = ((options[0x142] ?: 21600) - left).coerceAtLeast(1); val down = ((options[0x143] ?: 21600) - top).coerceAtLeast(1)
        val points = (0 until count).takeWhile { 6 + (it + 1) * (if (isSmall) 4 else 8) <= length }.map {
            val x = if (isSmall) data.getShort(at + 6 + it * 4).toInt() else data.getInt(at + 6 + it * 8)
            val y = if (isSmall) data.getShort(at + 8 + it * 4).toInt() else data.getInt(at + 10 + it * 8)
            String.format(Locale.US, "%.2f %.2f", (x - left) * 100.0 / across, (y - top) * 100.0 / down)
        }
        val steps = options.extra[0x146] ?: return points.joinToString("L", "M")
        val path = StringBuilder()
        var next = 0
        for (i in 0 until (data.getShort(steps.first).toInt() and 0xFFFF)) {
            if (6 + (i + 1) * 2 > steps.second) break
            val step = data.getShort(steps.first + 6 + i * 2).toInt() and 0xFFFF
            when (step ushr 13) {
                0 -> repeat((step and 0x1FFF).coerceAtLeast(1)) { points.getOrNull(next++)?.let { path.append("L$it") } }
                1 -> repeat((step and 0x1FFF).coerceAtLeast(1)) { if (next + 3 <= points.size) path.append("C${points[next]} ${points[next + 1]} ${points[next + 2]}"); next += 3 }
                2 -> points.getOrNull(next++)?.let { path.append("M$it") }
                3 -> path.append("Z")
                4 -> break
            }
        }
        return path.toString().ifEmpty { null }
    }

    private fun text(box: Record, options: Options, look: Master, outline: List<List<Record>>, placeholder: Record?, page: StringBuilder) {
        val atoms = box.child(3998)?.int(0)?.let(outline::getOrNull) ?: box.children
        val kind = atoms.firstOrNull { it.type == 3999 }?.int(0) ?: 4
        val words = atoms.firstOrNull { it.type == 4000 }?.let { String(main, it.start, it.length, Charsets.UTF_16LE) }
            ?: atoms.firstOrNull { it.type == 4008 }?.let { String(main, it.start, it.length, Charsets.ISO_8859_1) } ?: return
        if (words.isBlank()) return
        val length = words.length + 1
        val paragraphs = arrayOfNulls<Look>(length)
        val levels = IntArray(length)
        val letters = arrayOfNulls<Look>(length)
        atoms.firstOrNull { it.type == 4001 }?.let { atom ->
            runCatching {
                val cursor = Cursor(atom)
                var at = 0
                while (at < length && cursor.hasMore) {
                    val count = cursor.int().coerceAtLeast(1)
                    val level = cursor.short().coerceIn(0, 4)
                    val own = Look().also(cursor::paragraph)
                    for (i in at until minOf(length, at + count)) { paragraphs[i] = own; levels[i] = level }
                    at += count
                }
                at = 0
                while (at < length && cursor.hasMore) {
                    val count = cursor.int().coerceAtLeast(1)
                    val own = Look().also(cursor::letters)
                    for (i in at until minOf(length, at + count)) letters[i] = own
                    at += count
                }
            }
        }
        // Half and quarter lists look like the full list, and a centred title like a title
        val base = look.looks[kind] ?: look.looks[when (kind) { 5, 7, 8 -> 1; 6 -> 0; else -> 4 }]
        val under = look.looks[when (kind) { 5, 7, 8 -> 1; 6 -> 0; else -> kind }]
        fun below(level: Int) = (base?.getOrNull(level) ?: base?.lastOrNull())?.over(under?.getOrNull(level))

        val anchor = options[0x87] ?: if (kind == 0 || kind == 6) 1 else 0
        fun inset(id: Int, normally: Int) = String.format(Locale.US, "%.1fpx", (options[id] ?: normally) / 9525.0)
        page.append("<div style=\"position:absolute;top:0;left:0;width:100%;height:100%;box-sizing:border-box;display:flex;flex-direction:column;justify-content:")
        page.append(when (anchor % 3) { 1 -> "center"; 2 -> "flex-end"; else -> "flex-start" })
        page.append(";padding:${inset(0x82, 45720)} ${inset(0x83, 91440)} ${inset(0x84, 45720)} ${inset(0x81, 91440)};${if (options[0x85] == 2) "white-space:nowrap;" else ""}\"><div>")
        var at = 0
        for (line in words.trimEnd('\r').split('\r')) {
            val level = levels[at.coerceAtMost(length - 1)]
            val shape = (paragraphs[at.coerceAtMost(length - 1)] ?: Look()).over(below(level))
            val first = (letters[at.coerceAtMost(length - 1)] ?: Look()).over(below(level))
            val size = (first.size ?: 18).coerceIn(1, 400)
            fun room(value: Int?) = value?.let { if (it >= 0) it / 100.0 * size * 4 / 3 else -it / 6.0 } ?: 0.0
            page.append("<p style=\"margin:0;white-space:pre-wrap;text-align:${when (shape.align) { 1 -> "center"; 2 -> "right"; 3 -> "justify"; else -> "left" }};")
            page.append(String.format(Locale.US, "padding-top:%.1fpx;padding-bottom:%.1fpx;", room(shape.before), room(shape.after)))
            page.append(shape.line.let { if (it != null && it < 0) "line-height:${px(-it)};" else String.format(Locale.US, "line-height:%.2f;", (it ?: 100) / 100.0 * 1.2) })
            val hasBullet = shape.hasBullet == true && line.isNotBlank()
            val margin = shape.margin ?: 0
            if (margin > 0 || hasBullet) page.append("padding-left:${px(margin)};text-indent:${px((shape.indent ?: 0) - margin)};")
            page.append("font-size:${size * 4 / 3.0}px\">")
            if (hasBullet) {
                val sign = shape.bullet?.let { if (it.code in 0xF000..0xF0FF || it.code < 0x20 || it in "§¨§lnuqvü") '•' else it } ?: '•'
                page.append("<span style=\"display:inline-block;text-indent:0;min-width:${px((margin - (shape.indent ?: 0)).coerceAtLeast(0))};color:${ink(shape.bulletColor ?: first.color ?: 0x01000000, look)}\">${escape("$sign")}</span>")
            }
            var from = 0
            while (from < line.length) {
                val own = letters[at + from]
                var to = from + 1
                while (to < line.length && letters[at + to] === own) to++
                val run = (own ?: Look()).over(below(level))
                page.append("<span style=\"color:${ink(run.color ?: 0x01000000, look)};font-size:${String.format(Locale.US, "%.1f", (run.size ?: 18).coerceIn(1, 400) * 4 / 3.0)}px;")
                run.font?.let(fonts::getOrNull)?.let { page.append("font-family:'${escape(it.filter { c -> c.isLetterOrDigit() || c in " -" })}',sans-serif;") }
                if (run.style and 1 != 0) page.append("font-weight:bold;")
                if (run.style and 2 != 0) page.append("font-style:italic;")
                if (run.style and 4 != 0) page.append("text-decoration:underline;")
                if (run.raised != 0) page.append("vertical-align:${if (run.raised > 0) "super" else "sub"};font-size:smaller;")
                page.append("\">").append(escape(line.substring(from, to)).replace("\u000B", "<br>")).append("</span>")
                from = to
            }
            if (line.isEmpty()) page.append("&nbsp;")
            page.append("</p>")
            at += line.length + 1
        }
        page.append("</div></div>")
    }

    private fun escape(text: String) = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;")
}

internal fun DirectoryNode.bytes(name: String): ByteArray = createDocumentInputStream(name).use { it.upTo(MAX_FILE.toInt()) }
