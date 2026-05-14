package com.devarakaadu.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "species")
data class Species(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val scientificName: String,
    val commonName: String,
    val localName: String,
    val imageUrl: String = "",
    val description: String,
    val medicinalUses: String,
    val ecologicalRole: String,
    val traditionalBelief: String,
    val conservationStatus: String,
    val groveId: Int
)