package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ai_creations")
data class AICreationEntity(
    @PrimaryKey val id: String,
    val type: String, // "IMAGE" or "VIDEO"
    val prompt: String,
    val enhancedPrompt: String,
    val style: String,
    val aspectRatio: String,
    val duration: String,
    val quality: String,
    val mediaUri: String,
    val colorStart: Long,
    val colorEnd: Long,
    val createdAt: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
)

@Entity(tableName = "search_history")
data class SearchHistoryEntity(
    @PrimaryKey val query: String,
    val timestamp: Long = System.currentTimeMillis()
)
