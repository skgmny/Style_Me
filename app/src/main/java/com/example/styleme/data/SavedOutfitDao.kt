package com.example.styleme.data


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow


@Dao
interface SavedOutfitDao {
    @Query("SELECT * FROM saved_outfits ORDER BY id DESC")
    fun getAllOutfits(): Flow<List<SavedOutfit>>

    @Insert
    suspend fun insert(outfit: SavedOutfit)

    @Update
    suspend fun update(outfit: SavedOutfit)

    @Delete
    suspend fun delete(outfit: SavedOutfit)
}