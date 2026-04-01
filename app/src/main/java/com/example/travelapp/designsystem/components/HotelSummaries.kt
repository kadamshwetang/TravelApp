package com.example.travelapp.designsystem.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.travelapp.R
import com.example.travelapp.domain.entities.Hotel
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.designsystem.theme.TravelAppTheme

@Composable
fun HotelSummaries(
    isLoading: Boolean,
    hotelDisplayMode: HotelDisplayMode,
    hotels: List<HotelSummary>,
    onHotelClick: (hotelId: String) -> Unit,
    modifier: Modifier = Modifier,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit
) {
    if (isLoading) {
        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // FIXED: Changed from onPrimary to primary for the indicator
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                Text(
                    modifier = Modifier.padding(top = 32.dp),
                    text = "Hold on we are looking for hotels!",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge,
                    // FIXED: Changed from onPrimary to onSurfaceVariant for standard contrast
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        AnimatedContent(
            modifier = modifier,
            targetState = hotelDisplayMode,
            label = ""
        ) { viewMode ->
            if (viewMode == HotelDisplayMode.LIST) {
                HotelList(
                    modifier = Modifier.fillMaxWidth(),
                    hotels = hotels,
                    onHotelClick = onHotelClick,
                    onBookmarkHotelClick = onBookmarkHotelClick
                )
            } else {
                HotelGrid(
                    modifier = Modifier.fillMaxWidth(),
                    hotels = hotels,
                    onHotelClick = onHotelClick,
                    onBookmarkHotelClick = onBookmarkHotelClick
                )
            }
        }
    }
}

@Composable
private fun HotelList(
    hotels: List<HotelSummary>,
    onHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        items(items = hotels, key = { it.hotel.id }) { item ->
            ListHotelCard(
                imageUrl = item.hotel.imageUrl,
                name = item.hotel.name,
                city = "${item.hotel.city}, ${item.hotel.country}",
                pricePerNight = item.displayPrice,
                rating = item.displayRating,
                reviews = stringResource(R.string.reviews, item.hotel.numberOfReviews),
                bookmarked = item.isBookmarked,
                onBookmarkClick = { onBookmarkHotelClick(item.hotel.id, item.isBookmarked) },
                onClick = { onHotelClick(item.hotel.id) }
            )
        }
    }
}

@Composable
private fun HotelGrid(
    hotels: List<HotelSummary>,
    onHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Adaptive(minSize = 160.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        items(items = hotels, key = { it.hotel.id }) { item ->
            GridHotelCard(
                imageUrl = item.hotel.imageUrl,
                name = item.hotel.name,
                city = "${item.hotel.city}, ${item.hotel.country}",
                pricePerNight = item.displayPrice,
                rating = item.displayRating,
                bookmarked = item.isBookmarked,
                onBookmarkClick = { onBookmarkHotelClick(item.hotel.id, item.isBookmarked) },
                onClick = { onHotelClick(item.hotel.id) }
            )
        }
    }
}

// --- Added Previews ---

@ThemePreviews
@Composable
fun HotelSummariesPreview() {
    val mockHotels = listOf(
        HotelSummary(
            hotel = Hotel(
                id = "1",
                imageUrl = "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb",
                name = "Luxury Haven Hotel",
                country = "England",
                city = "London",
                rating = 4.8,
                numberOfReviews = 124,
                price = 250.0
            ),
            isBookmarked = true
        ),
        HotelSummary(
            hotel = Hotel(
                id = "2",
                imageUrl = "https://images.unsplash.com/photo-1566492031773-4f4e44671857",
                name = "Riverside Retreat",
                country = "USA",
                city = "Seattle",
                rating = 4.2,
                numberOfReviews = 89,
                price = 150.0
            ),
            isBookmarked = false
        )
    )

    TravelAppTheme {
        BackgroundSurface {
            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "Loading State",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                HotelSummaries(
                    isLoading = true,
                    hotelDisplayMode = HotelDisplayMode.LIST,
                    hotels = emptyList(),
                    onHotelClick = {},
                    onBookmarkHotelClick = { _, _ -> },
                    modifier = Modifier.weight(0.5f)
                )

                Text(
                    text = "List View Mode",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                HotelSummaries(
                    isLoading = false,
                    hotelDisplayMode = HotelDisplayMode.LIST,
                    hotels = mockHotels,
                    onHotelClick = {},
                    onBookmarkHotelClick = { _, _ -> },
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "Grid View Mode",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                HotelSummaries(
                    isLoading = false,
                    hotelDisplayMode = HotelDisplayMode.GRID,
                    hotels = mockHotels,
                    onHotelClick = {},
                    onBookmarkHotelClick = { _, _ -> },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}