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
import retrofit2.http.Query
import java.net.ConnectException
import java.util.concurrent.TimeUnit

object TinatNetworkConfig {
    const val BASE_URL = "https://ananyatrol.pythonanywhere.com/"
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
data class PriceResponse(
    @Json(name = "success") val success: Boolean,
    /** The price the bot will ask for; it can be changed there without a new app version. */
    @Json(name = "amount") val amount: Int? = null
)

/** A course a student misses. It goes to the chat of the people who make the lessons. */
@JsonClass(generateAdapter = true)
data class CourseRequest(
    @Json(name = "department") val department: String,
    @Json(name = "university") val university: String,
    @Json(name = "year") val year: String,
    @Json(name = "semester") val semester: String,
    @Json(name = "courseName") val courseName: String,
    @Json(name = "courseCode") val courseCode: String
)

@JsonClass(generateAdapter = true)
data class CourseRequestResponse(@Json(name = "success") val success: Boolean)

interface TinatApiService {
    @POST("api/v1/android/activate")
    suspend fun activatePurchase(
        @Body request: ActivateRequest
    ): Response<ActivateResponse>

    @GET("api/v1/android/entitlement")
    suspend fun getEntitlement(
        @Header("Authorization") authHeader: String
    ): Response<EntitlementResponse>

    @GET("api/v1/android/price")
    suspend fun getPrice(
        @Query("productId") productId: String
    ): Response<PriceResponse>

    @POST("api/v1/android/course-request")
    suspend fun requestCourse(
        @Body request: CourseRequest
    ): Response<CourseRequestResponse>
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

    /** Only the clear answer of our own server counts; a page of the host or no internet does not. */
    fun isUnknownProduct(statusCode: Int, errorBodyString: String?): Boolean = statusCode == 400 && parseErrorCode(errorBodyString) == "INVALID_PRODUCT_ID"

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
