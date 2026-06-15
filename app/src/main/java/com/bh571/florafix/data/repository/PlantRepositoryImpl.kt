package com.bh571.florafix.data.repository

import com.bh571.florafix.data.local.dao.PlantDao
import com.bh571.florafix.data.local.entity.CareLogEntity
import com.bh571.florafix.data.local.entity.PlantEntity
import com.bh571.florafix.data.local.entity.ScanResultEntity
import com.bh571.florafix.domain.model.CareLog
import com.bh571.florafix.domain.model.Plant
import com.bh571.florafix.domain.model.ScanResult
import com.bh571.florafix.domain.repository.PlantRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlantRepositoryImpl(private val plantDao: PlantDao) : PlantRepository {
    override fun getAllPlants(): Flow<List<Plant>> = plantDao.getAllPlants().map { entities ->
        entities.map { it.toDomain() }
    }

    override suspend fun insertPlant(plant: Plant) {
        plantDao.insertPlant(plant.toEntity())
    }

    override suspend fun deletePlant(plant: Plant) {
        plantDao.deletePlant(plant.toEntity())
    }

    override fun getCareLogsForPlant(plantId: String): Flow<List<CareLog>> =
        plantDao.getCareLogsForPlant(plantId).map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun insertCareLog(log: CareLog) {
        plantDao.insertCareLog(log.toEntity())
    }

    override fun getScanResultsForPlant(plantId: String): Flow<List<ScanResult>> =
        plantDao.getScanResultsForPlant(plantId).map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun insertScanResult(result: ScanResult) {
        plantDao.insertScanResult(result.toEntity())
    }

    override fun getRecentCareLogs(): Flow<List<CareLog>> =
        plantDao.getRecentCareLogs().map { entities ->
            entities.map { it.toDomain() }
        }

    // Mappers
    private fun PlantEntity.toDomain() = Plant(id, name, species, healthScore, lastCareDate)
    private fun Plant.toEntity() = PlantEntity(id, name, species, healthScore, lastCareDate)

    private fun CareLogEntity.toDomain() = CareLog(id, plantId, action, date, notes)
    private fun CareLog.toEntity() = CareLogEntity(id, plantId, action, date, notes)

    private fun ScanResultEntity.toDomain() = ScanResult(id, plantId, label, confidence, date, healthStatus)
    private fun ScanResult.toEntity() = ScanResultEntity(id, plantId, label, confidence, date, healthStatus)
}
