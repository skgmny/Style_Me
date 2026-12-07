package com.example.styleme.network

import retrofit2.http.GET

interface ClothingApiService {
    @GET("clothes.json")
    suspend fun getClothes(): List<ClothingItem>
}