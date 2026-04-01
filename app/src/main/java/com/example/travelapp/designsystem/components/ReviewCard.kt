package com.example.travelapp.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme

@Composable
fun ReviewCard(
    text: String,
    modifier: Modifier = Modifier,
    authorName: String,
    avatarUrl: String,
    date: String,
    rating: String
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ReviewCardHeader(
                modifier = Modifier.fillMaxWidth(),
                userName = authorName,
                avatarUrl = avatarUrl,
                date = date,
                rating = rating
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun ReviewCardHeader(
    userName: String,
    avatarUrl: String,
    date: String,
    rating: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop,
            model = avatarUrl,
            contentDescription = ""
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = userName,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = date,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Chip(
            toggled = true,
            onClick = { },
            text = rating,
            leadingIconResId = R.drawable.ic_star
        )
    }
}

@ThemePreviews
@Composable
private fun ReviewCardPreview() {
    TravelAppTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLowest) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ReviewCard(
                    authorName = "Alex Turner",
                    avatarUrl = "https://images.unsplash.com/photo-1566492031773-4f4e44671857",
                    text = "Lovely views and a relaxing ambiance. The swimming pool was a highlight.",
                    rating = "4.0",
                    date = "2022-05-16",
                    modifier = Modifier.fillMaxWidth()
                )
                ReviewCard(
                    authorName = "Robert Harris",
                    avatarUrl = "https://images.unsplash.com/photo-1543610892-0b1f7e6d8ac1",
                    text = "Expected more from a luxury hotel. The fitness center lacked proper maintenance, and the room service was slow.",
                    rating = "2.0",
                    date = "2022-02-06",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}