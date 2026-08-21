package com.example.ui.screens

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.data.model.Game

/**
 * Bottom Sheet container for the GameDetail view.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailSheet(
    game: Game?,
    isSaved: Boolean,
    isFavorite: Boolean,
    onDismiss: () -> Unit,
    onToggleSave: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    if (game == null) return
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        dragHandle = null,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.94f)
    ) {
        GameDetailContent(
            game = game,
            isSaved = isSaved,
            isFavorite = isFavorite,
            onDismiss = onDismiss,
            onToggleSave = onToggleSave,
            onToggleFavorite = onToggleFavorite
        )
    }
}
