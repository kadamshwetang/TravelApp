package com.example.travelapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.navOptions
import com.example.travelapp.ui.auth.authentication.AuthenticationNavigation
import com.example.travelapp.ui.auth.authentication.authenticationRoute
import com.example.travelapp.ui.auth.authentication.navigateToAuthenticationRoute
import com.example.travelapp.ui.auth.fillprofile.fillProfileRoute
import com.example.travelapp.ui.auth.fillprofile.navigateToFillProfileRoute
import com.example.travelapp.ui.auth.signup.navigateToSignUpRoute
import com.example.travelapp.ui.auth.signup.signUpRoute
import com.example.travelapp.ui.auth.singin.navigateToSignInRoute
import com.example.travelapp.ui.auth.singin.signInRoute
import com.example.travelapp.ui.booking.bookingRoute
import com.example.travelapp.ui.home.homeRoute
import com.example.travelapp.ui.home.mybookmark.myBookmarkRoute
import com.example.travelapp.ui.home.mybookmark.navigateToMyBookmarkRoute
import com.example.travelapp.ui.home.navigateToHomeRoute
import com.example.travelapp.ui.home.recentlybooked.navigateToRecentlyBookedRoute
import com.example.travelapp.ui.home.recentlybooked.recentlyBookedRoute
import com.example.travelapp.ui.hoteldetails.gallery.hotelGalleryRoute
import com.example.travelapp.ui.hoteldetails.gallery.navigateToHotelGallery
import com.example.travelapp.ui.hoteldetails.hotelDetailsRoute
import com.example.travelapp.ui.hoteldetails.navigateToHotelDetailsRoute
import com.example.travelapp.ui.hoteldetails.review.hotelReviewsRoute
import com.example.travelapp.ui.hoteldetails.review.navigateToHotelReviews
import com.example.travelapp.ui.profile.edit.editProfileRoute
import com.example.travelapp.ui.profile.edit.navigateToEditProfileRoute
import com.example.travelapp.ui.profile.profileRoute
import com.example.travelapp.ui.profile.security.changepassword.changePasswordRoute
import com.example.travelapp.ui.profile.security.changepassword.navigateToChangePasswordRoute
import com.example.travelapp.ui.profile.security.navigateToProfileSecurityRoute
import com.example.travelapp.ui.profile.security.profileSecurityRoute
import com.example.travelapp.ui.search.navigateToSearchRoute
import com.example.travelapp.ui.search.searchRoute
import com.example.travelapp.ui.welcome.welcomeRoute

@Composable
fun TravelAppNavHost(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination,
    ) {
        welcomeRoute(onNavigateFurther = navController::navigateToAuthenticationRoute)
        authenticationRoute(
            onSignIn = navController::navigateToSignInRoute,
            onSignUp = navController::navigateToSignUpRoute,
            onNavigateToFillProfile = {
                navController.navigateToFillProfileRoute(navOptions {
                    popUpTo(AuthenticationNavigation.ROUTE) {
                        inclusive = true
                    }
                })
            }
        )

        signInRoute(
            onNavigateClick = navController::navigateUp,
            onSignUp = {
                navController.navigateToSignUpRoute(navOptions = navOptions {
                    popUpTo(AuthenticationNavigation.ROUTE)
                })
            },
            onForgotPassword = {},
            onNavigateToHome = navController::navigateToHomeRoute
        )
        signUpRoute(
            onNavigateClick = navController::navigateUp,
            onFillProfile = navController::navigateToFillProfileRoute,
            onSignIn = {
                navController.navigateToSignInRoute(navOptions = navOptions {
                    popUpTo(AuthenticationNavigation.ROUTE)
                })
            }
        )
        fillProfileRoute(
            onNavigateClick = navController::navigateUp
        )

        homeRoute(
            onBookmarksClick = navController::navigateToMyBookmarkRoute,
            onNotificationsClick = {},
            onSearchClick = {
                navController.navigateToSearchRoute(
                    navOptions = TopLevelDestinationNavigationAction.navOptions(navController)
                )
            },
            onSeeAllBookedHotelsClick = navController::navigateToRecentlyBookedRoute,
            onHotelClick = navController::navigateToHotelDetailsRoute
        )
        recentlyBookedRoute(
            onNavigateClick = navController::navigateUp,
            onHotelClick = navController::navigateToHotelDetailsRoute
        )
        myBookmarkRoute(
            onNavigateClick = navController::navigateUp,
            onHotelClick = navController::navigateToHotelDetailsRoute
        )

        searchRoute(onHotelClick = navController::navigateToHotelDetailsRoute)
        bookingRoute()

        profileRoute(
            onEditProfileClick = navController::navigateToEditProfileRoute,
            onSecurityClick = navController::navigateToProfileSecurityRoute
        )
        editProfileRoute(onNavigateClick = navController::navigateUp)
        profileSecurityRoute(
            onNavigateClick = navController::navigateUp,
            onChangePasswordClick = navController::navigateToChangePasswordRoute
        )
        changePasswordRoute(onNavigateUp = navController::navigateUp)


        hotelDetailsRoute(
            onNavigationClick = navController::navigateUp,
            onGalleryClick = navController::navigateToHotelGallery,
            onMapClick = {},
            onReviewsClick = navController::navigateToHotelReviews
        )

        hotelReviewsRoute(onNavigationClick = navController::navigateUp)
        hotelGalleryRoute(onNavigationClick = navController::navigateUp)
    }
}