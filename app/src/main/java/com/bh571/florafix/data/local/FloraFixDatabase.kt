package com.bh571.florafix.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.bh571.florafix.data.local.dao.PlantDao
import com.bh571.florafix.data.local.entity.CareLogEntity
import com.bh571.florafix.data.local.entity.PlantEntity
import com.bh571.florafix.data.local.entity.ScanResultEntity

@Database(
    entities = [PlantEntity::class, CareLogEntity::class, ScanResultEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FloraFixDatabase : RoomDatabase() {
    abstract fun plantDao(): PlantDao
}
