package com.bh571.florafix.data.repository

import com.bh571.florafix.domain.model.Plant
import com.bh571.florafix.domain.repository.PlantRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class PlantRepositoryImpl : PlantRepository {
    override fun getAllPlants(): Flow<List<Plant>> {
        return flowOf(emptyList())
    }

    override suspend fun insertPlant(plant: Plant) {
        // Implementation
    }

    override suspend fun deletePlant(plant: Plant) {
        // Implementation
    }
}
