package com.example.styleme.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ClosetDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: ClosetItem)

    @Query("SELECT * FROM closet_items ORDER BY id")
    fun getAllItems(): Flow<List<ClosetItem>>
}