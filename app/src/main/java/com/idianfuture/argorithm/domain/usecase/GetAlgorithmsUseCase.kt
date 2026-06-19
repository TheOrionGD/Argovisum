package com.idianfuture.argorithm.domain.usecase

import com.idianfuture.argorithm.domain.models.Algorithm
import com.idianfuture.argorithm.domain.repository.AlgorithmRepository
import javax.inject.Inject

class GetAlgorithmsUseCase @Inject constructor(private val repository: AlgorithmRepository) {
    suspend operator fun invoke(): List<Algorithm> {
        return repository.getAlgorithms()
    }
}
