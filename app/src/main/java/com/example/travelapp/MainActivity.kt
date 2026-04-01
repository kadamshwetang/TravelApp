package com.example.travelapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.travelapp.designsystem.components.BackgroundSurface
import com.example.travelapp.navigation.TravelAppNavigationWrapper
import com.example.travelapp.ui.auth.authentication.AuthenticationNavigation
import com.example.travelapp.ui.home.HomeNavigation
import com.example.travelapp.designsystem.theme.TravelAppTheme
import com.example.travelapp.ui.welcome.WelcomeNavigation
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainActivityViewModel by viewModels()

    private val authStateListener = FirebaseAuth.AuthStateListener { auth ->
        val isLoggedIn = auth.currentUser != null
        viewModel.handleIntent(MainActivityIntent.AuthStateChange(isLoggedIn))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)

        Firebase.auth.addAuthStateListener(authStateListener)

        enableEdgeToEdge()

        var state: MainActivityUiState by mutableStateOf(MainActivityUiState())

        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.state.collect {
                    state = it
                }
            }
        }

        splashScreen.setKeepOnScreenCondition { state.isLoading }

        setContent {
            val state by viewModel.state.collectAsStateWithLifecycle()

            TravelAppTheme {

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BackgroundSurface{
                        TravelAppNavigationWrapper(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding),
                            startDestination = state.startDestination()
                        )
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        Firebase.auth.removeAuthStateListener(authStateListener)
        super.onDestroy()
    }

    private fun MainActivityUiState.startDestination(): String = if (showOnboarding) {
        WelcomeNavigation.ROUTE
    } else if (isLoggedIn) {
       HomeNavigation.ROUTE
    } else {
        AuthenticationNavigation.ROUTE
    }
}