package com.example.travelapp.designsystem.components

import androidx.compose.foundation.Image // Added import for Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.travelapp.R

@ThemePreviews
@Composable
fun LogoIcon(
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
    shape: Shape = MaterialTheme.shapes.small
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(
                Brush.linearGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.inversePrimary
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.padding(3.dp),
            painter = painterResource(R.drawable.travel_app_logo),
            contentDescription = "Travel App Logo"
        )
    }
}