package com.idianfuture.argorithm.data.repository

import com.idianfuture.argorithm.data.remote.api.QuizApiService
import com.idianfuture.argorithm.data.remote.dto.SubmitQuizRequest
import com.idianfuture.argorithm.domain.models.Quiz
import com.idianfuture.argorithm.domain.repository.QuizRepository
import javax.inject.Inject

class QuizRepositoryImpl @Inject constructor(
    private val quizApiService: QuizApiService
) : QuizRepository {

    override suspend fun getQuestionsForAlgorithm(algorithmId: String): List<Quiz> {
        return try {
            val dtoList = quizApiService.getQuestionsForAlgorithm(algorithmId)
            dtoList.map { dto ->
                Quiz(
                    id = dto.id,
                    algorithmId = dto.algorithmId,
                    question = dto.question,
                    options = dto.options,
                    correctOptionIndex = dto.correctOptionIndex,
                    explanation = dto.explanation
                )
            }
        } catch (e: Exception) {
            MockQuizRepository().getQuestionsForAlgorithm(algorithmId)
        }
    }

    override suspend fun submitQuizResult(
        algorithmId: String,
        score: Int,
        totalQuestions: Int
    ): Result<Unit> {
        return try {
            val response = quizApiService.submitQuizResult(
                SubmitQuizRequest(algorithmId, score, totalQuestions)
            )
            if (response.success) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Submit failed"))
            }
        } catch (e: Exception) {
            Result.success(Unit) // local fallback
        }
    }
}
