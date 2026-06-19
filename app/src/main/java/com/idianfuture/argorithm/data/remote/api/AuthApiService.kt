package com.idianfuture.argorithm.data.remote.api

import com.idianfuture.argorithm.data.remote.dto.AuthResponse
import com.idianfuture.argorithm.data.remote.dto.LoginRequest
import com.idianfuture.argorithm.data.remote.dto.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse
}
