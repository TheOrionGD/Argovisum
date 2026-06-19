package com.idianfuture.argorithm.domain.repository

import com.idianfuture.argorithm.domain.models.Algorithm
import com.idianfuture.argorithm.domain.models.VisualStep

interface AlgorithmRepository {
    suspend fun getAlgorithms(): List<Algorithm>
    suspend fun getAlgorithmById(id: String): Algorithm?
    suspend fun getSimulationSteps(id: String): List<VisualStep>
}
