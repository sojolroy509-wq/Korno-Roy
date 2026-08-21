package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.NexoraDatabase
import com.example.data.model.AICreation
import com.example.data.model.CreationType
import com.example.data.model.Game
import com.example.data.model.NotificationItem
import com.example.data.model.UserProfile
import com.example.data.repository.AIRepository
import com.example.data.repository.GameRepository
import com.example.data.repository.LibraryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class MainNavTab {
    HOME,
    GAMES,
    AI_STUDIO,
    LIBRARY,
    PROFILE
}

enum class AIStudioTab {
    IMAGE,
    VIDEO
}

data class GenerationState(
    val isGenerating: Boolean = false,
    val progress: Float = 0f,
    val progressStage: String = "",
    val error: String? = null,
    val result: AICreation? = null
)

class NexoraViewModel(application: Application) : AndroidViewModel(application) {

    private val db = NexoraDatabase.getInstance(application)
    val gameRepository = GameRepository()
    val aiRepository = AIRepository(db.aiCreationDao())
    val libraryRepository = LibraryRepository(db.savedGameDao(), db.searchHistoryDao())

    // Navigation
    private val _currentTab = MutableStateFlow(MainNavTab.HOME)
    val currentTab: StateFlow<MainNavTab> = _currentTab.asStateFlow()

    // Game Hub State
    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _gameSearchQuery = MutableStateFlow("")
    val gameSearchQuery: StateFlow<String> = _gameSearchQuery.asStateFlow()

    private val _selectedGameForDetails = MutableStateFlow<Game?>(null)
    val selectedGameForDetails: StateFlow<Game?> = _selectedGameForDetails.asStateFlow()

    // Global Search State
    private val _isGlobalSearchOpen = MutableStateFlow(false)
    val isGlobalSearchOpen: StateFlow<Boolean> = _isGlobalSearchOpen.asStateFlow()

    private val _globalSearchQuery = MutableStateFlow("")
    val globalSearchQuery: StateFlow<String> = _globalSearchQuery.asStateFlow()

    private val _globalSearchFilter = MutableStateFlow("All")
    val globalSearchFilter: StateFlow<String> = _globalSearchFilter.asStateFlow()

    val recentSearches = libraryRepository.getRecentSearches()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // AI Studio State
    private val _aiStudioTab = MutableStateFlow(AIStudioTab.IMAGE)
    val aiStudioTab: StateFlow<AIStudioTab> = _aiStudioTab.asStateFlow()

    // Image Generator
    private val _imagePrompt = MutableStateFlow("Cyberpunk samurai in rain-slicked Tokyo neon streets")
    val imagePrompt: StateFlow<String> = _imagePrompt.asStateFlow()

    private val _imageStyle = MutableStateFlow("Cinematic")
    val imageStyle: StateFlow<String> = _imageStyle.asStateFlow()

    private val _imageAspectRatio = MutableStateFlow("1:1")
    val imageAspectRatio: StateFlow<String> = _imageAspectRatio.asStateFlow()

    private val _imageGenState = MutableStateFlow(GenerationState())
    val imageGenState: StateFlow<GenerationState> = _imageGenState.asStateFlow()

    // Video Generator
    private val _videoPrompt = MutableStateFlow("Futuristic mecha launching through hyperspace tunnel with plasma trails")
    val videoPrompt: StateFlow<String> = _videoPrompt.asStateFlow()

    private val _videoStyle = MutableStateFlow("Cinematic 4K")
    val videoStyle: StateFlow<String> = _videoStyle.asStateFlow()

    private val _videoAspectRatio = MutableStateFlow("16:9")
    val videoAspectRatio: StateFlow<String> = _videoAspectRatio.asStateFlow()

    private val _videoDuration = MutableStateFlow("5s")
    val videoDuration: StateFlow<String> = _videoDuration.asStateFlow()

    private val _videoQuality = MutableStateFlow("1080p Ultra HD")
    val videoQuality: StateFlow<String> = _videoQuality.asStateFlow()

    private val _videoGenState = MutableStateFlow(GenerationState())
    val videoGenState: StateFlow<GenerationState> = _videoGenState.asStateFlow()

    // User / Auth State
    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    private val _isAuthDialogOpen = MutableStateFlow(false)
    val isAuthDialogOpen = _isAuthDialogOpen.asStateFlow()

    // Notifications State
    private val _isNotificationSheetOpen = MutableStateFlow(false)
    val isNotificationSheetOpen: StateFlow<Boolean> = _isNotificationSheetOpen.asStateFlow()

    private val _notifications = MutableStateFlow(
        listOf(
            NotificationItem(
                id = "1",
                title = "AI Neural Engine 2.0 Live",
                message = "Experience 2x faster diffusion rendering and 4K cinema upscaling.",
                timeAgo = "10m ago",
                type = "AI",
                isRead = false
            ),
            NotificationItem(
                id = "2",
                title = "New Official Drops",
                message = "Dead Cells & Genshin Impact content update verified on Google Play.",
                timeAgo = "1h ago",
                type = "GAME",
                isRead = false
            ),
            NotificationItem(
                id = "3",
                title = "Welcome to Korno Studio",
                message = "Play games, generate AI artwork, and manage your cloud library.",
                timeAgo = "1d ago",
                type = "SYSTEM",
                isRead = true
            )
        )
    )
    val notifications: StateFlow<List<NotificationItem>> = _notifications.asStateFlow()

    // Settings State
    private val _isDarkTheme = MutableStateFlow(true)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    private val _notificationsEnabled = MutableStateFlow(true)
    val notificationsEnabled: StateFlow<Boolean> = _notificationsEnabled.asStateFlow()

    private val _hapticFeedback = MutableStateFlow(true)
    val hapticFeedback: StateFlow<Boolean> = _hapticFeedback.asStateFlow()

    private val _highQualityAI = MutableStateFlow(true)
    val highQualityAI: StateFlow<Boolean> = _highQualityAI.asStateFlow()

    // Library & Creations Flow
    val savedGameIds: StateFlow<List<String>> = libraryRepository.getSavedGameIds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteGameIds: StateFlow<List<String>> = libraryRepository.getFavoriteGameIds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedGames: StateFlow<List<Game>> = libraryRepository.getAllSavedGames()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteGames: StateFlow<List<Game>> = libraryRepository.getFavoriteGames()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allCreations: StateFlow<List<AICreation>> = aiRepository.getAllCreations()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Feedback Snackbar / Toast message
    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    // Navigation setters
    fun setTab(tab: MainNavTab) {
        _currentTab.value = tab
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun setGameSearchQuery(query: String) {
        _gameSearchQuery.value = query
    }

    fun openGameDetails(game: Game) {
        _selectedGameForDetails.value = game
    }

    fun closeGameDetails() {
        _selectedGameForDetails.value = null
    }

    fun setGlobalSearchOpen(open: Boolean) {
        _isGlobalSearchOpen.value = open
        if (!open) _globalSearchQuery.value = ""
    }

    fun setGlobalSearchQuery(query: String) {
        _globalSearchQuery.value = query
    }

    fun setGlobalSearchFilter(filter: String) {
        _globalSearchFilter.value = filter
    }

    fun executeSearch(query: String) {
        if (query.isNotBlank()) {
            viewModelScope.launch {
                libraryRepository.addSearchQuery(query)
            }
        }
    }

    fun removeRecentSearch(query: String) {
        viewModelScope.launch {
            libraryRepository.removeSearchQuery(query)
        }
    }

    fun clearAllRecentSearches() {
        viewModelScope.launch {
            libraryRepository.clearSearchHistory()
        }
    }

    fun setAIStudioTab(tab: AIStudioTab) {
        _aiStudioTab.value = tab
    }

    fun setImagePrompt(prompt: String) {
        _imagePrompt.value = prompt
    }

    fun setImageStyle(style: String) {
        _imageStyle.value = style
    }

    fun setImageAspectRatio(ratio: String) {
        _imageAspectRatio.value = ratio
    }

    fun setVideoPrompt(prompt: String) {
        _videoPrompt.value = prompt
    }

    fun setVideoStyle(style: String) {
        _videoStyle.value = style
    }

    fun setVideoAspectRatio(ratio: String) {
        _videoAspectRatio.value = ratio
    }

    fun setVideoDuration(duration: String) {
        _videoDuration.value = duration
    }

    fun setVideoQuality(quality: String) {
        _videoQuality.value = quality
    }

    fun generateImage() {
        val prompt = _imagePrompt.value.trim()
        if (prompt.isEmpty()) {
            showSnackbar("Please enter a prompt to create an image.")
            return
        }

        viewModelScope.launch {
            _imageGenState.value = GenerationState(isGenerating = true, progress = 0.05f, progressStage = "Starting...")
            try {
                val creation = aiRepository.generateImage(
                    prompt = prompt,
                    style = _imageStyle.value,
                    aspectRatio = _imageAspectRatio.value
                ) { progress, stage ->
                    _imageGenState.value = _imageGenState.value.copy(
                        progress = progress,
                        progressStage = stage
                    )
                }
                _imageGenState.value = GenerationState(
                    isGenerating = false,
                    progress = 1.0f,
                    progressStage = "Complete",
                    result = creation
                )
                showSnackbar("Image created successfully and saved to My Creations!")
            } catch (e: Exception) {
                _imageGenState.value = GenerationState(
                    isGenerating = false,
                    error = e.message ?: "Generation failed. Please retry."
                )
            }
        }
    }

    fun generateVideo() {
        val prompt = _videoPrompt.value.trim()
        if (prompt.isEmpty()) {
            showSnackbar("Please enter a prompt to create a video.")
            return
        }

        viewModelScope.launch {
            _videoGenState.value = GenerationState(isGenerating = true, progress = 0.05f, progressStage = "Starting...")
            try {
                val creation = aiRepository.generateVideo(
                    prompt = prompt,
                    style = _videoStyle.value,
                    aspectRatio = _videoAspectRatio.value,
                    duration = _videoDuration.value,
                    quality = _videoQuality.value
                ) { progress, stage ->
                    _videoGenState.value = _videoGenState.value.copy(
                        progress = progress,
                        progressStage = stage
                    )
                }
                _videoGenState.value = GenerationState(
                    isGenerating = false,
                    progress = 1.0f,
                    progressStage = "Complete",
                    result = creation
                )
                showSnackbar("Video created successfully and saved to My Creations!")
            } catch (e: Exception) {
                _videoGenState.value = GenerationState(
                    isGenerating = false,
                    error = e.message ?: "Generation failed. Please retry."
                )
            }
        }
    }

    fun toggleSaveGame(game: Game) {
        viewModelScope.launch {
            val isCurrentlySaved = savedGameIds.value.contains(game.id)
            val newSavedState = !isCurrentlySaved
            libraryRepository.toggleSaveGame(game, newSavedState)
            showSnackbar(
                if (newSavedState) "Added '${game.title}' to Saved Games"
                else "Removed '${game.title}' from Library"
            )
        }
    }

    fun toggleFavoriteGame(game: Game) {
        viewModelScope.launch {
            val isCurrentlyFav = favoriteGameIds.value.contains(game.id)
            val newFav = !isCurrentlyFav
            libraryRepository.toggleFavoriteGame(game, newFav)
            showSnackbar(
                if (newFav) "Added '${game.title}' to Favorites"
                else "Removed '${game.title}' from Favorites"
            )
        }
    }

    fun toggleCreationFavorite(creation: AICreation) {
        viewModelScope.launch {
            aiRepository.toggleFavorite(creation.id, !creation.isFavorite)
        }
    }

    fun deleteCreation(creation: AICreation) {
        viewModelScope.launch {
            aiRepository.deleteCreation(creation.id)
            showSnackbar("Creation deleted")
        }
    }

    fun setNotificationSheetOpen(open: Boolean) {
        _isNotificationSheetOpen.value = open
    }

    fun markAllNotificationsRead() {
        _notifications.value = _notifications.value.map { it.copy(isRead = true) }
    }

    fun setAuthDialogOpen(open: Boolean) {
        _isAuthDialogOpen.value = open
    }

    fun signInAsGoogle(name: String, email: String) {
        _userProfile.value = UserProfile(
            username = name,
            email = email,
            isGuest = false,
            memberTier = "Pro Member"
        )
        _isAuthDialogOpen.value = false
        showSnackbar("Signed in as $name")
    }

    fun continueAsGuest() {
        _userProfile.value = UserProfile(
            username = "Guest Explorer",
            email = "guest@nexora.local",
            isGuest = true,
            memberTier = "Guest Pass"
        )
        _isAuthDialogOpen.value = false
        showSnackbar("Browsing as Guest")
    }

    fun setDarkTheme(dark: Boolean) {
        _isDarkTheme.value = dark
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        _notificationsEnabled.value = enabled
    }

    fun setHapticFeedback(enabled: Boolean) {
        _hapticFeedback.value = enabled
    }

    fun setHighQualityAI(enabled: Boolean) {
        _highQualityAI.value = enabled
    }

    fun showSnackbar(msg: String) {
        _snackbarMessage.value = msg
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }
}
