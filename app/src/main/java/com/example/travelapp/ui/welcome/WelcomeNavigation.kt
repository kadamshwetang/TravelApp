package com.example.travelapp.ui.welcome

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

object WelcomeNavigation {
    const val ROUTE = "welcome"
}

fun NavGraphBuilder.welcomeRoute(
    onNavigateFurther: () -> Unit
){
    composable(
        route = WelcomeNavigation.ROUTE
    ){
        WelcomeScreen(onNavigateFurther)
    }
}