package com.idianfuture.argorithm.data.remote.api

import com.idianfuture.argorithm.data.remote.dto.LeaderboardDto
import retrofit2.http.GET
import retrofit2.http.Query

interface LeaderboardApiService {
    @GET("api/leaderboard")
    suspend fun getLeaderboard(
        @Query("timeRange") timeRange: String,
        @Query("domain") domain: String
    ): List<LeaderboardDto>
}
