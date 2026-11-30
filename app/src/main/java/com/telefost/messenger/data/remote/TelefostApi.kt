package com.telefost.messenger.data.remote

import retrofit2.http.Body
import retrofit2.http.POST

interface TelefostApi {
    @POST("/v1/auth/request-code")
    suspend fun requestCode(@Body body: Map<String, String>): Map<String, Any>

    @POST("/v1/auth/verify")
    suspend fun verify(@Body body: Map<String, String>): Map<String, Any>
}
