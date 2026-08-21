package com.example.data.repository

import com.example.data.local.dao.SavedGameDao
import com.example.data.local.dao.SearchHistoryDao
import com.example.data.local.entity.SavedGameEntity
import com.example.data.local.entity.SearchHistoryEntity
import com.example.data.model.Game
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LibraryRepository(
    private val savedGameDao: SavedGameDao,
    private val searchHistoryDao: SearchHistoryDao
) {
    fun getAllSavedGames(): Flow<List<Game>> {
        return savedGameDao.getAllSavedGames().map { list ->
            list.map { it.toDomain() }
        }
    }

    fun getFavoriteGames(): Flow<List<Game>> {
        return savedGameDao.getFavoriteGames().map { list ->
            list.map { it.toDomain() }
        }
    }

    fun getSavedGameIds(): Flow<List<String>> = savedGameDao.getSavedGameIds()
    fun getFavoriteGameIds(): Flow<List<String>> = savedGameDao.getFavoriteGameIds()

    suspend fun toggleSaveGame(game: Game, isSaved: Boolean) {
        if (isSaved) {
            savedGameDao.insertOrUpdate(game.toEntity(isFavorite = game.isFavorite))
        } else {
            savedGameDao.deleteById(game.id)
        }
    }

    suspend fun toggleFavoriteGame(game: Game, isFavorite: Boolean) {
        // If game is not yet saved, save it as favorite; otherwise update favorite flag
        val existing = savedGameDao.getSavedGameById(game.id)
        if (existing == null) {
            savedGameDao.insertOrUpdate(game.toEntity(isFavorite = isFavorite))
        } else {
            savedGameDao.updateFavorite(game.id, isFavorite)
        }
    }

    suspend fun isGameSaved(gameId: String): Boolean {
        return savedGameDao.getSavedGameById(gameId) != null
    }

    // Search History
    fun getRecentSearches(): Flow<List<String>> {
        return searchHistoryDao.getRecentSearches().map { list ->
            list.map { it.query }
        }
    }

    suspend fun addSearchQuery(query: String) {
        if (query.isNotBlank()) {
            searchHistoryDao.insertSearch(SearchHistoryEntity(query.trim(), System.currentTimeMillis()))
        }
    }

    suspend fun removeSearchQuery(query: String) {
        searchHistoryDao.deleteSearch(query)
    }

    suspend fun clearSearchHistory() {
        searchHistoryDao.clearHistory()
    }
}

fun Game.toEntity(isFavorite: Boolean = false): SavedGameEntity {
    return SavedGameEntity(
        gameId = id,
        title = title,
        developer = developer,
        genre = genre,
        category = category,
        rating = rating,
        reviewCount = reviewCount,
        downloads = downloads,
        coverUrl = coverUrl,
        bannerUrl = bannerUrl,
        description = description,
        platform = platform,
        playStorePackage = playStorePackage,
        officialStoreUrl = officialStoreUrl,
        officialStoreName = officialStoreName,
        isOfflineSupported = isOfflineSupported,
        isFavorite = isFavorite,
        savedAt = System.currentTimeMillis()
    )
}

fun SavedGameEntity.toDomain(): Game {
    return Game(
        id = gameId,
        title = title,
        developer = developer,
        genre = genre,
        category = category,
        rating = rating,
        reviewCount = reviewCount,
        downloads = downloads,
        coverUrl = coverUrl,
        bannerUrl = bannerUrl,
        description = description,
        features = listOf(
            "High performance mobile optimization",
            "Official verified Google Play build",
            "Full touch & controller support"
        ),
        screenshots = listOf(coverUrl, bannerUrl),
        platform = platform,
        playStorePackage = playStorePackage,
        officialStoreUrl = officialStoreUrl,
        officialStoreName = officialStoreName,
        isOfflineSupported = isOfflineSupported,
        isTrending = true,
        tags = listOf(category, genre),
        isSaved = true,
        isFavorite = isFavorite
    )
}
