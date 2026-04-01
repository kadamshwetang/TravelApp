package com.example.travelapp.ui.home.recentlybooked

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.R
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.DevicePreviews
import com.example.travelapp.designsystem.components.HotelDisplayMode
import com.example.travelapp.designsystem.components.HotelSummaries
import com.example.travelapp.designsystem.components.Navbar
import com.example.travelapp.designsystem.components.NavbarAction
import com.example.travelapp.designsystem.components.getIconResWithCurrentMode
import com.example.travelapp.designsystem.components.getTintWithCurrentMode
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.domain.entities.Hotel
import com.example.travelapp.domain.entities.HotelSummary

@Composable
fun RecentlyBookedScreen(
    onNavigateClick: () -> Unit,
    onHotelClick: (hotelId: String) -> Unit,
    viewModel: RecentlyBookedScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    RecentlyBookedScreenContent(
        modifier = Modifier.fillMaxSize(),
        state = state,
        onNavigateClick = onNavigateClick,
        onHotelClick = onHotelClick,
        onBookmarkHotelClick = { id, isBookmarked ->
            viewModel.BookmarkHotel(hotelId = id, isBookmarked = isBookmarked)
        },
        onListClick = {
            viewModel.ChangeViewMode(HotelDisplayMode.LIST)
        },
        onGridClick = {
            viewModel.ChangeViewMode(HotelDisplayMode.GRID)
        })
}

@Composable
private fun RecentlyBookedScreenContent(
    state: RecentlyBookedUiState,
    onNavigateClick: () -> Unit,
    onHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    onListClick: () -> Unit,
    onGridClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        RecentlyBookedNavbar(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 24.dp, start = 8.dp, end = 8.dp),
            hotelDisplayMode = state.hotelDisplayMode,
            onNavigateClick = onNavigateClick,
            onListClick = onListClick,
            onGridClick = onGridClick
        )
        HotelSummaries(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .weight(1f),
            isLoading = state.isLoading,
            hotelDisplayMode = state.hotelDisplayMode,
            hotels = state.hotels,
            onHotelClick = onHotelClick,
            onBookmarkHotelClick = onBookmarkHotelClick
        )

    }
}

@Composable
private fun RecentlyBookedNavbar(
    hotelDisplayMode: HotelDisplayMode,
    onNavigateClick: () -> Unit,
    onListClick: () -> Unit,
    onGridClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Navbar(
        modifier = modifier,
        title = stringResource(R.string.recently_booked),
        onNavigateClick = onNavigateClick
    ) {
        NavbarAction(

            iconResId = HotelDisplayMode.LIST.getIconResWithCurrentMode(hotelDisplayMode),

            onClick = onListClick,

            contentDescription = stringResource(R.string.display_as_list),

            tint = HotelDisplayMode.LIST.getTintWithCurrentMode(hotelDisplayMode)

        )

        NavbarAction(

            iconResId = HotelDisplayMode.GRID.getIconResWithCurrentMode(hotelDisplayMode),

            onClick = onGridClick,

            contentDescription = stringResource(R.string.display_as_grid),

            tint = HotelDisplayMode.GRID.getTintWithCurrentMode(hotelDisplayMode)

        )
    }
}

@DevicePreviews
@Composable
fun RecentlyBookedScreenPreview() {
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
        BackgroundSurface{
            RecentlyBookedScreenContent(
                modifier = Modifier.fillMaxSize(),
                state = RecentlyBookedUiState(
                    isLoading = false,
                    hotels = mockHotels,
                    hotelDisplayMode = HotelDisplayMode.LIST
                ),
                onNavigateClick = {},
                onHotelClick = {},
                onBookmarkHotelClick = { _, _ -> },
                onListClick = {},
                onGridClick = {}
            )
        }
    }
}
