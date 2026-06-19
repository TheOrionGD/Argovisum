package com.idianfuture.argorithm.domain.usecase

import com.idianfuture.argorithm.domain.models.Quiz
import com.idianfuture.argorithm.domain.repository.QuizRepository
import javax.inject.Inject

class GetQuizQuestionsUseCase @Inject constructor(private val repository: QuizRepository) {
    suspend operator fun invoke(algorithmId: String): List<Quiz> {
        return repository.getQuestionsForAlgorithm(algorithmId)
    }
}
