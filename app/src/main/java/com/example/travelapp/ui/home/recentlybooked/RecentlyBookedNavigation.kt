package com.example.travelapp.ui.home.recentlybooked

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable

private object RecentlyBookedNavigation {
    const val ROUTE = "recently_booked"
}

fun NavGraphBuilder.recentlyBookedRoute(
    onNavigateClick: () -> Unit,
    onHotelClick: (hotelId: String) -> Unit
) {
    composable(route = RecentlyBookedNavigation.ROUTE) {
        RecentlyBookedScreen(
            onNavigateClick = onNavigateClick,
            onHotelClick = onHotelClick
        )
    }
}

fun NavHostController.navigateToRecentlyBookedRoute() {
    navigate(route = RecentlyBookedNavigation.ROUTE)
}