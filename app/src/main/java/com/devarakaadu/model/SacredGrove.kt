package com.devarakaadu.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sacred_groves")
data class SacredGrove(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val type: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String = "",
    val deityName: String,
    val mythStory: String,
    val biodiversityInfo: String,
    val conservationStatus: String,
    val unlocked: Boolean = false
)