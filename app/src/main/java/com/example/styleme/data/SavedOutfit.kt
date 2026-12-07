package com.example.styleme.data

data class SavedOutfit(
    val topImage: Int,
    val bottomImage: Int,
    val shoesImage: Int,
    val name: String = "",
    val memo: String = ""
)