package com.idianfuture.argorithm.domain.usecase

import com.idianfuture.argorithm.domain.models.VisualStep
import com.idianfuture.argorithm.domain.repository.AlgorithmRepository
import javax.inject.Inject

class GetSimulationStepsUseCase @Inject constructor(private val repository: AlgorithmRepository) {
    suspend operator fun invoke(algorithmId: String): List<VisualStep> {
        return repository.getSimulationSteps(algorithmId)
    }
}
