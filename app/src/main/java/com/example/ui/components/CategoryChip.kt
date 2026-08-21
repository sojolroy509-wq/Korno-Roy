package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.SentimentSatisfied
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.NexoraCyan
import com.example.ui.theme.NexoraViolet

@Composable
fun CategoryChip(
    categoryName: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val icon = getCategoryIcon(categoryName)

    val activeBackground = Brush.horizontalGradient(
        listOf(
            NexoraCyan.copy(alpha = 0.22f),
            NexoraViolet.copy(alpha = 0.22f)
        )
    )

    val activeBorder = Brush.horizontalGradient(
        listOf(
            NexoraCyan.copy(alpha = 0.8f),
            NexoraViolet.copy(alpha = 0.8f)
        )
    )

    val inactiveBackground = Brush.horizontalGradient(
        listOf(
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (isSelected) activeBackground else inactiveBackground)
            .border(
                width = 1.dp,
                brush = if (isSelected) activeBorder else Brush.linearGradient(listOf(MaterialTheme.colorScheme.outline, MaterialTheme.colorScheme.outline)),
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp)
            .testTag("category_chip_${categoryName.lowercase()}")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = categoryName,
                    tint = if (isSelected) NexoraCyan else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = categoryName,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) NexoraCyan else MaterialTheme.colorScheme.onSurface
                )
            )
        }
    }
}

fun getCategoryIcon(name: String): ImageVector? {
    return when (name.lowercase()) {
        "all" -> Icons.Default.SportsEsports
        "action" -> Icons.Default.FlashOn
        "adventure" -> Icons.Default.Explore
        "racing" -> Icons.Default.DirectionsCar
        "sports" -> Icons.Default.SportsSoccer
        "strategy" -> Icons.Default.Psychology
        "puzzle" -> Icons.Default.Extension
        "casual" -> Icons.Default.SentimentSatisfied
        "offline" -> Icons.Default.CloudOff
        "simulation" -> Icons.Default.VideogameAsset
        else -> null
    }
}
