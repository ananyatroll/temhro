package com.example

import android.app.Application
import android.content.Context
import android.os.Looper
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.data.AppDatabase
import com.example.data.ProductCatalog
import com.example.data.StudyRepository
import com.example.data.UserProgress
import com.example.ui.ActivationState
import com.example.ui.api.ActivateRequest
import com.example.ui.api.ActivateResponse
import com.example.ui.api.EntitlementResponse
import com.example.ui.api.PackageDto
import com.example.ui.api.PriceResponse
import com.example.ui.api.RetryWhenServerIsBusy
import com.example.ui.api.TinatApiClient
import com.example.ui.api.TinatApiService
import com.example.ui.components.ActivationOverlay
import com.example.ui.theme.MyApplicationTheme
import java.net.ServerSocket
import kotlin.concurrent.thread
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import retrofit2.Response

private const val BAD_GATEWAY = "<html><body>502 Bad Gateway</body></html>"

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class ActivationTest {
  @get:Rule(order = -1) val viewModels = CloseViewModels()

  @get:Rule val rule = createComposeRule()

  private val app get() = ApplicationProvider.getApplicationContext<Application>()
  private val prefs get() = app.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
  private val repository get() = StudyRepository(AppDatabase.getDatabase(app).educationDao(), app)

  private class FakeServer(
    val activate: () -> Response<ActivateResponse> = { htmlError(502) },
    val entitlement: () -> Response<EntitlementResponse> = { htmlError(404) },
    val price: () -> Response<PriceResponse> = { htmlError(502) }
  ) : TinatApiService {
    @Volatile var entitlementCalls = 0
    override suspend fun activatePurchase(request: ActivateRequest) = activate()
    override suspend fun getEntitlement(authHeader: String) = entitlement().also { entitlementCalls++ }
    override suspend fun getPrice(productId: String) = price()
    override suspend fun requestCourse(request: com.example.ui.api.CourseRequest) = throw UnsupportedOperationException()
  }

  @Test
  fun theBotOpensWithThePackageAndThePriceComesFromTheServer() {
    TinatApiClient.testService = FakeServer(price = { Response.success(PriceResponse(true, 450)) })
    val viewModel = studyViewModel(app)
    viewModel.placeOrder(ProductCatalog.get("exit_exam")!!)
    waitFor { viewModel.purchaseRequest.value?.amount == 450 }
    val order = viewModel.purchaseRequest.value!!
    assertEquals(450, order.amount)
    assertEquals("exit_exam-en", viewModel.botLinkOf(order))
    viewModel.currentLanguage.value = "am"
    assertEquals("exit_exam-am", viewModel.botLinkOf(order))

    val longest = order.copy(productId = "university_marketing_management_course_mkt_y4_s2_import_export")
    assertEquals("u_marketing_management_course_mkt_y4_s2_import_export-am", viewModel.botLinkOf(longest))

    // The server can not be reached: the price of the app stays
    TinatApiClient.testService = FakeServer()
    viewModel.placeOrder(ProductCatalog.get("exit_exam")!!)
    assertEquals(300, viewModel.purchaseRequest.value?.amount)
  }

  @After fun useRealServerAgain() { TinatApiClient.testService = null }

  private fun waitFor(condition: () -> Boolean) {
    repeat(200) {
      shadowOf(Looper.getMainLooper()).idleFor(java.time.Duration.ofMillis(50))
      if (condition()) return
      Thread.sleep(25)
    }
    assertTrue(condition())
  }

  @Test
  fun aGoodCodeUnlocksThePackageAndShowsTheTick() {
    TinatApiClient.testService = FakeServer(activate = {
      Response.success(ActivateResponse(true, "token", PackageDto("euee_natural", "euee-prep", "EUEE Prep")))
    })
    runBlocking { repository.updateProgress(UserProgress(username = "Student")) }
    val viewModel = studyViewModel(app)
    viewModel.showPaymentVerificationScreen.value = true

    viewModel.activatePremiumWithRedeemCode("0911111111", "CODE", "euee")
    assertEquals(ActivationState.Checking, viewModel.activationState.value)
    waitFor { viewModel.activationState.value is ActivationState.Unlocked }

    assertEquals(ActivationState.Unlocked("EUEE Prep", "+251911111111"), viewModel.activationState.value)
    assertEquals(false, viewModel.showPaymentVerificationScreen.value)
    assertEquals("approved", runBlocking { repository.userProgress.first() }?.paymentStatus)
  }

  @Test
  fun aBadGatewayKeepsTheFormOpenWithAClearMessage() {
    TinatApiClient.testService = FakeServer()
    val viewModel = studyViewModel(app)
    viewModel.showPaymentVerificationScreen.value = true
    viewModel.activatePremiumWithRedeemCode("0911111111", "CODE", "euee")
    waitFor { viewModel.activationErrorMessage.value != null }
    waitFor { viewModel.activationState.value == null }
    assertTrue(viewModel.activationErrorMessage.value!!.startsWith("Our server is busy"))
    assertTrue(viewModel.showPaymentVerificationScreen.value)
  }

  @Test
  fun aSleepingServerNeverDeletesThePurchase() {
    prefs.edit().putString("access_token", "token").commit()
    val down = FakeServer()
    TinatApiClient.testService = down
    studyViewModel(app)
    waitFor { down.entitlementCalls == 1 }
    Thread.sleep(200)
    assertEquals("token", prefs.getString("access_token", null))

    TinatApiClient.testService = FakeServer(entitlement = {
      Response.error(401, """{"success":false,"error":"TOKEN_REVOKED"}""".toResponseBody("application/json".toMediaType()))
    })
    studyViewModel(app)
    waitFor { prefs.getString("access_token", null) == null }
  }

  @Test
  fun aRestartingServerIsTriedAgain() {
    val answers = ArrayDeque(listOf("502 Bad Gateway", "503 Service Unavailable", "200 OK"))
    ServerSocket(0).use { server ->
      thread(isDaemon = true) {
        while (answers.isNotEmpty()) server.accept().use { socket ->
          val reader = socket.getInputStream().bufferedReader()
          while (!reader.readLine().isNullOrEmpty()) Unit
          val body = answers.removeFirst()
          socket.getOutputStream().write("HTTP/1.1 $body\r\nContent-Length: 0\r\nConnection: close\r\n\r\n".toByteArray())
        }
      }
      val client = OkHttpClient.Builder().proxy(java.net.Proxy.NO_PROXY)
        .addInterceptor(RetryWhenServerIsBusy(listOf(1L, 1L))).build()
      val response = client.newCall(Request.Builder().url("http://127.0.0.1:${server.localPort}/").build()).execute()
      assertEquals(200, response.code)
    }
    assertTrue(answers.isEmpty())
  }

  @Test
  fun theOverlayShowsTheReceiptAndCloses() {
    val viewModel = studyViewModel(app)
    viewModel.activationState.value = ActivationState.Unlocked("EUEE Prep", "0911111111")
    rule.setContent {
      MyApplicationTheme {
        ActivationOverlay(viewModel.activationState.collectAsStateForTest(), "en") { viewModel.activationState.value = null }
      }
    }
    rule.waitForIdle()
    rule.onNodeWithText("EUEE Prep").assertExists()
    rule.onNodeWithTag("activation_done").performClick()
    rule.waitForIdle()
    assertNull(viewModel.activationState.value)
    rule.onNodeWithTag("activation_overlay").assertDoesNotExist()
  }
}

@androidx.compose.runtime.Composable
private fun <T> kotlinx.coroutines.flow.StateFlow<T>.collectAsStateForTest(): T {
  val state = androidx.compose.runtime.produceState(value, this) { collect { value = it } }
  return state.value
}

private fun <T> htmlError(code: Int): Response<T> =
  Response.error(code, BAD_GATEWAY.toResponseBody("text/html".toMediaType()))
