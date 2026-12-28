package com.example.data

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import java.io.File
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** The app's lessons against the materials they are made from: nothing lost and every answer the same, apart from the listed corrections. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MaterialsTest {

    @Test
    fun everyQuestionKeepsItsAnswer() {
        val sets = File("../materials/sets").listFiles { file -> file.name.endsWith("Questions.kt") }!!
        assertEquals(111, sets.size)
        val plan = JSONArray(File("../tools/courses.json").readText())
        val imported = List(plan.length()) { plan.getJSONObject(it).getString("set") }.toSet()
        assertEquals(281, imported.size)
        val row = Regex("""ExamQuestion\((?:id = )?"([^"]+)".*(?:correctOption = |, )"([ABCD])", (?:explanation = )?"""")
        fun answers(files: List<File>) = files.flatMap { file -> file.readLines().mapNotNull(row::find).map { it.groupValues[1] to it.groupValues[2] } }.toMap()
        val (replaced, kept) = sets.partition { it.name.removeSuffix("Questions.kt") in imported }
        val written = answers(kept)
        val app = ApplicationProvider.getApplicationContext<Application>()
        val inApp = HashMap<String, String>()
        for (subjectId in LessonFiles.setsBySubject(app).keys) LessonFiles.read(app, subjectId).questions.forEach { if (!it.id.startsWith("soc_") && "__" !in it.id) inApp[it.id] = it.correctOption }
        val corrections = JSONObject(File("../materials/corrections.json").readText())
        val later = File("../tools/fixes/questions.tsv").readLines().map { it.split("\t") }.filter { it[1] == "answer" }.associate { it[0] to it[2] }
        val corrected = corrections.keys().asSequence().filter { corrections.getJSONObject(it).has("answer") }.associateWith { corrections.getJSONObject(it).getString("answer") } + later
        assertEquals(750 * kept.size, written.size)
        // Broken questions were taken out and the department and exit questions are made anew, but one that stays keeps its answer
        for ((id, answer) in written) if (id in inApp) assertEquals(id, corrected[id] ?: answer, inApp[id])
        // Of a replaced set the app may still hold a question, and then with the answer it always had
        val earlier = answers(replaced)
        for ((id, answer) in inApp) if (id in earlier) assertEquals(id, corrected[id] ?: earlier[id], answer)
        // What came with the new files carries the name of its set
        val inFiles = File("src/main/assets/lessons").list()!!.map { it.removeSuffix(".json") }.toSet()
        val new = inApp.keys - written.keys - earlier.keys
        assertTrue("${new.size}", new.size > 150_000 && new.all { id -> id.substringBeforeLast("_q") in inFiles })
    }
}
