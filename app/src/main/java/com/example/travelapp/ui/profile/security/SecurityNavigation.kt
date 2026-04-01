package com.example.travelapp.ui.profile.security

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable

private object SecurityNavigation {
    const val ROUTE = "security"
}

fun NavGraphBuilder.profileSecurityRoute(
    onNavigateClick: () -> Unit,
    onChangePasswordClick: () -> Unit
) {
    composable(route = SecurityNavigation.ROUTE) {
        SecurityScreen(
            onNavigateClick = onNavigateClick,
            onChangePasswordClick = onChangePasswordClick
        )
    }
}

fun NavHostController.navigateToProfileSecurityRoute() {
    navigate(route = SecurityNavigation.ROUTE)
}