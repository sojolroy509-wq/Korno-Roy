package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.MainNavTab
import com.example.ui.NexoraViewModel
import com.example.ui.components.AuthDialog
import com.example.ui.components.NexoraBottomBar
import com.example.ui.components.NexoraTopBar
import com.example.ui.components.NotificationSheet
import com.example.ui.components.SettingsDialog
import com.example.ui.screens.AIStudioScreen
import com.example.ui.screens.GameDetailSheet
import com.example.ui.screens.GameHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val viewModel: NexoraViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val isDarkTheme by viewModel.isDarkTheme.collectAsState()
            MyApplicationTheme(darkTheme = isDarkTheme) {
                NexoraApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun NexoraApp(viewModel: NexoraViewModel) {
    val currentTab by viewModel.currentTab.collectAsState()
    val userProfile by viewModel.userProfile.collectAsState()
    val notifications by viewModel.notifications.collectAsState()
    val unreadNotifications = notifications.count { !it.isRead }

    val isGlobalSearchOpen by viewModel.isGlobalSearchOpen.collectAsState()
    val isNotificationSheetOpen by viewModel.isNotificationSheetOpen.collectAsState()
    val isAuthDialogOpen by viewModel.isAuthDialogOpen.collectAsState()
    val selectedGameForDetails by viewModel.selectedGameForDetails.collectAsState()
    val savedGameIds by viewModel.savedGameIds.collectAsState()
    val favoriteGameIds by viewModel.favoriteGameIds.collectAsState()
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()

    var isSettingsDialogOpen by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearSnackbar()
        }
    }

    if (isGlobalSearchOpen) {
        SearchScreen(
            viewModel = viewModel,
            onClose = { viewModel.setGlobalSearchOpen(false) },
            onOpenGameDetails = { viewModel.openGameDetails(it) },
            onNavigateTab = {
                viewModel.setTab(it)
                viewModel.setGlobalSearchOpen(false)
            }
        )
    } else {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets(0.dp),
            topBar = {
                NexoraTopBar(
                    userProfile = userProfile,
                    unreadNotificationCount = unreadNotifications,
                    onSearchClick = { viewModel.setGlobalSearchOpen(true) },
                    onNotificationsClick = { viewModel.setNotificationSheetOpen(true) },
                    onProfileClick = { viewModel.setTab(MainNavTab.PROFILE) }
                )
            },
            bottomBar = {
                NexoraBottomBar(
                    currentTab = currentTab,
                    onTabSelected = { viewModel.setTab(it) }
                )
            },
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(MaterialTheme.colorScheme.background)
            ) {
                AnimatedContent(
                    targetState = currentTab,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "tab_transition"
                ) { targetTab ->
                    when (targetTab) {
                        MainNavTab.HOME -> HomeScreen(
                            viewModel = viewModel,
                            onNavigateTab = { viewModel.setTab(it) },
                            onOpenGameDetails = { viewModel.openGameDetails(it) }
                        )
                        MainNavTab.GAMES -> GameHubScreen(
                            viewModel = viewModel,
                            onOpenGameDetails = { viewModel.openGameDetails(it) }
                        )
                        MainNavTab.AI_STUDIO -> AIStudioScreen(
                            viewModel = viewModel
                        )
                        MainNavTab.LIBRARY -> LibraryScreen(
                            viewModel = viewModel,
                            onOpenGameDetails = { viewModel.openGameDetails(it) },
                            onNavigateTab = { viewModel.setTab(it) }
                        )
                        MainNavTab.PROFILE -> ProfileScreen(
                            viewModel = viewModel,
                            onNavigateTab = { viewModel.setTab(it) },
                            onOpenSettings = { isSettingsDialogOpen = true }
                        )
                    }
                }
            }
        }
    }

    // Modal Overlays
    GameDetailSheet(
        game = selectedGameForDetails,
        isSaved = selectedGameForDetails?.let { savedGameIds.contains(it.id) } ?: false,
        isFavorite = selectedGameForDetails?.let { favoriteGameIds.contains(it.id) } ?: false,
        onDismiss = { viewModel.closeGameDetails() },
        onToggleSave = { selectedGameForDetails?.let { viewModel.toggleSaveGame(it) } },
        onToggleFavorite = { selectedGameForDetails?.let { viewModel.toggleFavoriteGame(it) } }
    )

    NotificationSheet(
        isOpen = isNotificationSheetOpen,
        notifications = notifications,
        onDismiss = { viewModel.setNotificationSheetOpen(false) },
        onMarkAllRead = { viewModel.markAllNotificationsRead() }
    )

    AuthDialog(
        isOpen = isAuthDialogOpen,
        onDismiss = { viewModel.setAuthDialogOpen(false) },
        onGoogleSignIn = { name, email -> viewModel.signInAsGoogle(name, email) },
        onGuestContinue = { viewModel.continueAsGuest() }
    )

    SettingsDialog(
        isOpen = isSettingsDialogOpen,
        viewModel = viewModel,
        onDismiss = { isSettingsDialogOpen = false }
    )
}

