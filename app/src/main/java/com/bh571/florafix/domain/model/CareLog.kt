package com.bh571.florafix.domain.model

data class CareLog(
    val id: Long = 0,
    val plantId: String,
    val action: String,
    val date: Long,
    val notes: String? = null
)
