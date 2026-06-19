package com.idianfuture.argorithm.data.repository

import com.idianfuture.argorithm.data.remote.api.LeaderboardApiService
import com.idianfuture.argorithm.domain.models.LeaderboardEntry
import com.idianfuture.argorithm.domain.repository.LeaderboardRepository
import javax.inject.Inject

class LeaderboardRepositoryImpl @Inject constructor(
    private val leaderboardApiService: LeaderboardApiService
) : LeaderboardRepository {

    override suspend fun getLeaderboard(timeRange: String, domain: String): List<LeaderboardEntry> {
        return try {
            val dtoList = leaderboardApiService.getLeaderboard(timeRange, domain)
            dtoList.mapIndexed { index, dto ->
                LeaderboardEntry(
                    rank = index + 1,
                    username = dto.username,
                    xp = dto.xp,
                    studyDurationMinutes = dto.studyTimeMinutes,
                    avatarEmoji = "👨‍💻"
                )
            }
        } catch (e: Exception) {
            MockLeaderboardRepository().getLeaderboard(timeRange, domain)
        }
    }
}
