package com.example.travelapp.ui.hoteldetails

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.travelapp.R
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.designsystem.components.DevicePreviews
import com.example.travelapp.designsystem.components.Dialog
import com.example.travelapp.designsystem.components.NavbarAction
import com.example.travelapp.designsystem.components.PrimaryButton
import com.example.travelapp.designsystem.components.ReviewCard
import com.example.travelapp.designsystem.components.ReviewsLabel
import com.example.travelapp.designsystem.components.SecondaryButton
import com.example.travelapp.designsystem.components.SliderIndicator
import com.example.travelapp.designsystem.components.TextButton
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.domain.entities.Hotel
import com.example.travelapp.domain.entities.HotelDetails
import com.example.travelapp.domain.entities.asDrawableRes
import com.example.travelapp.domain.entities.asStringRes
import com.example.travelapp.domain.valueobjects.HotelFacility
import com.example.travelapp.utils.toUiString
import java.time.LocalDate
import kotlin.collections.List
import kotlin.collections.drop
import kotlin.collections.forEach
import kotlin.collections.isNotEmpty
import kotlin.collections.mutableListOf
import kotlin.collections.take
import kotlin.collections.toList

@Composable
fun HotelDetailsScreen(
    onNavigationClick: () -> Unit,
    onGalleryClick: (hotelId: String) -> Unit,
    onMapClick: (hotelId: String) -> Unit,
    onReviewsClick: (hotelId: String) -> Unit,
    viewModel: HotelDetailsScreenViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    HotelDetailsScreenContent(
        modifier = Modifier.fillMaxWidth(),
        state = state,
        onNavigationClick = onNavigationClick,
        onGalleryClick = onGalleryClick,
        onReviewsClick = onReviewsClick,
        onBookmarkClick = { id, isBookmarked ->
            viewModel.ClickBookmark(hotelId = id, isBookmarked = isBookmarked)
        },
        onBookClick = { viewModel.BookHotel(it) }
    )
}

@Composable
private fun HotelDetailsScreenContent(
    state: HotelDetailsUiState,
    onNavigationClick: () -> Unit,
    onBookmarkClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    onGalleryClick: (hotelId: String) -> Unit,
    onReviewsClick: (hotelId: String) -> Unit,
    onBookClick: (hotelId: String) -> Unit,
    modifier: Modifier = Modifier
) {
    if (state is HotelDetailsUiState.Success && state.isHotelBooked) {
        HotelBookedDialog(onDismiss = onNavigationClick)
    }

    AnimatedContent(
        modifier = modifier,
        targetState = state,
        label = ""
    ) { state ->
        when (state) {
            is HotelDetailsUiState.Success -> {
                HotelDetails(
                    modifier = Modifier.fillMaxWidth(),
                    details = state.hotelDetails,
                    isBookmarked = state.isBookmarked,
                    onNavigationClick = onNavigationClick,
                    onBookmarkClick = onBookmarkClick,
                    onGalleryClick = { onGalleryClick(state.hotelDetails.hotel.id) },
                    onReviewsClick = { onReviewsClick(state.hotelDetails.hotel.id) },
                    onBookClick = { onBookClick(state.hotelDetails.hotel.id) }
                )
            }

            HotelDetailsUiState.Error -> TODO()
            HotelDetailsUiState.Loading -> {
                LoadingContent(Modifier.fillMaxSize())
            }
        }
    }
}

@Composable
private fun HotelBookedDialog(
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Image(
                modifier = Modifier.size(150.dp),
                painter = painterResource(id = R.drawable.il_payment_successful),
                contentDescription = null
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.payment_successful),
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = stringResource(R.string.successfully_made_payment_and_hotel_booking),
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                PrimaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.view),
                    onClick = onDismiss,
                    enabled = false
                )
                SecondaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.cancel),
                    onClick = onDismiss
                )
            }
        }
    }
}

@Composable
private fun LoadingContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun HotelDetails(
    details: HotelDetails,
    isBookmarked: Boolean,
    onNavigationClick: () -> Unit,
    onBookmarkClick: (hotelId: String, isBookmarked: Boolean) -> Unit,
    onGalleryClick: () -> Unit,
    onReviewsClick: () -> Unit,
    onBookClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var imageHeight by remember { mutableIntStateOf(0) }
    var topBarHeight by remember { mutableIntStateOf(0) }

    val isTopBarVisible by remember {
        derivedStateOf {
            scrollState.value > imageHeight - topBarHeight
        }
    }

    Box(
        modifier = modifier,
        contentAlignment = Alignment.TopStart
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .weight(1f)
            ) {
                ImageSlider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .onSizeChanged { imageHeight = it.height },
                    images = details.photoUrls
                )

                NameAndAddress(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .padding(top = 24.dp),
                    name = details.hotel.name,
                    address = "${details.address.addressLine1}, ${details.address.city}, ${details.address.country}"
                )

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 32.dp)
                )

                Gallery(
                    modifier = Modifier.fillMaxWidth(),
                    images = details.photoUrls,
                    onSeeAllClick = onGalleryClick
                )

                Details(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp)
                        .padding(horizontal = 24.dp),
                    numberOfBedrooms = details.hotelInformation.numberOfBedrooms,
                    numberOfBathrooms = details.hotelInformation.numberOfBathrooms,
                    squareMeters = details.hotelInformation.squareMeters
                )

                Description(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp)
                        .padding(horizontal = 24.dp),
                    text = details.description
                )

                Facilities(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp)
                        .padding(horizontal = 24.dp),
                    facilities = details.facilities
                )

                Review(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp)
                        .padding(horizontal = 24.dp),
                    reviews = details.reviews,
                    numberOfReviews = details.hotel.numberOfReviews,
                    rating = details.hotel.rating,
                    onSeeAllClick = onReviewsClick
                )
            }
            BookPanel(
                modifier = Modifier.fillMaxWidth(),
                price = "$${details.hotel.price.toInt()}",
                onClick = onBookClick
            )
        }

        TopBar(
            modifier = Modifier.onSizeChanged { topBarHeight = it.height },
            visible = isTopBarVisible,
            title = details.hotel.name,
            isBookmarked = isBookmarked,
            onNavigationClick = onNavigationClick,
            onBookmarkClick = { onBookmarkClick(details.hotel.id, isBookmarked) }
        )
    }

}

@Composable
private fun TopBar(
    title: String,
    isBookmarked: Boolean,
    visible: Boolean,
    onNavigationClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val title = if (visible) title else ""

    val icon = if (isBookmarked) R.drawable.ic_bookmark else R.drawable.ic_bookmark_border

    val tint = MaterialTheme.colorScheme.surfaceTint

    val bookmarkIconTint = if (isBookmarked) MaterialTheme.colorScheme.onSurface else tint


    Box(
        modifier = modifier
            .then(if (visible) modifier.background(MaterialTheme.colorScheme.surfaceContainer) else Modifier)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 24.dp, start = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigationClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_left),
                    contentDescription = stringResource(R.string.navigate_up),
                    tint = tint
                )
            }
            Text(
                modifier = Modifier.weight(1f),
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = tint,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.width(12.dp))
            Row(
                modifier = Modifier,
                horizontalArrangement = Arrangement.End
            ) {
                NavbarAction(
                    iconResId = icon,
                    onClick = onBookmarkClick,
                    contentDescription = "",
                    tint = bookmarkIconTint
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ImageSlider(
    images: List<String>,
    modifier: Modifier
) {
    val pagerState = rememberPagerState(pageCount = { images.size })

    Box(modifier = modifier.height(250.dp)) {
        HorizontalPager(
            modifier = Modifier.fillMaxSize(),
            state = pagerState
        ) { page ->
            AsyncImage(
                modifier = Modifier.fillMaxSize(),
                model = images[page],
                contentScale = ContentScale.Crop,
                contentDescription = ""
            )
        }

        SliderIndicator(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp),
            slides = images,
            currentSlide = images[pagerState.currentPage]
        )
    }
}

@Composable
private fun NameAndAddress(
    name: String,
    address: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                modifier = Modifier.size(20.dp),
                painter = painterResource(id = R.drawable.ic_location),
                contentDescription = "",
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = address,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun Gallery(
    images: List<String>,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.gallery_photos),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            TextButton(
                text = stringResource(R.string.see_all),
                onClick = onSeeAllClick
            )
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = images, key = { it }) { url ->
                AsyncImage(
                    modifier = Modifier
                        .size(width = 140.dp, height = 100.dp)
                        .clip(MaterialTheme.shapes.large)
                        .shadow(
                            elevation = 8.dp,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .background(
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentScale = ContentScale.Crop,
                    model = url,
                    contentDescription = "",
                )
            }
        }
    }
}

@Composable
private fun Details(
    numberOfBedrooms: Int,
    numberOfBathrooms: Int,
    squareMeters: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = stringResource(R.string.details),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LabeledIcon(
                modifier = Modifier.weight(1f),
                iconRes = R.drawable.ic_hotel,
                text = stringResource(R.string.hotels)
            )
            LabeledIcon(
                modifier = Modifier.weight(1f),
                iconRes = R.drawable.ic_bedroom,
                text = stringResource(R.string.bedrooms, numberOfBedrooms)
            )
            LabeledIcon(
                modifier = Modifier.weight(1f),
                iconRes = R.drawable.ic_bathroom,
                text = stringResource(R.string.bathrooms, numberOfBathrooms)
            )
            LabeledIcon(
                modifier = Modifier.weight(1f),
                iconRes = R.drawable.ic_square,
                text = stringResource(R.string.sq_m, squareMeters)
            )
        }
    }
}

@Composable
private fun LabeledIcon(
    @DrawableRes iconRes: Int,
    text: String,
    modifier: Modifier = Modifier
) {
    val brush = Brush.linearGradient(listOf(MaterialTheme.colorScheme.surfaceDim, MaterialTheme.colorScheme.primary))
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            modifier = Modifier
                .size(32.dp)
                .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                .drawWithCache {
                    onDrawWithContent {
                        drawContent()
                        drawRect(brush = brush, blendMode = BlendMode.SrcAtop)
                    }
                },
            painter = painterResource(iconRes),
            contentDescription = "",
            tint = MaterialTheme.colorScheme.inverseOnSurface
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}


@Composable
private fun Description(
    text: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(R.string.description),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun Facilities(
    facilities: List<HotelFacility>,
    modifier: Modifier = Modifier,
    column: Int = 4
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "Facilities",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        facilities.splitByRow().forEach { facilities ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                facilities.forEach { facility ->
                    LabeledIcon(
                        modifier = Modifier.weight(1f),
                        iconRes = facility.asDrawableRes(),
                        text = stringResource(facility.asStringRes())
                    )
                }

                val emptyColumns = column - facilities.size
                repeat(emptyColumns) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

private fun List<HotelFacility>.splitByRow(columns: Int = 4): List<List<HotelFacility>> {
    var mutableFacilities = this
    val result = mutableListOf<List<HotelFacility>>()

    while (mutableFacilities.isNotEmpty()) {
        val rowItems = mutableFacilities.take(columns)
        mutableFacilities = mutableFacilities.drop(columns)
        result.add(rowItems)
    }

    return result.toList()
}

@Composable
private fun Review(
    reviews: List<HotelDetails.Review>,
    numberOfReviews: Int,
    rating: Double,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.review),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            ReviewsLabel(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp),
                numberOfReview = numberOfReviews,
                rating = rating.toString()
            )
            TextButton(
                text = stringResource(id = R.string.see_all),
                onClick = onSeeAllClick
            )

        }

        reviews.take(3).forEach { review ->
            ReviewCard(
                modifier = Modifier.fillMaxWidth(),
                text = review.text,
                authorName = review.author.name,
                avatarUrl = review.author.avatarUrl,
                date = review.created.toUiString(),
                rating = review.rating.toString()
            )
        }
    }
}

@Composable
private fun BookPanel(
    price: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.background(color = MaterialTheme.colorScheme.primaryContainer)
    ) {
        HorizontalDivider(modifier = Modifier.fillMaxWidth())
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(modifier = Modifier.padding(end = 16.dp)) {
                Text(
                    modifier = Modifier.alignByBaseline(),
                    text = price,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .alignByBaseline(),
                    text = stringResource(R.string.per_night),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }

            PrimaryButton(
                modifier = Modifier.weight(1f),
                text = stringResource(R.string.book_now),
                onClick = onClick
            )
        }
    }
}

@DevicePreviews
@Composable
private fun HotelDetailsScreenContentPreview() {
    TravelAppTheme {
        val hotelDetails = HotelDetails(
            hotel = Hotel(
                id = "1",
                imageUrl = "",
                name = "Santorini Resort",
                country = "Greece",
                city = "Santorini",
                rating = 4.9,
                numberOfReviews = 120,
                price = 250.0
            ),
            address = HotelDetails.Address(
                country = "Greece",
                city = "Santorini",
                addressLine1 = "Fira, Santorini"
            ),
            description = "Experience the ultimate luxury at Santorini Resort. Our resort offers breathtaking views of the Aegean Sea and world-class amenities.",
            photoUrls = listOf("https://images.unsplash.com/photo-1455382054916-9c12746cfb43", "https://images.unsplash.com/photo-1474690455603-a369ec1293f9", "https://images.unsplash.com/photo-1496417263034-38ec4f0b665a"),
            hotelInformation = HotelDetails.HotelInformation(
                numberOfBedrooms = 2,
                numberOfBathrooms = 1,
                squareMeters = 80
            ),
            facilities = listOf(
                HotelFacility.SWIMMING_POOL,
                HotelFacility.WI_FI,
                HotelFacility.RESTAURANT,
                HotelFacility.PARKING
            ),
            location = HotelDetails.Location(
                longitude = "25.4317",
                latitude = "36.4166"
            ),
            reviews = listOf(
                HotelDetails.Review(
                    author = HotelDetails.Review.Author(
                        name = "John Doe",
                        avatarUrl = ""
                    ),
                    text = "Amazing stay! The views are incredible.",
                    rating = 5,
                    created = LocalDate.now()
                )
            )
        )

        BackgroundSurface{
            HotelDetailsScreenContent(
                state = HotelDetailsUiState.Success(
                    hotelDetails = hotelDetails,
                    isBookmarked = false
                ),
                onNavigationClick = {},
                onBookmarkClick = { _, _ -> },
                onGalleryClick = {},
                onReviewsClick = {},
                onBookClick = {}
            )
        }
    }
}
