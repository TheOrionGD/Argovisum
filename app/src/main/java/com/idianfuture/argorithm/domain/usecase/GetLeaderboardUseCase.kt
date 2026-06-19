package com.idianfuture.argorithm.domain.usecase

import com.idianfuture.argorithm.domain.models.LeaderboardEntry
import com.idianfuture.argorithm.domain.repository.LeaderboardRepository
import javax.inject.Inject

class GetLeaderboardUseCase @Inject constructor(private val repository: LeaderboardRepository) {
    suspend operator fun invoke(timeRange: String, domain: String): List<LeaderboardEntry> {
        return repository.getLeaderboard(timeRange, domain)
    }
}
