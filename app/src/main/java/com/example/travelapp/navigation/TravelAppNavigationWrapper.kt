package com.example.travelapp.navigation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.travelapp.ui.booking.BookingNavigation
import com.example.travelapp.designsystem.components.BottomNavigation
import com.example.travelapp.ui.home.HomeNavigation
import com.example.travelapp.ui.profile.ProfileNavigation
import com.example.travelapp.ui.search.SearchNavigation

@Composable
fun TravelAppNavigationWrapper(
    startDestination: String,
    modifier: Modifier = Modifier
) {

    val navController = rememberNavController()
    val destinationAction = rememberTopLevelDestinationNavigationAction(navController)
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination

    Scaffold(
        modifier = modifier,
        containerColor = lerp(MaterialTheme.colorScheme.surfaceDim, MaterialTheme.colorScheme.background, 0.5f),
        topBar = {},
        bottomBar = {
            if (currentDestination.isBottomBarVisible()) {
                BottomNavigation(
                    destinations = TopLevelDestination.entries,
                    onNavigateToDestination = destinationAction::navigate,
                    currentDestination = currentDestination
                )
            }
        },
        content = { scaffoldPadding ->
            TravelAppNavHost(
                modifier = Modifier.padding(bottom = scaffoldPadding.calculateBottomPadding()),
                navController = navController,
                startDestination = startDestination
            )
        }
    )
}


private fun NavDestination?.isBottomBarVisible(): Boolean {
    return this?.route in listOf(
        HomeNavigation.ROUTE,
        SearchNavigation.ROUTE,
        BookingNavigation.ROUTE,
        ProfileNavigation.ROUTE
    )
}