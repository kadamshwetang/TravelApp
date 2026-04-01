package com.example.travelapp.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme

@Composable
fun ReviewsLabel(
    numberOfReview: Int,
    rating: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Icon(
            modifier = Modifier.size(16.dp),
            painter = painterResource(id = R.drawable.ic_star),
            contentDescription = "",
            tint = MaterialTheme.colorScheme.tertiary // Updated for accent emphasis
        )
        Text(
            modifier = Modifier.padding(start = 4.dp, end = 8.dp),
            text = rating,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface // Kept for high emphasis
        )
        Text(
            text = stringResource(id = R.string.reviews, numberOfReview),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant // Updated for secondary/supporting emphasis
        )
    }
}

@ThemePreviews
@Composable
fun ReviewsLabelPreview() {
    TravelAppTheme {
        BackgroundSurface{
            ReviewsLabel(
                1000,
                "4.1"
            )
        }
    }
}