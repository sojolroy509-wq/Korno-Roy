package com.example.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AICreation
import com.example.data.model.CreationType
import com.example.data.model.Game
import com.example.ui.MainNavTab
import com.example.ui.NexoraViewModel
import com.example.ui.components.DiscoveryGameCard
import com.example.ui.components.GlassCard
import com.example.ui.theme.NexoraCyan
import com.example.ui.theme.NexoraDarkCard
import com.example.ui.theme.NexoraDarkCardBorder
import com.example.ui.theme.NexoraViolet

@Composable
fun LibraryScreen(
    viewModel: NexoraViewModel,
    onOpenGameDetails: (Game) -> Unit,
    onNavigateTab: (MainNavTab) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSubTab by remember { mutableIntStateOf(0) } // 0: Saved Games, 1: AI Creations, 2: Favorites
    val savedGames by viewModel.savedGames.collectAsState()
    val favoriteGames by viewModel.favoriteGames.collectAsState()
    val creations by viewModel.allCreations.collectAsState()
    val savedGameIds by viewModel.savedGameIds.collectAsState()
    val favoriteGameIds by viewModel.favoriteGameIds.collectAsState()

    val context = LocalContext.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "My Library",
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontWeight = FontWeight.Bold
                    )
                )

                Text(
                    text = "Manage your saved games and AI artworks.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Tabs: Saved Games, AI Creations, Favorites
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    TabRow(
                        selectedTabIndex = selectedSubTab,
                        containerColor = Color.Transparent,
                        contentColor = NexoraCyan,
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[selectedSubTab]),
                                color = NexoraCyan,
                                height = 3.dp
                            )
                        },
                        divider = {}
                    ) {
                        Tab(
                            selected = selectedSubTab == 0,
                            onClick = { selectedSubTab = 0 },
                            modifier = Modifier.testTag("lib_tab_saved_games")
                        ) {
                            Text(
                                text = "Games (${savedGames.size})",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (selectedSubTab == 0) NexoraCyan else MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.padding(vertical = 12.dp)
                            )
                        }

                        Tab(
                            selected = selectedSubTab == 1,
                            onClick = { selectedSubTab = 1 },
                            modifier = Modifier.testTag("lib_tab_ai_creations")
                        ) {
                            Text(
                                text = "Creations (${creations.size})",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (selectedSubTab == 1) NexoraCyan else MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.padding(vertical = 12.dp)
                            )
                        }

                        Tab(
                            selected = selectedSubTab == 2,
                            onClick = { selectedSubTab = 2 },
                            modifier = Modifier.testTag("lib_tab_favorites")
                        ) {
                            Text(
                                text = "Favorites (${favoriteGames.size})",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (selectedSubTab == 2) NexoraCyan else MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.padding(vertical = 12.dp)
                            )
                        }
                    }
                }
            }
        }

        when (selectedSubTab) {
            0 -> {
                // SAVED GAMES
                if (savedGames.isEmpty()) {
                    item {
                        EmptyLibraryState(
                            title = "No Saved Games",
                            message = "Browse the Game Hub and save official titles to your library for instant access.",
                            actionButtonText = "Explore Game Hub",
                            onAction = { onNavigateTab(MainNavTab.GAMES) }
                        )
                    }
                } else {
                    items(savedGames, key = { it.id }) { game ->
                        DiscoveryGameCard(
                            game = game,
                            isSaved = true,
                            isFavorite = favoriteGameIds.contains(game.id),
                            onDetailsClick = { onOpenGameDetails(game) },
                            onToggleSave = { viewModel.toggleSaveGame(game) },
                            onToggleFavorite = { viewModel.toggleFavoriteGame(game) }
                        )
                    }
                }
            }
            1 -> {
                // AI CREATIONS
                if (creations.isEmpty()) {
                    item {
                        EmptyLibraryState(
                            title = "No AI Creations Yet",
                            message = "Generate your first image or video in the AI Studio and it will appear here automatically.",
                            actionButtonText = "Open AI Studio",
                            onAction = { onNavigateTab(MainNavTab.AI_STUDIO) }
                        )
                    }
                } else {
                    items(creations, key = { it.id }) { creation ->
                        AICreationGalleryCard(
                            creation = creation,
                            onToggleFavorite = { viewModel.toggleCreationFavorite(creation) },
                            onDelete = { viewModel.deleteCreation(creation) },
                            onShare = { shareCreation(context, creation) }
                        )
                    }
                }
            }
            2 -> {
                // FAVORITES
                if (favoriteGames.isEmpty()) {
                    item {
                        EmptyLibraryState(
                            title = "No Favorite Games",
                            message = "Mark your favorite games to highlight them in your personal showcase.",
                            actionButtonText = "Discover Games",
                            onAction = { onNavigateTab(MainNavTab.GAMES) }
                        )
                    }
                } else {
                    items(favoriteGames, key = { it.id }) { game ->
                        DiscoveryGameCard(
                            game = game,
                            isSaved = savedGameIds.contains(game.id),
                            isFavorite = true,
                            onDetailsClick = { onOpenGameDetails(game) },
                            onToggleSave = { viewModel.toggleSaveGame(game) },
                            onToggleFavorite = { viewModel.toggleFavoriteGame(game) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AICreationGalleryCard(
    creation: AICreation,
    onToggleFavorite: () -> Unit,
    onDelete: () -> Unit,
    onShare: () -> Unit
) {
    val color1 = Color(creation.previewGradientColors.getOrElse(0) { 0xFF00E5FF })
    val color2 = Color(creation.previewGradientColors.getOrElse(1) { 0xFFA855F7 })

    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        backgroundColor = NexoraDarkCard,
        borderColor = NexoraDarkCardBorder
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Thumbnail
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        Brush.linearGradient(listOf(color1, color2))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (creation.type == CreationType.VIDEO) Icons.Default.Videocam else Icons.Default.Image,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Details
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(
                                if (creation.type == CreationType.VIDEO) NexoraViolet.copy(alpha = 0.2f)
                                else NexoraCyan.copy(alpha = 0.2f)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "${creation.type.name} • ${creation.style}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (creation.type == CreationType.VIDEO) NexoraViolet else NexoraCyan
                            )
                        )
                    }

                    Row {
                        IconButton(
                            onClick = onToggleFavorite,
                            modifier = Modifier.size(30.dp)
                        ) {
                            Icon(
                                imageVector = if (creation.isFavorite) Icons.Default.Favorite else Icons.Default.Favorite,
                                contentDescription = "Fav",
                                tint = if (creation.isFavorite) NexoraViolet else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                modifier = Modifier.size(16.dp)
                            )
                        }

                        IconButton(
                            onClick = onShare,
                            modifier = Modifier.size(30.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Share",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                        }

                        IconButton(
                            onClick = onDelete,
                            modifier = Modifier.size(30.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete",
                                tint = Color(0xFFFF5252),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = creation.prompt,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Ratio: ${creation.aspectRatio} ${if (creation.duration.isNotEmpty()) "• ${creation.duration}" else ""}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp
                    )
                )
            }
        }
    }
}

@Composable
fun EmptyLibraryState(
    title: String,
    message: String,
    actionButtonText: String,
    onAction: () -> Unit
) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Bookmark,
                    contentDescription = null,
                    tint = NexoraCyan,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onAction,
                colors = ButtonDefaults.buttonColors(
                    containerColor = NexoraCyan,
                    contentColor = Color(0xFF090B10)
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(actionButtonText, fontWeight = FontWeight.Bold)
            }
        }
    }
}
