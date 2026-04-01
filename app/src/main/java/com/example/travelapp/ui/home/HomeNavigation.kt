package com.example.travelapp.ui.home

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable

object HomeNavigation {
    const val ROUTE = "home"
}

fun NavGraphBuilder.homeRoute(
    onBookmarksClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onSearchClick: () -> Unit,
    onSeeAllBookedHotelsClick: () -> Unit,
    onHotelClick: (hotelId: String) -> Unit
) {
    composable(route = HomeNavigation.ROUTE) {
        HomeScreen(
            onBookmarksClick = onBookmarksClick,
            onNotificationsClick = onNotificationsClick,
            onSearchClick = onSearchClick,
            onSeeAllBookedHotelsClick = onSeeAllBookedHotelsClick,
            onPreviewHotelClick = onHotelClick
        )
    }
}

fun NavHostController.navigateToHomeRoute(navOptions: NavOptions? = null) {
    navigate(route = HomeNavigation.ROUTE, navOptions = navOptions)
}
