package com.example.ui.tools.docs

import android.util.Base64
import org.apache.poi.hssf.usermodel.HSSFDataFormatter
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.hwpf.converter.AbstractWordUtils
import org.apache.poi.hwpf.converter.WordToHtmlConverter
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem
import org.apache.poi.ss.usermodel.CellType
import java.io.File
import java.io.StringWriter
import java.util.Locale
import javax.xml.parsers.DocumentBuilderFactory
import javax.xml.transform.OutputKeys
import javax.xml.transform.TransformerFactory
import javax.xml.transform.dom.DOMSource
import javax.xml.transform.stream.StreamResult

/** Which of the Office programs before 2007 made this file. New files with a password look like this from outside too. */
internal fun oldKindOf(file: File): DocKind = runCatching {
    NPOIFSFileSystem(file, true).use { files ->
        when {
            files.root.hasEntry("EncryptedPackage") -> DocKind.Locked
            files.root.hasEntry("WordDocument") -> DocKind.OldWord
            files.root.hasEntry("PowerPoint Document") -> DocKind.OldSlides
            files.root.hasEntry("Workbook") || files.root.hasEntry("Book") -> DocKind.OldSheet
            else -> DocKind.Unknown
        }
    }
}.getOrDefault(DocKind.Unknown)

/** An old .doc as a page: its paragraphs, letters, tables and pictures. */
internal fun oldWordPage(file: File): String {
    var budget = 40 * 1024 * 1024
    val page = WordToHtmlConverter(DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument())
    page.setPicturesManager { content, _, _, _, _ ->
        budget -= content.size
        if (budget < 0) "" else "data:;base64," + Base64.encodeToString(content, Base64.NO_WRAP)
    }
    page.processDocument(file.inputStream().use(AbstractWordUtils::loadDoc))
    val text = StringWriter()
    TransformerFactory.newInstance().newTransformer().apply { setOutputProperty(OutputKeys.METHOD, "html") }.transform(DOMSource(page.document), StreamResult(text))
    return text.toString()
}

internal fun oldSlidesPage(file: File): String = NPOIFSFileSystem(file, true).use { OldSlides(it.root).html() }

internal fun readOldWorkbook(file: File): Document = NPOIFSFileSystem(file, true).use { files ->
    HSSFWorkbook(files.root, false).use { book ->
        val words = HSSFDataFormatter(Locale.US)
        var isCut = false
        val sheets = (0 until book.numberOfSheets).filterNot(book::isSheetHidden).map { number ->
            val rows = mutableListOf<MutableList<String>>()
            for (row in book.getSheetAt(number)) for (cell in row) {
                // The result of a formula is saved in the file, so nothing is worked out here
                val shown = when (if (cell.cellTypeEnum == CellType.FORMULA) cell.cachedFormulaResultTypeEnum else cell.cellTypeEnum) {
                    CellType.NUMERIC -> runCatching { words.formatRawCellContents(cell.numericCellValue, cell.cellStyle.dataFormat.toInt(), cell.cellStyle.dataFormatString) }.getOrElse { "${cell.numericCellValue}" }
                    CellType.STRING -> cell.richStringCellValue.string
                    CellType.BOOLEAN -> if (cell.booleanCellValue) "TRUE" else "FALSE"
                    else -> ""
                }
                if (shown.isBlank()) continue
                if (row.rowNum >= MAX_ROWS || cell.columnIndex >= MAX_COLUMNS) { isCut = true; continue }
                while (rows.size <= row.rowNum) rows.add(mutableListOf())
                while (rows[row.rowNum].size <= cell.columnIndex) rows[row.rowNum].add("")
                rows[row.rowNum][cell.columnIndex] = shown
            }
            Sheet(book.getSheetName(number), rows)
        }
        Document(sheets = sheets, isCut = isCut)
    }
}
