package com.example.styleme.network

import kotlinx.serialization.Serializable

@Serializable
data class ClothingItem(
    val id: String,
    val name: String,
    val category: String,
    val imageUrl: String
)