package com.example.travelapp.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme

@Composable
fun ImageHotelCard(
    imageUrl: String?,
    name: String,
    city: String,
    pricePerNight: String,
    rating: String,
    bookmarked: Boolean,
    onClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.size(width = 300.dp, height = 400.dp),
        shape = MaterialTheme.shapes.extraLarge,
        shadowElevation = 2.dp,
        onClick = onClick
    ) {
        AsyncImage(
            modifier = Modifier.fillMaxSize(),
            model = imageUrl,
            contentDescription = name,
            contentScale = ContentScale.Crop
        )
        Column {
            Chip(
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(32.dp),
                toggled = true,
                onClick = { },
                text = rating,
                leadingIconResId = R.drawable.ic_star,
                chipSize = ChipSizeValues.Small
            )
            Spacer(modifier = Modifier.weight(1f))
            ImageHotelCardDetails(
                modifier = Modifier.fillMaxWidth(),
                name = name,
                city = city,
                pricePerNight = pricePerNight,
                bookmarked = bookmarked,
                onBookmarkClick = onBookmarkClick
            )
        }
    }
}

@Composable
private fun ImageHotelCardDetails(
    name: String,
    city: String,
    pricePerNight: String,
    bookmarked: Boolean,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Replaced gradient with a single M3 surface container color (with slight transparency for overlay)
    val overlayColor = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.9f)

    Box(modifier = modifier.background(overlayColor)) {
        Column(modifier = Modifier.padding(horizontal = 32.dp, vertical = 24.dp)) {
            Text(
                text = name,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = city,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        modifier = Modifier.alignByBaseline(),
                        text = pricePerNight,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        modifier = Modifier.alignByBaseline(),
                        text = "/per night",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { onBookmarkClick() },
                    painter = painterResource(
                        if (bookmarked) R.drawable.ic_bookmark else R.drawable.ic_bookmark_border
                    ),
                    contentDescription = "",
                    tint = if (bookmarked) MaterialTheme.colorScheme.tertiaryFixed else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun ListHotelCard(
    imageUrl: String?,
    name: String,
    city: String,
    rating: String,
    reviews: String,
    pricePerNight: String,
    bookmarked: Boolean,
    onClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.height(IntrinsicSize.Min),
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 2.dp,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .size(100.dp)
                    .clip(MaterialTheme.shapes.medium),
                model = imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            ListHotelCardDetails(
                modifier = Modifier.weight(1f),
                name = name,
                city = city,
                rating = rating,
                reviews = reviews
            )
            Spacer(modifier = Modifier.width(8.dp))
            ListHotelCardPriceAndBookmark(
                modifier = Modifier.fillMaxHeight(),
                pricePerNight = pricePerNight,
                bookmarked = bookmarked,
                onBookmarkClick = onBookmarkClick
            )
        }
    }
}

@Composable
private fun ListHotelCardDetails(
    name: String,
    city: String,
    rating: String,
    reviews: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(vertical = 8.dp)) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = city,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom
        ) {
            HotelSimpleRating(rating = rating)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = reviews,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ListHotelCardPriceAndBookmark(
    pricePerNight: String,
    bookmarked: Boolean,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(vertical = 6.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = pricePerNight,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "/night",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        BookmarkIcon(bookmarked = bookmarked, onBookmarkClick = onBookmarkClick)
    }
}

@Composable
private fun HotelSimpleRating(
    rating: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier.size(12.dp),
            painter = painterResource(id = R.drawable.ic_star),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiary
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = rating,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun BookmarkIcon(
    bookmarked: Boolean,
    onBookmarkClick: () -> Unit
) {
    Icon(
        modifier = Modifier
            .requiredSize(24.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable { onBookmarkClick() },
        painter = painterResource(
            if (bookmarked) R.drawable.ic_bookmark else R.drawable.ic_bookmark_border
        ),
        contentDescription = "",
        tint = if (bookmarked) {
            MaterialTheme.colorScheme.tertiaryFixed
        } else  {
            MaterialTheme.colorScheme.onSurfaceVariant
        }
    )
}

@Composable
fun GridHotelCard(
    name: String,
    city: String,
    rating: String,
    pricePerNight: String,
    bookmarked: Boolean,
    imageUrl: String?,
    onClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 2.dp,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .width(IntrinsicSize.Min)
                .padding(16.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.16f)
                    .clip(MaterialTheme.shapes.medium),
                model = imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))
            GridHotelCardDetails(
                name = name,
                city = city,
                rating = rating,
                pricePerNight = pricePerNight,
                bookmarked = bookmarked,
                onBookmarkClick = onBookmarkClick
            )
        }
    }
}

@Composable
private fun GridHotelCardDetails(
    name: String,
    city: String,
    rating: String,
    pricePerNight: String,
    bookmarked: Boolean,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            minLines = 2,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom
        ) {
            HotelSimpleRating(rating = rating)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = city,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

        }
        Spacer(modifier = Modifier.height(8.dp))
        GridHotelCardPriceAndBookmark(
            pricePerNight = pricePerNight,
            bookmarked = bookmarked,
            onBookmarkClick = onBookmarkClick
        )
    }
}

@Composable
private fun GridHotelCardPriceAndBookmark(
    pricePerNight: String,
    bookmarked: Boolean,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                text = pricePerNight,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "/per night",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(modifier = Modifier.requiredWidth(8.dp))
        BookmarkIcon(bookmarked = bookmarked, onBookmarkClick = onBookmarkClick)
    }
}

@ThemePreviews
@Composable
private fun HotelCardsPreview() {
    TravelAppTheme {
        BackgroundSurface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(text = "Image Hotel Card", style = MaterialTheme.typography.titleLarge)
                ImageHotelCard(
                    imageUrl = "https://images.unsplash.com/photo-1455382054916-9c12746cfb43",
                    name = "Crystal Haven Inn",
                    city = "Springfield",
                    pricePerNight = "$99.0",
                    rating = "4.8",
                    bookmarked = false,
                    onClick = {},
                    onBookmarkClick = {}
                )

                Text(text = "List Hotel Card", style = MaterialTheme.typography.titleLarge)
                ListHotelCard(
                    imageUrl = "https://images.unsplash.com/photo-1474690455603-a369ec1293f9",
                    name = "Misty Peaks Lodge",
                    city = "Seattle",
                    rating = "4.5",
                    reviews = "(1.2k Reviews)",
                    pricePerNight = "$425.0",
                    bookmarked = true,
                    onClick = {},
                    onBookmarkClick = {}
                )

                Text(text = "Grid Hotel Card", style = MaterialTheme.typography.titleLarge)
                GridHotelCard(
                    imageUrl = "https://images.unsplash.com/photo-1496417263034-38ec4f0b665a",
                    name = "Serenity Sands Resort",
                    city = "Springfield",
                    rating = "4.9",
                    pricePerNight = "$347.0",
                    bookmarked = false,
                    onClick = {},
                    onBookmarkClick = {},
                    modifier = Modifier.width(200.dp)
                )
            }
        }
    }
}