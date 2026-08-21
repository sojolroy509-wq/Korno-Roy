package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.AICreationEntity
import com.example.data.local.entity.SearchHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AICreationDao {
    @Query("SELECT * FROM ai_creations ORDER BY createdAt DESC")
    fun getAllCreations(): Flow<List<AICreationEntity>>

    @Query("SELECT * FROM ai_creations WHERE type = :type ORDER BY createdAt DESC")
    fun getCreationsByType(type: String): Flow<List<AICreationEntity>>

    @Query("SELECT * FROM ai_creations WHERE isFavorite = 1 ORDER BY createdAt DESC")
    fun getFavoriteCreations(): Flow<List<AICreationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCreation(creation: AICreationEntity)

    @Query("UPDATE ai_creations SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: String, isFavorite: Boolean)

    @Delete
    suspend fun deleteCreation(creation: AICreationEntity)

    @Query("DELETE FROM ai_creations WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface SearchHistoryDao {
    @Query("SELECT * FROM search_history ORDER BY timestamp DESC LIMIT 10")
    fun getRecentSearches(): Flow<List<SearchHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSearch(search: SearchHistoryEntity)

    @Query("DELETE FROM search_history WHERE `query` = :query")
    suspend fun deleteSearch(query: String)

    @Query("DELETE FROM search_history")
    suspend fun clearHistory()
}
