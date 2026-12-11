package com.example.styleme.data


import com.example.styleme.network.ClothingApiService
import com.example.styleme.network.ClothingItem

interface ClothingRepository {
    suspend fun getClothes(): List<ClothingItem>
}

class NetworkClothingRepository(
    private val apiService: ClothingApiService
) : ClothingRepository {
    override suspend fun getClothes(): List<ClothingItem> =
        apiService.getClothes()
}