package com.idianfuture.argorithm.domain.repository

import com.idianfuture.argorithm.domain.models.Quiz

interface QuizRepository {
    suspend fun getQuestionsForAlgorithm(algorithmId: String): List<Quiz>
    suspend fun submitQuizResult(algorithmId: String, score: Int, totalQuestions: Int): Result<Unit>
}
