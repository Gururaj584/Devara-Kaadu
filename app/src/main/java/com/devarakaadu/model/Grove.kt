package com.devarakaadu.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "groves")
data class Grove(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,

    val location: String,

    val groveType: String,

    val myth: String,

    val scientificFact: String,

    val rareSpecies: String,

    val waterSource: String,

    val conservationStatus: String,

    val description: String,

    val latitude: Double,

    val longitude: Double

) : Serializable