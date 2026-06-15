package com.bh571.florafix.domain.repository

import com.bh571.florafix.domain.model.Plant
import kotlinx.coroutines.flow.Flow

interface PlantRepository {
    fun getAllPlants(): Flow<List<Plant>>
    suspend fun insertPlant(plant: Plant)
    suspend fun deletePlant(plant: Plant)
}
