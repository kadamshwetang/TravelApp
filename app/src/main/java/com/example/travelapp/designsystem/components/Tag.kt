package com.example.travelapp.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.travelapp.designsystem.theme.AppColors
import com.example.travelapp.designsystem.theme.TravelAppTheme

enum class TagStyle {
    SOLID, OUTLINED, BORDERLESS, INVERTED
}

enum class TagState {
    DEFAULT, INFO, SUCCESS, WARNING, ERROR
}

// 1. Added TagTheme to handle proper foreground/background pairings
@Immutable
private data class TagTheme(
    val mainColor: Color, // For borders, borderless text, or inverted base
    val solidContainer: Color, // For solid background
    val solidContent: Color // For solid text
)

@Immutable
private data class TagColors(
    val containerColor: Color = Color.Transparent,
    val contentColor: Color = Color.Transparent,
    val borderColor: Color = Color.Transparent
)

@Composable
private fun solidTagColors(theme: TagTheme): TagColors {
    return TagColors(
        contentColor = theme.solidContent,
        containerColor = theme.solidContainer,
        borderColor = Color.Transparent
    )
}

@Composable
private fun outlinedTagColors(theme: TagTheme): TagColors {
    return TagColors(
        contentColor = theme.mainColor,
        containerColor = Color.Transparent,
        borderColor = theme.mainColor
    )
}

@Composable
private fun borderlessTagColors(theme: TagTheme): TagColors {
    return TagColors(
        contentColor = theme.mainColor,
        containerColor = Color.Transparent,
        borderColor = Color.Transparent
    )
}

@Composable
private fun invertedTagColors(theme: TagTheme): TagColors {
    return TagColors(
        contentColor = theme.mainColor,
        containerColor = theme.mainColor.copy(alpha = 0.12f),
        borderColor = Color.Transparent
    )
}

// 2. Mapped your exact requested state pairings
private object StateColors {
    val default: TagTheme
        @Composable get() = TagTheme(
            mainColor = MaterialTheme.colorScheme.onSecondaryContainer,
            solidContainer = MaterialTheme.colorScheme.secondaryContainer,
            solidContent = MaterialTheme.colorScheme.onSecondaryContainer
        )

    val info: TagTheme
        @Composable get() = TagTheme(
            mainColor = MaterialTheme.colorScheme.onSecondaryContainer,
            solidContainer = MaterialTheme.colorScheme.secondaryContainer,
            solidContent = MaterialTheme.colorScheme.onSecondaryContainer
        )

    val success: TagTheme
        @Composable get() = TagTheme(
            mainColor = AppColors.success,
            solidContainer = AppColors.success,
            solidContent = Color.White
        )

    val warning: TagTheme
        @Composable get() = TagTheme(
            mainColor = AppColors.warning,
            solidContainer = AppColors.warning,
            solidContent = Color.White
        )

    val error: TagTheme
        @Composable get() = TagTheme(
            mainColor = MaterialTheme.colorScheme.error,
            solidContainer = MaterialTheme.colorScheme.errorContainer,
            solidContent = MaterialTheme.colorScheme.onErrorContainer
        )
}

private object TagDefaults {
    @Composable
    fun of(state: TagState, style: TagStyle): TagColors {
        val theme = when (state) {
            TagState.DEFAULT -> StateColors.default
            TagState.INFO -> StateColors.info
            TagState.SUCCESS -> StateColors.success
            TagState.WARNING -> StateColors.warning
            TagState.ERROR -> StateColors.error
        }

        return when (style) {
            TagStyle.SOLID -> solidTagColors(theme)
            TagStyle.OUTLINED -> outlinedTagColors(theme)
            TagStyle.BORDERLESS -> borderlessTagColors(theme)
            TagStyle.INVERTED -> invertedTagColors(theme)
        }
    }
}

@Composable
fun Tag(
    text: String,
    style: TagStyle,
    state: TagState,
    modifier: Modifier = Modifier
) {
    val colors = TagDefaults.of(state, style)
    Box(
        modifier = modifier
            .background(colors.containerColor, RoundedCornerShape(6.dp))
            .border(1.dp, colors.borderColor, RoundedCornerShape(6.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = colors.contentColor
        )
    }
}

@ThemePreviews
@Composable
private fun TagPreview() {
    TravelAppTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TagStyle.entries.forEach { style ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TagState.entries.forEach { state ->
                        Tag(
                            text = state.name.lowercase().replaceFirstChar { it.uppercase() },
                            style = style,
                            state = state
                        )
                    }
                }
            }
        }
    }
}