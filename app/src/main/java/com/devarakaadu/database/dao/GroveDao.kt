package com.devarakaadu.database.dao

import androidx.room.*
import com.devarakaadu.model.Grove
import kotlinx.coroutines.flow.Flow

@Dao
interface GroveDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(grove: Grove)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(groves: List<Grove>)

    @Query("SELECT * FROM groves ORDER BY name ASC")
    fun getAllGroves(): Flow<List<Grove>>

    @Query("""
        SELECT * FROM groves
        WHERE name LIKE '%' || :query || '%'
        OR location LIKE '%' || :query || '%'
        OR groveType LIKE '%' || :query || '%'
    """)
    fun searchGroves(query: String): Flow<List<Grove>>

    @Query("SELECT COUNT(*) FROM groves")
    suspend fun getCount(): Int
}