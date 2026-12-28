package com.example.ui.tools.grades

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.TextUtils
import android.text.TextPaint
import androidx.core.content.FileProvider
import com.example.data.CourseTerm
import com.example.data.GradeAssessment
import com.example.data.GradeCourse
import java.io.File
import java.time.LocalDate
import java.util.Locale

/** One line of the grade record. [letter] is null while the course has no result at all. */
class RecordRow(val course: GradeCourse, val letter: String?, val points: Double?, val isFinal: Boolean)

class RecordTerm(val term: CourseTerm, val courses: List<RecordRow>) {
    val gpa: Double? get() = GradeRecord.gpaOf(courses)
}

/** All courses of a student by year and semester. It is worked out from the results each time, so it is always up to date. */
class GradeRecord(val terms: List<RecordTerm>) {
    private val rows get() = terms.flatMap { it.courses }
    val gpa: Double? get() = gpaOf(rows)
    /** The credit hours that count in the GPA. */
    val credits: Int get() = rows.filter { it.points != null }.sumOf { it.course.creditHours }

    companion object {
        fun gpaOf(rows: List<RecordRow>): Double? {
            val graded = rows.filter { it.points != null }
            if (graded.isEmpty()) return null
            return graded.sumOf { it.points!! * it.course.creditHours.coerceAtLeast(1) } / graded.sumOf { it.course.creditHours.coerceAtLeast(1) }
        }

        fun of(courses: List<GradeCourse>, assessments: List<GradeAssessment>, terms: Map<String, CourseTerm>): GradeRecord {
            val rows = courses.map { course ->
                val term = terms[course.id]
                val grades = GradeCalculator.analyze(course, assessments)
                val letter = term?.letter ?: grades.average?.let(GradeCalculator::letter)
                val points = letter?.let { own -> GradeCalculator.scale.firstOrNull { it.second == own }?.third }
                (term?.copy(letter = null) ?: CourseTerm()) to RecordRow(course, letter, points, term?.letter != null || grades.leftWeight < 0.001)
            }
            // What has no semester yet comes last
            return GradeRecord(rows.groupBy({ it.first }, { it.second }).toList().sortedBy { (term, _) -> if (term.year == 0) 999 else term.year * 10 + term.semester }.map { (term, own) -> RecordTerm(term, own.sortedBy { it.course.courseName }) })
        }
    }
}

private const val WIDTH = 595 // A4 in points
private const val HEIGHT = 842
private const val EDGE = 48f

/** The record as an A4 file, to print or to send. */
fun writeRecord(file: File, record: GradeRecord, student: String, termName: (CourseTerm) -> String, t: (String) -> String) {
    val document = PdfDocument()
    var number = 0
    var page: PdfDocument.Page? = null
    drawRecord(record, student, termName, t) {
        page?.let(document::finishPage)
        document.startPage(PdfDocument.PageInfo.Builder(WIDTH, HEIGHT, ++number).create()).also { page = it }.canvas
    }
    page?.let(document::finishPage)
    file.parentFile?.mkdirs()
    file.outputStream().use(document::writeTo)
    document.close()
}

/** Draws the record on as many sheets as it needs; each comes from [newPage]. */
internal fun drawRecord(record: GradeRecord, student: String, termName: (CourseTerm) -> String, t: (String) -> String, newPage: () -> Canvas) {
    val bold = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { textSize = 12f; typeface = Typeface.DEFAULT_BOLD; color = 0xFF0F172A.toInt() }
    val plain = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { textSize = 11f; color = 0xFF0F172A.toInt() }
    val quiet = TextPaint(plain).apply { color = 0xFF475569.toInt() }
    val title = TextPaint(bold).apply { textSize = 20f }
    val green = TextPaint(bold).apply { color = 0xFF047857.toInt() }
    val line = Paint().apply { color = 0xFFCBD5E1.toInt(); strokeWidth = 0.7f }
    var page: Canvas? = null
    var y = 0f
    fun next(space: Float) {
        if (page != null && y + space < HEIGHT - EDGE) { y += space; return }
        page = newPage()
        y = EDGE + space
    }
    fun text(words: String, x: Float, paint: TextPaint, room: Float) = page!!.drawText(TextUtils.ellipsize(words, paint, room, TextUtils.TruncateAt.END).toString(), x, y, paint)
    fun right(words: String, x: Float, paint: TextPaint) = page!!.drawText(words, x - paint.measureText(words), y, paint)
    val end = WIDTH - EDGE

    next(20f); text(t("gpa_file_title"), EDGE, title, end - EDGE)
    next(20f); text(listOf(student, LocalDate.now().toString()).filter { it.isNotBlank() }.joinToString(", "), EDGE, quiet, end - EDGE)
    next(24f); text("${t("gpa_all")}: ${number(record.gpa)} / 4.00", EDGE, green, 300f)
    right(t("gpa_credits").replace("{n}", "${record.credits}"), end, quiet)
    record.terms.forEach { term ->
        next(34f); text(termName(term.term), EDGE, bold, 330f)
        right("GPA ${number(term.gpa)}", end, green)
        next(8f); page!!.drawLine(EDGE, y, end, y, line)
        term.courses.forEach { row ->
            next(18f); text(row.course.courseName, EDGE, plain, 290f)
            right(t("gpa_credits").replace("{n}", "${row.course.creditHours}"), 440f, quiet)
            right(row.letter ?: "-", 490f, bold)
            right(number(row.points), end, plain)
        }
    }
    next(34f); text(t("gpa_file_note"), EDGE, quiet, end - EDGE)
}

private fun number(value: Double?) = value?.let { String.format(Locale.US, "%.2f", it) } ?: "-"

fun shareRecord(context: Context, record: GradeRecord, student: String, termName: (CourseTerm) -> String, t: (String) -> String) {
    val file = File(context.cacheDir, "exports/Temhiro grades.pdf")
    writeRecord(file, record, student, termName, t)
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.scans", file)
    val send = Intent(Intent.ACTION_SEND).setType("application/pdf").putExtra(Intent.EXTRA_STREAM, uri).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    send.clipData = ClipData.newRawUri(null, uri)
    context.startActivity(Intent.createChooser(send, null))
}
