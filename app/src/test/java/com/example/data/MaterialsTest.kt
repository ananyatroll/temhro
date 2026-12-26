package com.example.data

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import java.io.File
import org.json.JSONObject
import org.junit.Assert.assertEquals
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
        val row = Regex("""ExamQuestion\((?:id = )?"([^"]+)".*(?:correctOption = |, )"([ABCD])", (?:explanation = )?"""")
        val written = sets.flatMap { file -> file.readLines().mapNotNull(row::find).map { it.groupValues[1] to it.groupValues[2] } }.toMap()
        val app = ApplicationProvider.getApplicationContext<Application>()
        val inApp = HashMap<String, String>()
        for (subjectId in LessonFiles.setsBySubject(app).keys) LessonFiles.read(app, subjectId).questions.forEach { if (!it.id.startsWith("soc_")) inApp[it.id] = it.correctOption }
        assertEquals(83250, inApp.size)
        val corrections = JSONObject(File("../materials/corrections.json").readText())
        val corrected = corrections.keys().asSequence().filter { corrections.getJSONObject(it).has("answer") }.associateWith { corrections.getJSONObject(it).getString("answer") }
        assertEquals(written + corrected, inApp)
    }
}
