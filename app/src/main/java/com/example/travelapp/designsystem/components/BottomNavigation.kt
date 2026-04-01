package com.example.travelapp.designsystem.components

import android.content.res.Configuration
import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.navigation.TopLevelDestination
import com.example.travelapp.navigation.isTopLevelDestinationInHierarchy

@Composable
fun BottomNavigation(
    destinations: List<TopLevelDestination>,
    onNavigateToDestination: (TopLevelDestination) -> Unit,
    currentDestination: NavDestination?,
    modifier: Modifier = Modifier
) {
    val background = MaterialTheme.colorScheme.surfaceContainer

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(background)
            .padding(horizontal = 32.dp)
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        destinations.forEachIndexed { index, destination ->
            val selected = currentDestination.isTopLevelDestinationInHierarchy(destination)
            NavigationItem(
                modifier = Modifier.weight(1f),
                selected = selected,
                onClick = { onNavigateToDestination(destination) },
                label = stringResource(destination.labelResId),
                selectedIconResId = destination.selectedIconResId,
                unselectedIconResId = destination.unselectedIconResId
            )
        }
    }
}

@Composable
private fun NavigationItem(
    label: String,
    @DrawableRes selectedIconResId: Int,
    @DrawableRes unselectedIconResId: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.onSecondaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = tween(durationMillis = 300),
        label = "contentColorAnimation"
    )

    val indicatorColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            Color.Transparent
        },
        animationSpec = tween(durationMillis = 300),
        label = "indicatorColorAnimation"
    )

    val pillPadding by animateDpAsState(
        targetValue = if (selected) 16.dp else 0.dp,
        animationSpec = tween(durationMillis = 300),
        label = "pillPaddingAnimation"
    )

    Column(
        modifier = modifier
            .clickableWithoutIndication(onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = indicatorColor,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(horizontal = pillPadding, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier.size(24.dp),
                painter = painterResource(if (selected) selectedIconResId else unselectedIconResId),
                contentDescription = label,
                tint = contentColor
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = contentColor
        )
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
private fun BottomNavigationPreview() {
    TravelAppTheme {

        var currentTab by remember { mutableStateOf(TopLevelDestination.entries.first()) }

        val mockDestination = remember(currentTab) {
            NavDestination(navigatorName = "").apply {
                route = currentTab.name
            }
        }

        BottomNavigation(
            destinations = TopLevelDestination.entries,
            onNavigateToDestination = {clickedDestination ->
                currentTab = clickedDestination
            },
            currentDestination = mockDestination
        )
    }
}