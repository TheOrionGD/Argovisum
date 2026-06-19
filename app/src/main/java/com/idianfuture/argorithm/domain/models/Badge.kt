package com.idianfuture.argorithm.domain.models

data class Badge(
    val id: String,
    val name: String,
    val description: String,
    val tier: String, // "Gold", "Silver", "Bronze"
    val earnedDate: String? = null // Null if locked
)
