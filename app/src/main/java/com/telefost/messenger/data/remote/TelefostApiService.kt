package com.telefost.messenger.data.remote

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

@Serializable
data class CodeRequest(val phone: String)

@Serializable
data class CodeVerify(
    val phone: String,
    val code: String,
    val username: String = "",
    val display_name: String = ""
)

@Serializable
data class AuthResponse(
    val token: String? = null,
    val session_token: String? = null,
    val message: String? = null,
    val user_id: String? = null
)

@Serializable
data class SendMessageRequest(
    val to: String,
    val text: String
)

interface TelefostApiService {
    @POST("v1/auth/request-code")
    suspend fun requestCode(@Body request: CodeRequest): Response<AuthResponse>

    @POST("v1/auth/verify")
    suspend fun verifyCode(@Body request: CodeVerify): Response<AuthResponse>

    @POST("v1/messages")
    suspend fun sendMessage(
        @Header("Authorization") token: String,
        @Body request: SendMessageRequest
    ): Response<AuthResponse>

    @GET("v1/status")
    suspend fun status(): Response<AuthResponse>

    companion object {
        private const val BASE_URL = "https://telefost-api.onrender.com/"

        val instance: TelefostApiService by lazy {
            val json = Json { ignoreUnknownKeys = true; isLenient = true }
            val client = OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .build()
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
                .build()
                .create(TelefostApiService::class.java)
        }
    }
}
