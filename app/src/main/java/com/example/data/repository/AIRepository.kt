package com.example.data.repository

import com.example.data.local.dao.AICreationDao
import com.example.data.local.entity.AICreationEntity
import com.example.data.model.AICreation
import com.example.data.model.CreationType
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class AIRepository(private val aiCreationDao: AICreationDao) {

    val styles = listOf(
        "Realistic",
        "Cinematic",
        "3D Render",
        "Anime",
        "Illustration",
        "Fantasy",
        "Minimal"
    )

    val aspectRatios = listOf(
        "1:1",
        "16:9",
        "9:16",
        "4:3"
    )

    val videoDurations = listOf("5s", "10s", "15s")
    val videoQualities = listOf("1080p Ultra HD", "4K Cinema HDR", "720p Fast")
    val videoStyles = listOf("Cinematic 4K", "3D Animation", "Hyper-lapse", "Cyberpunk VFX")

    val samplePrompts = listOf(
        "Cyberpunk samurai in rain-slicked Tokyo neon streets",
        "Holographic crystalline dragon perched on a floating monolith",
        "Futuristic neon gaming arena stadium packed with spectators",
        "Cosmic interstellar nebula forming a glowing celestial eye",
        "Mecha robot warrior with glowing purple plasma katana in misty ruins",
        "Ethereal bioluminescent enchanted forest with floating orbs"
    )

    fun getAllCreations(): Flow<List<AICreation>> {
        return aiCreationDao.getAllCreations().map { list ->
            list.map { entity -> entity.toDomain() }
        }
    }

    fun getCreationsByType(type: CreationType): Flow<List<AICreation>> {
        return aiCreationDao.getCreationsByType(type.name).map { list ->
            list.map { entity -> entity.toDomain() }
        }
    }

    fun getFavoriteCreations(): Flow<List<AICreation>> {
        return aiCreationDao.getFavoriteCreations().map { list ->
            list.map { entity -> entity.toDomain() }
        }
    }

    suspend fun toggleFavorite(id: String, isFavorite: Boolean) {
        aiCreationDao.toggleFavorite(id, isFavorite)
    }

    suspend fun deleteCreation(id: String) {
        aiCreationDao.deleteById(id)
    }

    fun enhancePrompt(prompt: String, style: String): String {
        val styleModifier = when (style.lowercase()) {
            "cinematic" -> "anamorphic lens, volumetric lighting, photorealistic 8k octane render, cinematic color grading"
            "3d render" -> "Unreal Engine 5, ray tracing, subsurface scattering, 3D isometric masterpiece"
            "anime" -> "Makoto Shinkai aesthetic, vivid studio lighting, highly detailed lineart, vibrant key visuals"
            "fantasy" -> "epic concept art, ethereal golden hour, intricate ornate details, trending on ArtStation"
            "minimal" -> "vector geometric elegance, clean negative space, bold silhouette, modern Swiss graphic design"
            else -> "ultra-high resolution, hyper-detailed, dynamic ambient occlusion, masterpiece"
        }
        return "${prompt.trim()}, $styleModifier"
    }

    suspend fun generateImage(
        prompt: String,
        style: String,
        aspectRatio: String,
        onProgress: (Float, String) -> Unit
    ): AICreation {
        onProgress(0.15f, "Parsing prompt and enhancing tokens...")
        delay(450)
        onProgress(0.40f, "Executing latent diffusion synthesis...")
        delay(550)
        onProgress(0.70f, "Applying $style neural styling filter...")
        delay(500)
        onProgress(0.95f, "Upscaling to ultra-sharp resolution...")
        delay(350)
        onProgress(1.0f, "Completed")

        val enhanced = enhancePrompt(prompt, style)
        val id = UUID.randomUUID().toString()

        val gradientPair = getGradientColorsForPrompt(prompt + style)
        val entity = AICreationEntity(
            id = id,
            type = "IMAGE",
            prompt = prompt,
            enhancedPrompt = enhanced,
            style = style,
            aspectRatio = aspectRatio,
            duration = "",
            quality = "Ultra HD 4K",
            mediaUri = "",
            colorStart = gradientPair.first,
            colorEnd = gradientPair.second,
            createdAt = System.currentTimeMillis(),
            isFavorite = false
        )

        aiCreationDao.insertCreation(entity)
        return entity.toDomain()
    }

    suspend fun generateVideo(
        prompt: String,
        style: String,
        aspectRatio: String,
        duration: String,
        quality: String,
        onProgress: (Float, String) -> Unit
    ): AICreation {
        onProgress(0.12f, "Initializing temporal motion vectors...")
        delay(400)
        onProgress(0.35f, "Synthesizing dynamic keyframe anchors...")
        delay(600)
        onProgress(0.65f, "Interpolating 60 FPS fluid motion...")
        delay(600)
        onProgress(0.88f, "Encoding $quality stream...")
        delay(450)
        onProgress(1.0f, "Render Complete")

        val enhanced = enhancePrompt(prompt, style)
        val id = UUID.randomUUID().toString()

        val gradientPair = getGradientColorsForPrompt(prompt + style + duration)
        val entity = AICreationEntity(
            id = id,
            type = "VIDEO",
            prompt = prompt,
            enhancedPrompt = enhanced,
            style = style,
            aspectRatio = aspectRatio,
            duration = duration,
            quality = quality,
            mediaUri = "",
            colorStart = gradientPair.first,
            colorEnd = gradientPair.second,
            createdAt = System.currentTimeMillis(),
            isFavorite = false
        )

        aiCreationDao.insertCreation(entity)
        return entity.toDomain()
    }

    private fun getGradientColorsForPrompt(text: String): Pair<Long, Long> {
        val hash = kotlin.math.abs(text.hashCode())
        val palettes = listOf(
            Pair(0xFF00E5FF, 0xFFA855F7), // Cyan to Violet
            Pair(0xFFFF007A, 0xFF7928CA), // Magenta to Purple
            Pair(0xFF00F2FE, 0xFF4FACFE), // Electric Blue
            Pair(0xFFFF416C, 0xFFFF4B2B), // Sunset Coral
            Pair(0xFF38EF7D, 0xFF11998E), // Cyber Emerald
            Pair(0xFF8A2387, 0xFFE94057), // Deep Neon Pink
            Pair(0xFFF7971E, 0xFFFFD200), // Amber Gold
            Pair(0xFF4E54C8, 0xFF8F94FB)  // Royal Indigo
        )
        return palettes[hash % palettes.size]
    }
}

fun AICreationEntity.toDomain(): AICreation {
    return AICreation(
        id = id,
        type = if (type == "VIDEO") CreationType.VIDEO else CreationType.IMAGE,
        prompt = prompt,
        enhancedPrompt = enhancedPrompt,
        style = style,
        aspectRatio = aspectRatio,
        duration = duration,
        quality = quality,
        mediaUri = mediaUri,
        previewGradientColors = listOf(colorStart, colorEnd),
        createdAt = createdAt,
        isFavorite = isFavorite
    )
}
