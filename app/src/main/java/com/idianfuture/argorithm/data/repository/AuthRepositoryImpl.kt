package com.idianfuture.argorithm.data.repository

import com.idianfuture.argorithm.data.local.dao.UserDao
import com.idianfuture.argorithm.data.local.entities.UserEntity
import com.idianfuture.argorithm.data.remote.api.AuthApiService
import com.idianfuture.argorithm.data.remote.dto.LoginRequest
import com.idianfuture.argorithm.data.remote.dto.RegisterRequest
import com.idianfuture.argorithm.domain.models.User
import com.idianfuture.argorithm.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApiService: AuthApiService,
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<User> {
        return try {
            val response = authApiService.login(LoginRequest(email, password))
            val userEntity = UserEntity(
                id = response.user.id,
                username = response.user.username,
                email = response.user.email,
                enrolledDomains = response.user.enrolledDomains.joinToString(","),
                totalXp = response.user.totalXp,
                studyTimeMinutes = response.user.studyTimeMinutes,
                level = response.user.level
            )
            userDao.insertUser(userEntity)
            Result.success(mapEntityToUser(userEntity))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun register(username: String, email: String, password: String): Result<User> {
        return try {
            val response = authApiService.register(RegisterRequest(username, email, password))
            val userEntity = UserEntity(
                id = response.user.id,
                username = response.user.username,
                email = response.user.email,
                enrolledDomains = response.user.enrolledDomains.joinToString(","),
                totalXp = response.user.totalXp,
                studyTimeMinutes = response.user.studyTimeMinutes,
                level = response.user.level
            )
            userDao.insertUser(userEntity)
            Result.success(mapEntityToUser(userEntity))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout(): Result<Unit> {
        userDao.clearUser()
        return Result.success(Unit)
    }

    override suspend fun getCurrentUser(): User? {
        val entity = userDao.getUser() ?: return null
        return mapEntityToUser(entity)
    }

    override suspend fun completeOnboarding(enrolledDomains: List<String>, dailyGoalMinutes: Int): Result<Unit> {
        val user = userDao.getUser()
        if (user != null) {
            val updated = user.copy(enrolledDomains = enrolledDomains.joinToString(","))
            userDao.insertUser(updated)
        }
        return Result.success(Unit)
    }

    private fun mapEntityToUser(entity: UserEntity): User {
        return User(
            id = entity.id,
            username = entity.username,
            email = entity.email,
            enrolledDomains = entity.enrolledDomains.split(",").filter { it.isNotEmpty() },
            totalXp = entity.totalXp,
            studyTimeMinutes = entity.studyTimeMinutes,
            level = entity.level
        )
    }
}
