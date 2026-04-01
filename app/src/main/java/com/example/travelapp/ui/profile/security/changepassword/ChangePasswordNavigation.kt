package com.example.travelapp.ui.profile.security.changepassword

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable

private object ChangePasswordNavigation {
    const val ROUTE = "change_password"
}

fun NavGraphBuilder.changePasswordRoute(
    onNavigateUp: () -> Unit
) {
    composable(route = ChangePasswordNavigation.ROUTE) {
        ChangePasswordScreen(onNavigateUp = onNavigateUp)
    }
}

fun NavHostController.navigateToChangePasswordRoute() {
    navigate(route = ChangePasswordNavigation.ROUTE)
}