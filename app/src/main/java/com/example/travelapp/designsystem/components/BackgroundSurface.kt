package com.example.travelapp.designsystem.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.lerp

@Composable
fun BackgroundSurface(
    modifier: Modifier = Modifier,
    color: Color = lerp(MaterialTheme.colorScheme.surfaceDim, MaterialTheme.colorScheme.background, 0.5f),
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxSize(),
        color = color,
        content = content
    )
}