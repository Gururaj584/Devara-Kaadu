package com.devarakaadu.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.devarakaadu.model.Alert

@Dao
interface AlertDao {

    @Insert
    suspend fun insert(alert: Alert)

    @Query("SELECT * FROM alerts")
    suspend fun getAllAlerts(): List<Alert>
}