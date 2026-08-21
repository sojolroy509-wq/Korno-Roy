package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entity.SavedGameEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedGameDao {
    @Query("SELECT * FROM saved_games ORDER BY savedAt DESC")
    fun getAllSavedGames(): Flow<List<SavedGameEntity>>

    @Query("SELECT * FROM saved_games WHERE isFavorite = 1 ORDER BY savedAt DESC")
    fun getFavoriteGames(): Flow<List<SavedGameEntity>>

    @Query("SELECT * FROM saved_games WHERE gameId = :id LIMIT 1")
    suspend fun getSavedGameById(id: String): SavedGameEntity?

    @Query("SELECT gameId FROM saved_games")
    fun getSavedGameIds(): Flow<List<String>>

    @Query("SELECT gameId FROM saved_games WHERE isFavorite = 1")
    fun getFavoriteGameIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(game: SavedGameEntity)

    @Query("UPDATE saved_games SET isFavorite = :isFavorite WHERE gameId = :gameId")
    suspend fun updateFavorite(gameId: String, isFavorite: Boolean)

    @Delete
    suspend fun delete(game: SavedGameEntity)

    @Query("DELETE FROM saved_games WHERE gameId = :gameId")
    suspend fun deleteById(gameId: String)
}
