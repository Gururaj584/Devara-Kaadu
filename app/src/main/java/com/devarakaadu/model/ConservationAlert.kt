package com.devarakaadu.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conservation_alerts")
data class ConservationAlert(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val groveId: Int,
    val alertType: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String? = null,
    val userReport: String,
    val timestamp: Long,
    val severity: String,
    val status: String
)