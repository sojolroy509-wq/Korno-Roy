package com.example.data.model

enum class CreationType {
    IMAGE,
    VIDEO
}

data class AICreation(
    val id: String,
    val type: CreationType,
    val prompt: String,
    val enhancedPrompt: String = "",
    val style: String,
    val aspectRatio: String,
    val duration: String = "5s",
    val quality: String = "1080p Ultra HD",
    val mediaUri: String = "",
    val previewGradientColors: List<Long> = listOf(0xFF00E5FF, 0xFFA855F7),
    val createdAt: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
)

data class NotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val timeAgo: String,
    val type: String, // "AI", "GAME", "SYSTEM"
    val isRead: Boolean = false
)

data class UserProfile(
    val username: String = "NexoraUser_77",
    val email: String = "sojolroy509@gmail.com",
    val isGuest: Boolean = false,
    val avatarId: Int = 1,
    val memberTier: String = "Pro Pioneer"
)
