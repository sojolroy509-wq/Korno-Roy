package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.AICreationDao
import com.example.data.local.dao.SavedGameDao
import com.example.data.local.dao.SearchHistoryDao
import com.example.data.local.entity.AICreationEntity
import com.example.data.local.entity.SavedGameEntity
import com.example.data.local.entity.SearchHistoryEntity

@Database(
    entities = [
        SavedGameEntity::class,
        AICreationEntity::class,
        SearchHistoryEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class NexoraDatabase : RoomDatabase() {
    abstract fun savedGameDao(): SavedGameDao
    abstract fun aiCreationDao(): AICreationDao
    abstract fun searchHistoryDao(): SearchHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: NexoraDatabase? = null

        fun getInstance(context: Context): NexoraDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NexoraDatabase::class.java,
                    "nexora_hub_db"
                ).fallbackToDestructiveMigration()
                 .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
