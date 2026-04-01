package com.example.travelapp.designsystem.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.travelapp.R
import com.example.travelapp.designsystem.theme.TravelAppTheme


@Composable
fun TopDestinationNavbar(
    modifier: Modifier = Modifier,
    title: String = "Top Navbar",
    actions: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        LogoIcon()
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.weight(1f))
        Row(
            horizontalArrangement = Arrangement.End
        ) {
            actions()
        }
    }
}

@Composable
fun Navbar(
    modifier: Modifier = Modifier,
    title: String = "Navbar",
    onNavigateClick: () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = modifier
            .background(color = Color.Transparent),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onNavigateClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = "Back arrow",
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.weight(1f))
        Row(
            horizontalArrangement = Arrangement.End
        ) {
            actions()
        }
    }
}

@Composable
fun NavbarAction(
    modifier: Modifier = Modifier,
    @DrawableRes iconResId: Int = R.drawable.ic_hotel,
    onClick: () -> Unit = {},
    contentDescription: String = "Navbar Action",
    tint: Color = MaterialTheme.colorScheme.onSurface
) {
    IconButton(
        modifier = modifier,
        onClick = onClick
    ) {
        Icon(
            painter = painterResource(iconResId),
            contentDescription = contentDescription,
            tint = tint
        )
    }
}

@ThemePreviews
@Composable
private fun NavbarPreviews() {
    TravelAppTheme {
        BackgroundSurface {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(32.dp) // Generous spacing to separate the navbars
            ) {
                // 1. TopDestinationNavbar (Default / No Actions)
                TopDestinationNavbar(
                    modifier = Modifier.fillMaxWidth(),
                    title = "Discover"
                )

                // 2. TopDestinationNavbar (With Actions)
                TopDestinationNavbar(
                    modifier = Modifier.fillMaxWidth(),
                    title = "Saved Destinations"
                ) {
                    NavbarAction(
                        iconResId = R.drawable.ic_hotel,
                        contentDescription = "Filter Hotels",
                        onClick = {}
                    )
                }

                // 3. Standard Navbar (With Back Arrow and Action)
                Navbar(
                    modifier = Modifier.fillMaxWidth(),
                    title = "Hotel Details",
                    onNavigateClick = {}
                ) {
                    // You can add multiple actions here if needed
                    NavbarAction(
                        iconResId = R.drawable.ic_star, // Assuming you have an ic_star or similar
                        contentDescription = "Favorite",
                        onClick = {}
                    )
                }
            }
        }
    }
}