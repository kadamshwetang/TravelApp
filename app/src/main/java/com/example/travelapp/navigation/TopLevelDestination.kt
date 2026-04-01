package com.example.travelapp.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.navOptions
import com.example.travelapp.R
import com.example.travelapp.ui.booking.navigateToBookingRoute
import com.example.travelapp.ui.home.HomeNavigation
import com.example.travelapp.ui.home.navigateToHomeRoute
import com.example.travelapp.ui.profile.navigateToProfileRoute
import com.example.travelapp.ui.search.navigateToSearchRoute

enum class TopLevelDestination(
    @StringRes val labelResId: Int,
    @DrawableRes val selectedIconResId: Int,
    @DrawableRes val unselectedIconResId: Int
) {
    HOME(
        labelResId = R.string.home,
        selectedIconResId = R.drawable.ic_home,
        unselectedIconResId = R.drawable.ic_home_border,
    ),
    SEARCH(
        labelResId = R.string.search,
        selectedIconResId = R.drawable.ic_search,
        unselectedIconResId = R.drawable.ic_search_border
    ),
    BOOKING(
        labelResId = R.string.booking,
        selectedIconResId = R.drawable.ic_document,
        unselectedIconResId = R.drawable.ic_document_border
    ),
    PROFILE(
        labelResId = R.string.profile,
        selectedIconResId = R.drawable.ic_profile,
        unselectedIconResId = R.drawable.ic_profile_border
    )
}

class TopLevelDestinationNavigationAction(val navController: NavHostController) {
    fun navigate(destination: TopLevelDestination) {
        val options = navOptions(navController)
        when (destination) {
            TopLevelDestination.HOME -> navController.navigateToHomeRoute(options)
            TopLevelDestination.SEARCH -> navController.navigateToSearchRoute(options)
            TopLevelDestination.BOOKING -> navController.navigateToBookingRoute(options)
            TopLevelDestination.PROFILE -> navController.navigateToProfileRoute(options)
        }
    }

    companion object {
        fun navOptions(navController: NavHostController) = navOptions {

            popUpTo(HomeNavigation.ROUTE) {
                saveState = true
            }

            launchSingleTop = true

            restoreState = true
        }
    }
}

@Composable
fun rememberTopLevelDestinationNavigationAction(navController: NavHostController): TopLevelDestinationNavigationAction {
    return remember(navController) {
        TopLevelDestinationNavigationAction(navController)
    }
}

fun NavDestination?.isTopLevelDestinationInHierarchy(destination: TopLevelDestination): Boolean {
    return this?.hierarchy?.any {
        it.route?.contains(destination.name, ignoreCase = true) ?: false
    } ?: false
}