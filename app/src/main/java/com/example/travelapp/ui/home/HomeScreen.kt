package com.example.travelapp.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.R
import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.domain.valueobjects.stringResId
import com.example.travelapp.designsystem.components.Chip
import com.example.travelapp.designsystem.components.ImageHotelCard
import com.example.travelapp.designsystem.components.ListHotelCard
import com.example.travelapp.designsystem.components.NavbarAction
import com.example.travelapp.designsystem.components.TopDestinationNavbar
import com.example.travelapp.designsystem.components.SearchBar
import com.example.travelapp.designsystem.components.TextButton
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.DevicePreviews
import com.example.travelapp.designsystem.components.ThemePreviews
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.domain.entities.Hotel

@Composable
fun HomeScreen(
    onBookmarksClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onSearchClick: () -> Unit,
    onSeeAllBookedHotelsClick: () -> Unit,
    onPreviewHotelClick: (hotelId: String) -> Unit,
    viewModel: HomeScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    HomeScreenContent(
        onBookmarksClick = onBookmarksClick,
        onNotificationsClick = onNotificationsClick,
        modifier = Modifier.fillMaxSize(),
        state = state,
        onSearchClick = onSearchClick,
        onHotelCategoryClick = { viewModel.changeHotelCategory(it) },
        onPreviewHotelClick = onPreviewHotelClick,
        onBookmarkHotelClick = { id, isBookmarked ->
            viewModel.handleBookmarkHotel(id, isBookmarked)
        },
        onSeeAllBookedHotelsClick = onSeeAllBookedHotelsClick
    )
}

@Composable
private fun HomeScreenContent(
    onBookmarksClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    modifier: Modifier = Modifier,
    state: HomeUiState,
    onSearchClick: () -> Unit,
    onHotelCategoryClick: (category: HotelCategory) -> Unit,
    onPreviewHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    onSeeAllBookedHotelsClick: () -> Unit
) {
    Column(modifier = modifier) {
        HomeNavbar(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 24.dp, start = 24.dp, end = 8.dp),
            onBookmarksClick = onBookmarksClick,
            onNotificationsClick = onNotificationsClick
        )
        ScreenContent(
            state = state,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            onSearchClick = onSearchClick,
            onHotelCategoryClick = onHotelCategoryClick,
            onPreviewHotelClick = onPreviewHotelClick,
            onBookmarkHotelClick = onBookmarkHotelClick,
            onSeeAllBookedHotelsClick = onSeeAllBookedHotelsClick
        )

    }
}

@Composable
private fun HomeNavbar(
    onBookmarksClick: () -> Unit, onNotificationsClick: () -> Unit, modifier: Modifier = Modifier
) {
    TopDestinationNavbar(
        modifier = modifier, title = stringResource(id = R.string.app_name)
    ) {
        NavbarAction(
            iconResId = R.drawable.ic_notification_border,
            onClick = onNotificationsClick,
            contentDescription = stringResource(R.string.notifications)
        )
        NavbarAction(
            iconResId = R.drawable.ic_bookmark_border,
            onClick = onBookmarksClick,
            contentDescription = stringResource(R.string.my_bookmarks)
        )
    }
}

@Composable
private fun ScreenContent(
    state: HomeUiState,
    modifier: Modifier = Modifier,
    onSearchClick: () -> Unit,
    onHotelCategoryClick: (category: HotelCategory) -> Unit,
    onPreviewHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    onSeeAllBookedHotelsClick: () -> Unit,
) {
    Column(
        modifier = modifier, verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Greeting(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(top = 24.dp),
            name = state.userName
        )
        Search(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            onClick = onSearchClick
        )
        HotelCategory(
            modifier = Modifier.fillMaxWidth(),
            selectedCategory = state.hotelCategory,
            onClick = onHotelCategoryClick
        )
        HotelRow(
            isLoading = state.isHotelByCategoryLoading,
            hotels = state.hotels,
            onPreviewHotelClick = onPreviewHotelClick,
            onBookmarkHotelClick = onBookmarkHotelClick,
            modifier = Modifier.fillMaxWidth()
        )

        RecentlyBooked(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            hotels = state.recentlyBookedHotels,
            onPreviewHotelClick = onPreviewHotelClick,
            onBookmarkHotelClick = onBookmarkHotelClick,
            onSeeAllClick = onSeeAllBookedHotelsClick
        )

    }
}

@Composable
private fun Greeting(
    name: String?, modifier: Modifier = Modifier
) {
    val text = if (name.isNullOrBlank()) {
        stringResource(R.string.hello)
    } else {
        stringResource(R.string.hello_name, name)
    }
    Text(
        modifier = modifier,
        text = text,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Search(
    onClick: () -> Unit, modifier: Modifier = Modifier
) {
    SearchBar(
        value = "",
        onValueChanged = {},
        onSearchKeyboardAction = { },
        modifier = modifier,
        onClick = onClick
    )
}

@Composable
private fun HotelCategory(
    selectedCategory: HotelCategory,
    onClick: (category: HotelCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    val categories = remember { HotelCategory.entries.toTypedArray() }

    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 24.dp)
    ) {
        items(items = categories, key = { item -> item.ordinal }) { category ->
            val toggled = category == selectedCategory
            Chip(
                text = stringResource(category.stringResId),
                toggled = toggled,
                onClick = { onClick(category) },
            )
        }
    }
}

@Composable
private fun HotelRow(
    isLoading: Boolean,
    hotels: List<HotelSummary>,
    onPreviewHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    modifier: Modifier = Modifier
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
                CircularProgressIndicator(color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    modifier = Modifier.padding(top = 32.dp),
                    text = "Hold on, we are looking for hotels",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        LazyRow(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(horizontal = 24.dp)
        ) {
            items(items = hotels, key = { item -> item.hotel.id }) { item ->
                ImageHotelCard(
                    imageUrl = item.hotel.imageUrl,
                    name = item.hotel.name,
                    city = "${item.hotel.city}, ${item.hotel.country}",
                    pricePerNight = item.displayPrice,
                    rating = item.displayRating,
                    bookmarked = item.isBookmarked,
                    onBookmarkClick = { onBookmarkHotelClick(item.hotel.id, item.isBookmarked) },
                    onClick = { onPreviewHotelClick(item.hotel.id) })
            }
        }
    }
}


@Composable
private fun RecentlyBooked(
    hotels: List<HotelSummary>,
    onSeeAllClick: () -> Unit,
    onPreviewHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    if (hotels.isNotEmpty())
        Column(
            modifier = modifier, verticalArrangement = Arrangement.spacedBy(1.dp)
        ) {
            RecentlyBookedHeader(
                modifier = Modifier.fillMaxWidth(), onSeeAllClick = onSeeAllClick
            )
            RecentlyBookedHotels(
                modifier = Modifier.fillMaxWidth(),
                hotels = hotels,
                onPreviewHotelClick = onPreviewHotelClick,
                onBookmarkHotelClick = onBookmarkHotelClick
            )
        }
}

@Composable
private fun RecentlyBookedHeader(
    onSeeAllClick: () -> Unit, modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Recently bookmarked",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        TextButton(
            text = "See all",
            onClick = onSeeAllClick
        )
    }
}

@Composable
private fun RecentlyBookedHotels(
    hotels: List<HotelSummary>,
    onPreviewHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        hotels.forEach { item ->
            ListHotelCard(
                imageUrl = item.hotel.imageUrl,
                name = item.hotel.name,
                city = stringResource(R.string.city_country, item.hotel.city, item.hotel.country),
                pricePerNight = item.displayPrice,
                rating = item.displayRating,
                reviews = stringResource(R.string.reviews, item.hotel.numberOfReviews),
                bookmarked = item.isBookmarked,
                onBookmarkClick = { onBookmarkHotelClick(item.hotel.id, item.isBookmarked) },
                onClick = { onPreviewHotelClick(item.hotel.id) })
        }
    }
}

@DevicePreviews
@Composable
private fun HomeScreenPreview() {
    val sampleHotels = listOf(
        HotelSummary(
            hotel = Hotel(
                id = "1",
                imageUrl = "https://images.unsplash.com/photo-1455587734955-081b22074882",
                name = "Luxury Haven Hotel",
                country = "England",
                city = "London",
                rating = 4.8,
                numberOfReviews = 1200,
                price = 230.0
            ),
            isBookmarked = false
        ),
        HotelSummary(
            hotel = Hotel(
                id = "2",
                imageUrl = "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb",
                name = "Riverside Retreat",
                country = "England",
                city = "London",
                rating = 4.5,
                numberOfReviews = 800,
                price = 150.0
            ),
            isBookmarked = true
        )
    )
    val state = HomeUiState(
        userName = "Shwetang",
        hotelCategory = HotelCategory.RECOMMENDED,
        hotels = sampleHotels,
        recentlyBookedHotels = sampleHotels,
        isHotelByCategoryLoading = false
    )
    TravelAppTheme {
        BackgroundSurface(modifier = Modifier.fillMaxSize()) {
            HomeScreenContent(
                onBookmarksClick = {},
                onNotificationsClick = {},
                modifier = Modifier.fillMaxSize(),
                state = state,
                onSearchClick = {},
                onHotelCategoryClick = {},
                onPreviewHotelClick = {},
                onBookmarkHotelClick = { _, _ -> },
                onSeeAllBookedHotelsClick = {}
            )
        }
    }
}