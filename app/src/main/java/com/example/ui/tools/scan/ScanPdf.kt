package com.example.ui.tools.scan

import java.io.OutputStream
import java.util.Locale

/** A JPEG on a page. The place is in points of 1/72 inch, from the top left. */
class Placed(val jpeg: ByteArray, val pixelWidth: Int, val pixelHeight: Int, val left: Float, val top: Float, val width: Float, val height: Float)

class PaperPage(val width: Float, val height: Float, val pictures: List<Placed>)

const val A4_WIDTH = 595.28f
const val A4_HEIGHT = 841.89f
private const val POINTS_PER_MM = 72f / 25.4f

/** One scanned sheet over a whole page, as wide or as tall as A4. */
fun sheetPage(jpeg: ByteArray, width: Int, height: Int): PaperPage {
    val scale = if (height >= width) minOf(A4_WIDTH / width, A4_HEIGHT / height) else minOf(A4_HEIGHT / width, A4_WIDTH / height)
    return PaperPage(width * scale, height * scale, listOf(Placed(jpeg, width, height, 0f, 0f, width * scale, height * scale)))
}

/** The sides of a card in their real size on one A4 page, like a photocopy. */
fun cardPage(sides: List<Triple<ByteArray, Int, Int>>): PaperPage {
    val gap = 14 * POINTS_PER_MM
    var top = 30 * POINTS_PER_MM
    return PaperPage(A4_WIDTH, A4_HEIGHT, sides.map { (jpeg, width, height) ->
        val scale = CARD_WIDTH * POINTS_PER_MM / maxOf(width, height)
        Placed(jpeg, width, height, (A4_WIDTH - width * scale) / 2, top, width * scale, height * scale).also { top += it.height + gap }
    })
}

/** Android's own PDF writer keeps photos unpacked, which makes a page of several megabytes. Here the JPEG goes in as it is. */
fun writePdf(pages: List<PaperPage>, out: OutputStream) {
    var written = 0L
    val places = mutableListOf<Long>()
    fun put(bytes: ByteArray) { out.write(bytes); written += bytes.size }
    fun put(text: String) = put(text.toByteArray(Charsets.ISO_8859_1))
    fun begin() { places.add(written); put("${places.size} 0 obj\n") }
    fun n(value: Float) = String.format(Locale.US, "%.2f", value)

    put("%PDF-1.4\n%\u00e2\u00e3\u00cf\u00d3\n")
    // 1 is the start, 2 the list of pages. After that each page has itself, its drawing and its pictures
    var next = 3
    val numbers = pages.map { page -> next.also { next += 2 + page.pictures.size } }
    begin(); put("<< /Type /Catalog /Pages 2 0 R >>\nendobj\n")
    begin(); put("<< /Type /Pages /Count ${pages.size} /Kids [${numbers.joinToString(" ") { "$it 0 R" }}] >>\nendobj\n")
    pages.forEachIndexed { i, page ->
        val first = numbers[i] + 2
        val names = page.pictures.indices.joinToString(" ") { "/P$it ${first + it} 0 R" }
        begin(); put("<< /Type /Page /Parent 2 0 R /MediaBox [0 0 ${n(page.width)} ${n(page.height)}] /Resources << /XObject << $names >> >> /Contents ${numbers[i] + 1} 0 R >>\nendobj\n")
        val drawing = page.pictures.mapIndexed { p, it -> "q ${n(it.width)} 0 0 ${n(it.height)} ${n(it.left)} ${n(page.height - it.top - it.height)} cm /P$p Do Q\n" }.joinToString("")
        begin(); put("<< /Length ${drawing.length} >>\nstream\n${drawing}endstream\nendobj\n")
        page.pictures.forEach {
            begin(); put("<< /Type /XObject /Subtype /Image /Width ${it.pixelWidth} /Height ${it.pixelHeight} /ColorSpace /DeviceRGB /BitsPerComponent 8 /Filter /DCTDecode /Length ${it.jpeg.size} >>\nstream\n")
            put(it.jpeg); put("\nendstream\nendobj\n")
        }
    }
    val table = written
    put("xref\n0 ${places.size + 1}\n0000000000 65535 f \n")
    places.forEach { put(String.format(Locale.US, "%010d 00000 n \n", it)) }
    put("trailer\n<< /Size ${places.size + 1} /Root 1 0 R >>\nstartxref\n$table\n%%EOF\n")
}

private val pictureStart = Regex("/Filter /DCTDecode /Length (\\d+) >>\nstream\n")

/** The pictures inside a PDF that [writePdf] made, exactly as they went in. */
fun picturesIn(pdf: ByteArray): List<ByteArray> {
    val text = String(pdf, Charsets.ISO_8859_1)
    val pictures = mutableListOf<ByteArray>()
    var from = 0
    while (true) {
        val found = pictureStart.find(text, from) ?: return pictures
        val start = found.range.last + 1
        val end = start + (found.groupValues[1].toIntOrNull() ?: return pictures)
        if (end > pdf.size) return pictures
        pictures.add(pdf.copyOfRange(start, end))
        from = end
    }
}

fun pageCountOf(pdf: ByteArray): Int = Regex("/Count (\\d+)").find(String(pdf, 0, minOf(pdf.size, 400), Charsets.ISO_8859_1))?.groupValues?.get(1)?.toIntOrNull() ?: 0
