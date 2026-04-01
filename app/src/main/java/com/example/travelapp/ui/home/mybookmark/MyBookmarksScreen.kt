package com.example.travelapp.ui.home.mybookmark

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.travelapp.R
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.DevicePreviews
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.designsystem.components.HotelSummaries
import com.example.travelapp.designsystem.components.ListHotelCard
import com.example.travelapp.designsystem.components.Navbar
import com.example.travelapp.designsystem.components.NavbarAction
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.designsystem.components.SecondaryButton
import com.example.travelapp.designsystem.components.HotelDisplayMode
import com.example.travelapp.designsystem.components.ThemePreviews
import com.example.travelapp.designsystem.components.getIconResWithCurrentMode
import com.example.travelapp.designsystem.components.getTintWithCurrentMode
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.domain.entities.Hotel
import kotlinx.coroutines.launch

@Composable
fun MyBookmarkScreen(
    onNavigateClick: () -> Unit,
    onHotelClick: (hotelId: String) -> Unit,
    viewModel: MyBookmarkViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    RecentlyBookedScreenContent(
        modifier = Modifier.fillMaxSize(),
        state = state,
        onNavigateClick = onNavigateClick,
        onHotelClick = onHotelClick,
        onBookmarkHotelClick = { id, _ ->
            viewModel.OpenBottomSheet(hotelId = id)
        },
        onListClick = {
            viewModel.ChangeViewMode(HotelDisplayMode.LIST)
        },
        onGridClick = {
            viewModel.ChangeViewMode(HotelDisplayMode.GRID)
        },
        onDismissBottomSheetRequest = { viewModel.HideBottomSheet() },
        onDeleteBookmark = { id ->
            viewModel.DeleteBookmark(hotelId = id)
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RecentlyBookedScreenContent(
    state: MyBookmarkUiState,
    onNavigateClick: () -> Unit,
    onHotelClick: (hotelId: String) -> Unit,
    onBookmarkHotelClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    onListClick: () -> Unit,
    onGridClick: () -> Unit,
    onDismissBottomSheetRequest: () -> Unit,
    onDeleteBookmark: (hotelId: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()
    val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val hotel = state.hotelToDelete
    if (hotel != null) {
        ModalBottomSheet(
            modifier = Modifier.fillMaxWidth(),
            onDismissRequest = onDismissBottomSheetRequest,
            sheetState = bottomSheetState,
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ) {
            RemoveBookmarkBottomSheet(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 24.dp)
                    .navigationBarsPadding(),
                hotel = hotel,
                onCancelClick = {
                    coroutineScope
                        .launch { bottomSheetState.hide() }
                        .invokeOnCompletion { onDismissBottomSheetRequest() }
                },
                onRemoveClick = {
                    coroutineScope
                        .launch { bottomSheetState.hide() }
                        .invokeOnCompletion { onDeleteBookmark(hotel.hotel.id) }
                }
            )
        }
    }


    Column(modifier = modifier) {
        MyBookmarkNavbar(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 24.dp, start = 8.dp, end = 8.dp),
            hotelDisplayMode = state.hotelDisplayMode,
            onNavigateClick = onNavigateClick,
            onListClick = onListClick,
            onGridClick = onGridClick
        )
        DeletingProgressIndicator(
            modifier = Modifier.fillMaxWidth(),
            isDeleting = state.isDeleting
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
            onBookmarkHotelClick = { id, _ -> onBookmarkHotelClick(id, true) }
        )
    }
}

@Composable
private fun RemoveBookmarkBottomSheet(
    hotel: HotelSummary,
    onCancelClick: () -> Unit,
    onRemoveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.remove_from_bookmarks),
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )

        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp)
        )

        ListHotelCard(
            imageUrl = hotel.hotel.imageUrl,
            name = hotel.hotel.name,
            city = "$${hotel.hotel.city}, ${hotel.hotel.country}",
            rating = hotel.displayRating,
            reviews = stringResource(id = R.string.reviews, hotel.hotel.numberOfReviews),
            pricePerNight = hotel.displayPrice,
            bookmarked = true,
            onClick = { },
            onBookmarkClick = { }
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp)
        ) {
            SecondaryButton(
                modifier = Modifier.weight(1f),
                text = stringResource(R.string.cancel),
                onClick = onCancelClick
            )
            Spacer(modifier = Modifier.width(12.dp))
            PrimaryButton(
                modifier = Modifier.weight(1f),
                text = stringResource(R.string.yes_remove),
                onClick = onRemoveClick
            )
        }
    }
}

@Composable
private fun DeletingProgressIndicator(
    isDeleting: Boolean,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        modifier = modifier,
        visible = isDeleting
    ) {
        LinearProgressIndicator(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Composable
private fun MyBookmarkNavbar(
    hotelDisplayMode: HotelDisplayMode,
    onNavigateClick: () -> Unit,
    onListClick: () -> Unit,
    onGridClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Navbar(
        modifier = modifier,
        title = stringResource(R.string.my_bookmark),
        onNavigateClick = onNavigateClick
    ) {
        NavbarAction(
            iconResId = HotelDisplayMode.LIST.getIconResWithCurrentMode(hotelDisplayMode),
            onClick = onListClick,
            contentDescription = stringResource(R.string.display_as_a_list),
            tint = HotelDisplayMode.LIST.getTintWithCurrentMode(hotelDisplayMode)
        )
        NavbarAction(
            iconResId = HotelDisplayMode.GRID.getIconResWithCurrentMode(hotelDisplayMode),
            onClick = onGridClick,
            contentDescription = stringResource(R.string.display_as_a_grid),
            tint = HotelDisplayMode.GRID.getTintWithCurrentMode(hotelDisplayMode)
        )
    }
}

// --- PREVIEWS ---

// Mock Data Objects
private val mockHotel = Hotel(
    id = "1",
    imageUrl = "https://example.com/hotel.jpg",
    name = "The Grand Resort",
    city = "Paris",
    country = "France",
    numberOfReviews = 1254,
    price = 5000.0,
    rating = 4.1
)

private val mockHotelSummary = HotelSummary(
    hotel = mockHotel,
    isBookmarked = true
)

private val mockHotels = listOf(
    mockHotelSummary,
    mockHotelSummary.copy(hotel = mockHotel.copy(id = "2", name = "Sunset Villa")),
    mockHotelSummary.copy(hotel = mockHotel.copy(id = "3", name = "City Center Hotel"))
)

@ThemePreviews
@Composable
private fun MyBookmarkPreview_Success_List() {
    TravelAppTheme {
        BackgroundSurface {
            RecentlyBookedScreenContent(
                modifier = Modifier.fillMaxSize(),
                state = MyBookmarkUiState(
                    hotels = mockHotels,
                    hotelDisplayMode = HotelDisplayMode.LIST,
                    isLoading = false
                ),
                onNavigateClick = {},
                onHotelClick = {},
                onBookmarkHotelClick = { _, _ -> },
                onListClick = {},
                onGridClick = {},
                onDismissBottomSheetRequest = {},
                onDeleteBookmark = {}
            )
        }
    }
}

@DevicePreviews
@Composable
private fun MyBookmarkPreview_Success_Grid() {
    TravelAppTheme {
        BackgroundSurface {
            RecentlyBookedScreenContent(
                modifier = Modifier.fillMaxSize(),
                state = MyBookmarkUiState(
                    hotels = mockHotels,
                    hotelDisplayMode = HotelDisplayMode.GRID,
                    isLoading = false
                ),
                onNavigateClick = {},
                onHotelClick = {},
                onBookmarkHotelClick = { _, _ -> },
                onListClick = {},
                onGridClick = {},
                onDismissBottomSheetRequest = {},
                onDeleteBookmark = {}
            )
        }
    }
}