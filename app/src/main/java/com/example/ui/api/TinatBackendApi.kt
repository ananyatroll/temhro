package com.example.ui.api

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.example.ui.TranslationManager
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import org.json.JSONObject
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import java.net.ConnectException
import java.util.concurrent.TimeUnit

object TinatNetworkConfig {
    const val BASE_URL = "https://web-production-16f9b.up.railway.app/"
}

@JsonClass(generateAdapter = true)
data class ActivateRequest(
    @Json(name = "phone") val phone: String,
    @Json(name = "code") val code: String
)

@JsonClass(generateAdapter = true)
data class PackageDto(
    @Json(name = "id") val id: String? = null,
    /** Exactly what was bought. Null from bot versions that only send [id]. */
    @Json(name = "productId") val productId: String? = null,
    @Json(name = "name") val name: String? = null
)

@JsonClass(generateAdapter = true)
data class ActivateResponse(
    @Json(name = "success") val success: Boolean,
    @Json(name = "accessToken") val accessToken: String? = null,
    @Json(name = "package") val `package`: PackageDto? = null,
    @Json(name = "error") val error: String? = null
)

@JsonClass(generateAdapter = true)
data class EntitlementDto(
    @Json(name = "entitlementId") val entitlementId: String? = null,
    @Json(name = "packageKey") val packageKey: String? = null,
    @Json(name = "packageLabel") val packageLabel: String? = null,
    @Json(name = "activatedAt") val activatedAt: String? = null
)

@JsonClass(generateAdapter = true)
data class EntitlementResponse(
    @Json(name = "success") val success: Boolean,
    @Json(name = "package") val `package`: PackageDto? = null,
    @Json(name = "entitlement") val entitlement: EntitlementDto? = null,
    @Json(name = "error") val error: String? = null
)

@JsonClass(generateAdapter = true)
data class PurchaseRequestDto(
    @Json(name = "reference") val reference: String,
    @Json(name = "productId") val productId: String,
    @Json(name = "category") val category: String,
    @Json(name = "stream") val stream: String? = null,
    @Json(name = "academicYear") val academicYear: Int? = null,
    @Json(name = "department") val department: String? = null,
    @Json(name = "plan") val plan: String,
    @Json(name = "amount") val amount: Int,
    @Json(name = "currency") val currency: String = "ETB",
    @Json(name = "language") val language: String = "en"
)

@JsonClass(generateAdapter = true)
data class PurchaseRequestResponse(
    @Json(name = "success") val success: Boolean,
    @Json(name = "reference") val reference: String? = null,
    /** The price the bot will ask for; it can be changed there without a new app version. */
    @Json(name = "amount") val amount: Int? = null,
    @Json(name = "status") val status: String? = null,
    @Json(name = "error") val error: String? = null
)

interface TinatApiService {
    @POST("api/v1/android/activate")
    suspend fun activatePurchase(
        @Body request: ActivateRequest
    ): Response<ActivateResponse>

    @GET("api/v1/android/entitlement")
    suspend fun getEntitlement(
        @Header("Authorization") authHeader: String
    ): Response<EntitlementResponse>

    @POST("api/v1/android/purchase-request")
    suspend fun createPurchaseRequest(
        @Body request: PurchaseRequestDto
    ): Response<PurchaseRequestResponse>
}

/**
 * Tries again when the server is restarting ("bad gateway") or cannot be reached at all.
 * A request that was sent but never answered is not repeated here, the student does that.
 */
class RetryWhenServerIsBusy(private val waitsMs: List<Long> = listOf(800L, 2000L)) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): okhttp3.Response {
        for (wait in waitsMs) {
            try {
                val response = chain.proceed(chain.request())
                if (response.code !in BUSY_CODES) return response
                response.close()
            } catch (e: ConnectException) {
                // Nothing was sent, so trying again is safe
            }
            Thread.sleep(wait)
        }
        return chain.proceed(chain.request())
    }

    private companion object {
        val BUSY_CODES = setOf(502, 503, 504)
    }
}

object TinatApiClient {
    private val moshi = Moshi.Builder().build()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(RetryWhenServerIsBusy())
        .build()

    /** Lets a test stand in for the server. */
    @androidx.annotation.VisibleForTesting
    internal var testService: TinatApiService? = null

    val apiService: TinatApiService get() = testService ?: realService

    private val realService: TinatApiService by lazy {
        Retrofit.Builder()
            .baseUrl(TinatNetworkConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(TinatApiService::class.java)
    }

    fun parseErrorCode(errorBodyString: String?): String? {
        if (errorBodyString.isNullOrEmpty()) return null
        return try {
            val json = JSONObject(errorBodyString)
            json.optString("error").ifEmpty { null }
        } catch (e: Exception) {
            null
        }
    }

    /** The host in front of the server sends its own error pages, which carry none of our codes. */
    fun isAnswerFromOurServer(errorBodyString: String?): Boolean =
        parseErrorCode(errorBodyString) in setOf("UNAUTHORIZED", "TOKEN_EXPIRED", "TOKEN_REVOKED", "ENTITLEMENT_NOT_FOUND")

    fun mapErrorCodeToUserMessage(code: String?, statusCode: Int, language: String = "en"): String {
        val key = when (code) {
            "INVALID_PHONE" -> "error_phone"
            "INVALID_CODE" -> "error_code"
            "PHONE_MISMATCH" -> "error_other_phone"
            "PHONE_NOT_VERIFIED" -> "error_phone_unverified"
            "PAYMENT_NOT_APPROVED" -> "error_not_approved"
            "ALREADY_REDEEMED" -> "error_code_used"
            "VOUCHER_REVOKED" -> "error_code_revoked"
            "NOT_ASSIGNED" -> "error_code_waiting"
            "PACKAGE_INVALID" -> "error_package"
            "RATE_LIMITED" -> "error_too_many"
            "BAD_REQUEST" -> "error_check_both"
            else -> if (statusCode == 429) "error_too_many" else "error_server_busy"
        }
        return TranslationManager.get(key, language)
    }
}
