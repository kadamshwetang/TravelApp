package com.example.travelapp.ui.auth.fillprofile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable

object SignUpFillProfileNavigation {
    const val ROUTE = "fill_profile"
}

fun NavGraphBuilder.fillProfileRoute(
    onNavigateClick: () -> Unit
) {
    composable(route = SignUpFillProfileNavigation.ROUTE) {
        FillProfileScreen(
            onNavigateClick = onNavigateClick
        )
    }
}

fun NavHostController.navigateToFillProfileRoute(navOptions: NavOptions? = null) {
    navigate(route = SignUpFillProfileNavigation.ROUTE, navOptions = navOptions)
}