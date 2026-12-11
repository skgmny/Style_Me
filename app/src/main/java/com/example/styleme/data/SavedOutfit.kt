package com.example.styleme.data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_outfits")
data class SavedOutfit(
    val topImage: String,
    val bottomImage: String,
    val shoesImage: String,
    val name: String = "",
    val memo: String = "",
    @PrimaryKey(autoGenerate = true) val id: Int = 0

)