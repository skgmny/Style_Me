package com.example.styleme.data


import com.example.styleme.network.ClothingApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import android.content.Context

class AppContainer(context: Context) {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://raw.githubusercontent.com/skgmny/Style_Me/refs/heads/master/")
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .build()

    val clothingApiService: ClothingApiService =
        retrofit.create(ClothingApiService::class.java)

    val clothingRepository: ClothingRepository =
        NetworkClothingRepository(clothingApiService)

    val savedOutfitDao: SavedOutfitDao by lazy {
        StyleMeDatabase.getDatabase(context).savedOutfitDao()
    }
    val savedOutfitRepository: SavedOutfitRepository by lazy {
        OfflineSavedOutfitRepository(savedOutfitDao)
    }

}