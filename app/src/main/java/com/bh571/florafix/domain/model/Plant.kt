package com.bh571.florafix.domain.model

data class Plant(
    val id: String,
    val name: String,
    val species: String,
    val healthScore: Int,
    val lastCareDate: Long
)
