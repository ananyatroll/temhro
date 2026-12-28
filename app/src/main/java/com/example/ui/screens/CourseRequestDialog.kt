package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.example.ui.StudyViewModel
import com.example.ui.StudyViewModel.CourseRequestState
import com.example.ui.api.CourseRequest
import com.example.ui.components.ChipRow
import com.example.ui.components.ChoiceChip
import com.example.ui.components.Labelled
import com.example.ui.components.PopupCard
import com.example.ui.components.PrimaryButton
import com.example.ui.components.QuietButton
import com.example.ui.components.TextInput
import com.example.ui.components.closing
import com.example.ui.theme.mutedText

private const val LONGEST_ANSWER = 100

/** Asks for a course that is not in the list. What the student chose and searched for before is filled in already. */
@Composable
fun CourseRequestDialog(viewModel: StudyViewModel, department: String, year: Int, semester: Int, searched: String, t: (String) -> String, onDismiss: () -> Unit) {
    val state by viewModel.courseRequest.collectAsState()
    var myDepartment by rememberSaveable { mutableStateOf(department) }
    var university by rememberSaveable { mutableStateOf("") }
    var myYear by rememberSaveable { mutableIntStateOf(year) }
    var mySemester by rememberSaveable { mutableIntStateOf(semester) }
    var course by rememberSaveable { mutableStateOf(searched.trim()) }
    var code by rememberSaveable { mutableStateOf("") }
    var isNew by rememberSaveable { mutableStateOf(true) }
    LaunchedEffect(Unit) { if (isNew) viewModel.courseRequest.value = CourseRequestState.Writing; isNew = false }

    val isSending = state == CourseRequestState.Sending
    val isSent = state == CourseRequestState.Sent && !isNew
    val isComplete = listOf(myDepartment, university, course).all { it.isNotBlank() } && myYear > 0 && mySemester > 0
    PopupCard(
        onDismiss = onDismiss,
        actions = {
            if (isSent) PrimaryButton(t("request_done"), null, "request_done", Modifier.fillMaxWidth(), onClick = closing(onDismiss))
            else {
                PrimaryButton(t(if (isSending) "request_sending" else "request_send"), null, "request_send", Modifier.fillMaxWidth(), enabled = isComplete && !isSending) {
                    viewModel.requestCourse(CourseRequest(myDepartment.trim(), university.trim(), "$myYear", "$mySemester", course.trim(), code.trim()))
                }
                QuietButton(t("btn_cancel"), "request_cancel", Modifier.fillMaxWidth(), onClick = closing(onDismiss))
            }
        }
    ) {
        Text(t(if (isSent) "request_sent_title" else "course_request_title"), style = MaterialTheme.typography.titleLarge, modifier = Modifier.semantics { heading() })
        if (isSent) {
            Text(
                t("request_sent").replace("{course}", course.trim()), style = MaterialTheme.typography.bodyLarge, color = mutedText,
                modifier = Modifier.testTag("request_sent").semantics { liveRegion = LiveRegionMode.Polite }
            )
            return@PopupCard
        }
        Text(t("course_request_note"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            TextInput(myDepartment, { myDepartment = it.take(LONGEST_ANSWER) }, t("request_department"), "request_department", capitals = KeyboardCapitalization.Words)
            TextInput(university, { university = it.take(LONGEST_ANSWER) }, t("request_university"), "request_university", example = t("request_university_example"), capitals = KeyboardCapitalization.Words)
            Labelled(t("choose_year")) { ChipRow { (1..6).forEach { n -> ChoiceChip("$n", myYear == n, "request_year_$n") { myYear = n } } } }
            Labelled(t("request_semester")) { ChipRow { (1..2).forEach { n -> ChoiceChip("$n", mySemester == n, "request_semester_$n") { mySemester = n } } } }
            TextInput(course, { course = it.take(LONGEST_ANSWER) }, t("request_course_name"), "request_course", example = t("request_course_example"), capitals = KeyboardCapitalization.Words)
            TextInput(code, { code = it.take(LONGEST_ANSWER) }, t("request_course_code"), "request_code", capitals = KeyboardCapitalization.Characters)
            if (state == CourseRequestState.Failed || state == CourseRequestState.TooMany) Text(
                t(if (state == CourseRequestState.Failed) "request_failed" else "request_too_many"), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error,
                modifier = Modifier.testTag("request_problem").semantics { liveRegion = LiveRegionMode.Polite }
            )
        }
    }
}
