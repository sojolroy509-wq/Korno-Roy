package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_games")
data class SavedGameEntity(
    @PrimaryKey val gameId: String,
    val title: String,
    val developer: String,
    val genre: String,
    val category: String,
    val rating: Float,
    val reviewCount: String,
    val downloads: String,
    val coverUrl: String,
    val bannerUrl: String,
    val description: String,
    val platform: String,
    val playStorePackage: String,
    val officialStoreUrl: String,
    val officialStoreName: String,
    val isOfflineSupported: Boolean,
    val isFavorite: Boolean,
    val savedAt: Long = System.currentTimeMillis()
)
