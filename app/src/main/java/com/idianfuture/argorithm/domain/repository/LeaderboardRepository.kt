package com.idianfuture.argorithm.domain.repository

import com.idianfuture.argorithm.domain.models.LeaderboardEntry

interface LeaderboardRepository {
    suspend fun getLeaderboard(timeRange: String, domain: String): List<LeaderboardEntry>
}
