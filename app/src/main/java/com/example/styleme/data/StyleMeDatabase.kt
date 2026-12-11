package com.example.styleme.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [SavedOutfit::class],
    version = 1,
    exportSchema = false
)
abstract class StyleMeDatabase : RoomDatabase() {
    abstract fun savedOutfitDao(): SavedOutfitDao

    companion object {
        @Volatile
        private var instance: StyleMeDatabase? = null

        fun getDatabase(context: Context): StyleMeDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    StyleMeDatabase::class.java,
                    "styleme_database"
                ).build().also { instance = it }
            }
        }
    }
}