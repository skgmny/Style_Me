package com.example.styleme.data

import kotlinx.coroutines.flow.Flow

interface SavedOutfitRepository {
    fun getAllOutfits(): Flow<List<SavedOutfit>>
    suspend fun insert(outfit: SavedOutfit)
    suspend fun update(outfit: SavedOutfit)
    suspend fun delete(outfit: SavedOutfit)
}


class OfflineSavedOutfitRepository(
    private val dao: SavedOutfitDao
) : SavedOutfitRepository {
    override fun getAllOutfits(): Flow<List<SavedOutfit>> =
        dao.getAllOutfits()


    override suspend fun insert(outfit: SavedOutfit) {
        dao.insert(outfit)
    }

    override suspend fun update(outfit: SavedOutfit) = dao.update(outfit)

    override suspend fun delete(outfit: SavedOutfit) = dao.delete(outfit)
}