package com.example.travelapp.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.travelapp.designsystem.theme.TravelAppTheme

@Composable
fun <T> SliderIndicator(
    slides: List<T>,
    currentSlide: T,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {
        slides.forEach { slide ->
            val active = slide == currentSlide
            IndicatorDot(
                modifier = Modifier.padding(horizontal = 8.dp),
                active = active
            )
        }
    }
}

@Composable
private fun IndicatorDot(
    active: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(8.dp)
            .clip(CircleShape)
            .then(
                if (active) {
                    Modifier.background(MaterialTheme.colorScheme.primary)
                } else {
                    Modifier.background(MaterialTheme.colorScheme.surfaceVariant)
                }
            )
    )
}

@ThemePreviews
@Composable
private fun SliderIndicatorPreview() {
    TravelAppTheme {
        BackgroundSurface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SliderIndicator(
                    slides = listOf(1, 2, 3),
                    currentSlide = 1
                )
                SliderIndicator(
                    slides = listOf(1, 2, 3),
                    currentSlide = 2
                )
                SliderIndicator(
                    slides = listOf(1, 2, 3),
                    currentSlide = 3
                )
            }
        }
    }
}
