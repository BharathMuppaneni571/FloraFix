package com.bh571.florafix.domain.repository

import com.bh571.florafix.domain.model.CareLog
import com.bh571.florafix.domain.model.Plant
import com.bh571.florafix.domain.model.ScanResult
import kotlinx.coroutines.flow.Flow

interface PlantRepository {
    fun getAllPlants(): Flow<List<Plant>>
    suspend fun insertPlant(plant: Plant)
    suspend fun deletePlant(plant: Plant)
    
    fun getCareLogsForPlant(plantId: String): Flow<List<CareLog>>
    suspend fun insertCareLog(log: CareLog)
    
    fun getScanResultsForPlant(plantId: String): Flow<List<ScanResult>>
    suspend fun insertScanResult(result: ScanResult)
    
    fun getRecentCareLogs(): Flow<List<CareLog>>
}
