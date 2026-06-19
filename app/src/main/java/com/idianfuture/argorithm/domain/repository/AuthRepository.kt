package com.idianfuture.argorithm.domain.repository

import com.idianfuture.argorithm.domain.models.User

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(username: String, email: String, password: String): Result<User>
    suspend fun logout(): Result<Unit>
    suspend fun getCurrentUser(): User?
    suspend fun completeOnboarding(enrolledDomains: List<String>, dailyGoalMinutes: Int): Result<Unit>
}
