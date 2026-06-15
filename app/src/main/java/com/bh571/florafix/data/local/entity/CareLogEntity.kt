package com.bh571.florafix.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "care_logs",
    foreignKeys = [
        ForeignKey(
            entity = PlantEntity::class,
            parentColumns = ["id"],
            childColumns = ["plantId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CareLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val plantId: String,
    val action: String,
    val date: Long,
    val notes: String? = null
)
