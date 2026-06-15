package com.bh571.florafix.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plants")
data class PlantEntity(
    @PrimaryKey val id: String,
    val name: String,
    val species: String,
    val healthScore: Int,
    val lastCareDate: Long
)
