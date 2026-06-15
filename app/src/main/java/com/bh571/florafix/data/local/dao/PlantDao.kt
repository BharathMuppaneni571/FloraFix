package com.bh571.florafix.data.local.dao

import androidx.room.*
import com.bh571.florafix.data.local.entity.CareLogEntity
import com.bh571.florafix.data.local.entity.PlantEntity
import com.bh571.florafix.data.local.entity.ScanResultEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlantDao {
    @Query("SELECT * FROM plants")
    fun getAllPlants(): Flow<List<PlantEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlant(plant: PlantEntity)

    @Delete
    suspend fun deletePlant(plant: PlantEntity)

    @Query("SELECT * FROM care_logs WHERE plantId = :plantId ORDER BY date DESC")
    fun getCareLogsForPlant(plantId: String): Flow<List<CareLogEntity>>

    @Insert
    suspend fun insertCareLog(log: CareLogEntity)

    @Query("SELECT * FROM scan_results WHERE plantId = :plantId ORDER BY date DESC")
    fun getScanResultsForPlant(plantId: String): Flow<List<ScanResultEntity>>

    @Insert
    suspend fun insertScanResult(result: ScanResultEntity)
    
    @Query("SELECT * FROM care_logs ORDER BY date DESC LIMIT 20")
    fun getRecentCareLogs(): Flow<List<CareLogEntity>>
}
