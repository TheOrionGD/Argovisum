package com.idianfuture.argorithm.domain.models

data class SessionSummary(
    val id: String,
    val durationMinutes: Int,
    val xpEarned: Int,
    val algorithmsLearned: List<String>,
    val quizzesCompleted: Int,
    val accuracy: Int
)
