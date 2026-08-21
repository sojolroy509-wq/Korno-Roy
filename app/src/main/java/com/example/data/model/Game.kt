package com.example.data.model

data class Game(
    val id: String,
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
    val extendedDescription: String = "",
    val features: List<String>,
    val screenshots: List<String>,
    val size: String = "2.4 GB",
    val version: String = "v4.8.0",
    val contentRating: String = "Teen (12+)",
    val platform: String = "Android / Mobile",
    val playStorePackage: String,
    val officialStoreUrl: String,
    val officialStoreName: String = "Google Play",
    val isOfflineSupported: Boolean = false,
    val isTrending: Boolean = false,
    val tags: List<String> = emptyList(),
    val isSaved: Boolean = false,
    val isFavorite: Boolean = false
)

enum class GameCategory(val displayName: String, val icon: String) {
    ALL("All", "SportsEsports"),
    ACTION("Action", "FlashOn"),
    ADVENTURE("Adventure", "Explore"),
    RACING("Racing", "DirectionsCar"),
    SPORTS("Sports", "SportsSoccer"),
    STRATEGY("Strategy", "Psychology"),
    PUZZLE("Puzzle", "Extension"),
    CASUAL("Casual", "SentimentSatisfied"),
    OFFLINE("Offline", "CloudOff"),
    SIMULATION("Simulation", "VideogameAsset")
}
