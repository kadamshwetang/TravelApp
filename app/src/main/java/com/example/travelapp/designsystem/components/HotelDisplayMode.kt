package com.example.travelapp.designsystem.components

import android.annotation.SuppressLint
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.example.travelapp.R

enum class HotelDisplayMode {
    LIST, GRID
}

@SuppressLint("ComposableNaming")
@Composable
fun HotelDisplayMode.getTintWithCurrentMode(
    currentHotelDisplayMode: HotelDisplayMode
) = if (this == currentHotelDisplayMode) {
    MaterialTheme.colorScheme.primary
} else {
    MaterialTheme.colorScheme.onSurfaceVariant
}

fun HotelDisplayMode.getIconResWithCurrentMode(currentHotelDisplayMode: HotelDisplayMode): Int {
    return when (this) {
        HotelDisplayMode.LIST ->
            if (this == currentHotelDisplayMode) R.drawable.ic_document else R.drawable.ic_document_border

        HotelDisplayMode.GRID ->
            if (this == currentHotelDisplayMode) R.drawable.ic_category else R.drawable.ic_category_border
    }
}