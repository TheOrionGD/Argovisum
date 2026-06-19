package com.idianfuture.argorithm.domain.models

data class LeaderboardEntry(
    val rank: Int,
    val username: String,
    val xp: Int,
    val studyDurationMinutes: Int,
    val avatarEmoji: String
)
