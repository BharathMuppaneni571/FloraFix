package com.bh571.florafix.data.di

import android.content.Context
import androidx.room.Room
import com.bh571.florafix.data.local.FloraFixDatabase
import com.bh571.florafix.data.repository.PlantRepositoryImpl
import com.bh571.florafix.domain.repository.PlantRepository

object DatabaseModule {
    private var database: FloraFixDatabase? = null
    private var repository: PlantRepository? = null

    fun provideDatabase(context: Context): FloraFixDatabase {
        return database ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                FloraFixDatabase::class.java,
                "florafix_db"
            ).fallbackToDestructiveMigration().build()
            database = instance
            instance
        }
    }

    fun providePlantRepository(context: Context): PlantRepository {
        return repository ?: synchronized(this) {
            val db = provideDatabase(context)
            val instance = PlantRepositoryImpl(db.plantDao())
            repository = instance
            instance
        }
    }
}
