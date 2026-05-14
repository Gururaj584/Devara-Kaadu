package com.devarakaadu.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "myths")
data class Myth(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val groveId: Int,
    val title: String,
    val story: String,
    val lesson: String,
    val festival: String,
    val scientificExplanation: String
)