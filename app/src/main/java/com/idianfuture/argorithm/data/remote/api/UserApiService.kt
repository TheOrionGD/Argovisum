package com.idianfuture.argorithm.data.remote.api

import com.idianfuture.argorithm.data.remote.dto.BadgeDto
import com.idianfuture.argorithm.data.remote.dto.UserDto
import com.idianfuture.argorithm.domain.models.SessionSummary
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface UserApiService {
    @GET("api/user/profile")
    suspend fun getProfile(): UserDto

    @GET("api/user/badges")
    suspend fun getBadges(): List<BadgeDto>

    @GET("api/user/sessions")
    suspend fun getSessions(): List<SessionSummary>

    @POST("api/user/sessions")
    suspend fun saveSession(@Body summary: SessionSummary)
}
