package com.example.travelapp.ui.booking

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.travelapp.R
import com.example.travelapp.domain.entities.BookedHotel
import com.example.travelapp.domain.valueobjects.BookingStatus
import com.example.travelapp.domain.entities.Hotel
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.Chip
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.designsystem.components.SecondaryButton
import com.example.travelapp.designsystem.components.Tag
import com.example.travelapp.designsystem.components.TagStyle
import com.example.travelapp.designsystem.components.TopDestinationNavbar
import com.example.travelapp.designsystem.theme.TravelAppTheme
import kotlinx.coroutines.launch

@Composable
fun BookingScreen(
    viewModel: BookingScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    BookingScreenContent(
        modifier = Modifier.fillMaxSize(),
        state = state,
        onCancelBookingConfirmed = {
            viewModel.handleIntent(BookingScreenIntent.ConfirmBookingCanceling(it))
        },
        onChangeStatusFilter = {
            viewModel.handleIntent(BookingScreenIntent.ChangeBookingStatusFiler(it))
        },
        onDismissBottomSheetRequest = {
            viewModel.handleIntent(BookingScreenIntent.HideBottomSheet)
        },
        onCancelClick = {
            viewModel.handleIntent(BookingScreenIntent.CancelBooking(it))
        },
        onViewTicketClick = {}
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BookingScreenContent(
    state: BookingScreenUiState,
    onCancelBookingConfirmed: (hotel: Hotel) -> Unit,
    onChangeStatusFilter: (status: BookingStatus) -> Unit,
    modifier: Modifier = Modifier,
    onDismissBottomSheetRequest: () -> Unit,
    onCancelClick: (hotel: Hotel) -> Unit,
    onViewTicketClick: (hotelId: String) -> Unit
) {

    val coroutineScope = rememberCoroutineScope()
    val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val hotel = state.hotelToCancel

    BackHandler(enabled = hotel != null) {
        coroutineScope
            .launch { bottomSheetState.hide() }
            .invokeOnCompletion { onDismissBottomSheetRequest() }
    }

    if (hotel != null) {
        ModalBottomSheet(
            modifier = Modifier.fillMaxWidth(),
            onDismissRequest = onDismissBottomSheetRequest,
            sheetState = bottomSheetState,
            containerColor = MaterialTheme.colorScheme.surface // Updated to standard surface
        ) {
            CancelBookingBottomSheet(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 24.dp)
                    .navigationBarsPadding(),
                onCancelClick = {
                    coroutineScope
                        .launch { bottomSheetState.hide() }
                        .invokeOnCompletion { onDismissBottomSheetRequest() }
                },
                onContinueClick = {
                    coroutineScope
                        .launch { bottomSheetState.hide() }
                        .invokeOnCompletion { onCancelBookingConfirmed(hotel) }
                }
            )
        }
    }

    Column(modifier = modifier) {
        MyBookingTopBar(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(24.dp)
        )

        BookingStatusFilter(
            modifier = Modifier.fillMaxWidth(),
            currentStatus = state.bookingStatusFilter,
            onStatusClick = onChangeStatusFilter
        )

        CancelProgressIndicator(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            isCanceling = state.isLoading
        )
        BookedHotels(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
                .padding(horizontal = 24.dp)
                .weight(1f),
            isLoading = state.isLoading,
            hotels = state.hotelsToDisplay,
            onCancelClick = onCancelClick,
            onViewTicketClick = onViewTicketClick
        )
    }
}

@Composable
private fun BookingStatusFilter(
    modifier: Modifier,
    currentStatus: BookingStatus,
    onStatusClick: (status: BookingStatus) -> Unit
) {
    val items = remember { BookingStatus.entries.toTypedArray() }

    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = items, key = { it.ordinal }) { status ->
            Chip(
                toggled = status == currentStatus,
                onClick = { onStatusClick(status) },
                text = stringResource(id = status.asStringRes())
            )
        }
    }
}

@Composable
private fun BookedHotels(
    modifier: Modifier,
    isLoading: Boolean,
    hotels: List<BookedHotel>,
    onCancelClick: (hotel: Hotel) -> Unit,
    onViewTicketClick: (hotelId: String) -> Unit
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp),
        contentPadding = PaddingValues(vertical = 20.dp)
    ) {
        items(items = hotels, key = { it.hotel.id }) { bookedHotel ->
            BookedHotelListItem(
                modifier = Modifier.fillMaxWidth(),
                name = bookedHotel.hotel.name,
                address = bookedHotel.address,
                imageUrl = bookedHotel.hotel.imageUrl,
                status = bookedHotel.status,
                onCancelClick = { onCancelClick(bookedHotel.hotel) },
                onViewTicketClick = { onViewTicketClick(bookedHotel.hotel.id) }
            )
        }
    }
}

@Composable
private fun BookedHotelListItem(
    modifier: Modifier,
    name: String,
    address: String,
    imageUrl: String?,
    status: BookingStatus,
    onCancelClick: () -> Unit,
    onViewTicketClick: () -> Unit
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 1.dp,
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            BookedHotelListItemDetails(
                modifier = Modifier.fillMaxWidth(),
                name = name,
                address = address,
                status = status,
                imageUrl = imageUrl
            )
            HorizontalDivider(modifier = Modifier.fillMaxWidth())
            if (status == BookingStatus.ONGOING) {
                BookedHotelListItemButtons(
                    modifier = Modifier.fillMaxWidth(),
                    onCancelClick = onCancelClick,
                    onViewTicketClick = onViewTicketClick
                )
            } else {
                Tag(
                    text = stringResource(id = status.asBodyStringRes()),
                    style = TagStyle.INVERTED,
                    state = status.asTagState()
                )
            }
        }
    }
}

@Composable
private fun BookedHotelListItemButtons(
    modifier: Modifier,
    onCancelClick: () -> Unit,
    onViewTicketClick: () -> Unit
) {
    val buttonContentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SecondaryButton(
            modifier = Modifier.weight(1f),
            text = stringResource(R.string.cancel),
            onClick = onCancelClick,
            contentPadding = buttonContentPadding
        )

        PrimaryButton(
            modifier = Modifier.weight(1f),
            text = stringResource(R.string.view),
            onClick = onViewTicketClick,
            contentPadding = buttonContentPadding,
            enabled = false
        )
    }
}

@Composable
private fun BookedHotelListItemDetails(
    modifier: Modifier,
    name: String,
    address: String,
    status: BookingStatus,
    imageUrl: String?
) {
    Row(
        modifier = modifier.height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        AsyncImage(
            modifier = Modifier
                .size(100.dp)
                .clip(MaterialTheme.shapes.small),
            model = imageUrl,
            contentDescription = name,
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface, // Updated to high-emphasis text color
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = address,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant, // Updated to medium-emphasis text color
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Tag(
                text = stringResource(id = status.asLabelStringRes()),
                style = TagStyle.INVERTED,
                state = status.asTagState()
            )
        }
    }
}

@Composable
private fun CancelProgressIndicator(
    modifier: Modifier,
    isCanceling: Boolean
) {
    AnimatedVisibility(
        modifier = modifier,
        visible = isCanceling,
        enter = expandVertically(),
        exit = shrinkVertically()
    ) {
        LinearProgressIndicator(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary // Updated to standard active indicator color
        )
    }
}

@Composable
private fun MyBookingTopBar(modifier: Modifier) {
    TopDestinationNavbar(
        modifier = modifier,
        title = stringResource(R.string.my_bookings),
        actions = {}
    )
}

@Composable
private fun CancelBookingBottomSheet(
    onCancelClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.cancel_booking),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.error
        )

        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp)
        )
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.are_you_sure_you_want_to_cancel_the_hotel_booking),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface // Updated to onSurface
        )

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            text = stringResource(R.string.only_80_of_money_can_refund_from_your_payment),
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant // Updated to onSurfaceVariant
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp)
        ) {
            SecondaryButton(
                modifier = Modifier.weight(1f),
                text = stringResource(id = R.string.cancel),
                onClick = onCancelClick
            )
            Spacer(modifier = Modifier.width(12.dp))
            PrimaryButton(
                modifier = Modifier.weight(1f),
                text = stringResource(R.string.yes_continue),
                onClick = onContinueClick
            )
        }
    }
}

// --- Added Previews ---

@Preview(showBackground = true, heightDp = 800)
@Composable
fun BookingScreenPreview() {
    val mockHotel1 = BookedHotel(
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
        status = BookingStatus.ONGOING
    )
    val mockHotel2 = BookedHotel(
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
        status = BookingStatus.COMPLETED
    )

    val mockState = BookingScreenUiState(
        isLoading = false,
        bookingStatusFilter = BookingStatus.ONGOING,
        hotels = listOf(mockHotel1, mockHotel2),
        hotelToCancel = null
    )

    TravelAppTheme {
        BackgroundSurface {
            BookingScreenContent(
                state = mockState,
                onCancelBookingConfirmed = {},
                onChangeStatusFilter = {},
                onDismissBottomSheetRequest = {},
                onCancelClick = {},
                onViewTicketClick = {}
            )
        }
    }
}