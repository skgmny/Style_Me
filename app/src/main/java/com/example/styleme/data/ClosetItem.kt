package com.example.styleme.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "closet_items")
data class ClosetItem(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val imageUrl: String
)