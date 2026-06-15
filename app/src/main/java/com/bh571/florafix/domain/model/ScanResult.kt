package com.bh571.florafix.domain.model

data class ScanResult(
    val id: Long = 0,
    val plantId: String,
    val label: String,
    val confidence: Float,
    val date: Long,
    val healthStatus: String
)
