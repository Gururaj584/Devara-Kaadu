package com.devarakaadu.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.devarakaadu.database.dao.GroveDao
import com.devarakaadu.database.dao.AlertDao
import com.devarakaadu.model.Grove
import com.devarakaadu.model.Alert

@Database(entities = [Grove::class, Alert::class], version = 2)
abstract class AppDatabase : RoomDatabase() {

    abstract fun groveDao(): GroveDao
    abstract fun alertDao(): AlertDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "devara_db"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}