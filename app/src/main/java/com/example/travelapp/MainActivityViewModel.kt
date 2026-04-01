package com.example.travelapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.ui.auth.fillprofile.FillProfileScreenViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val appPreferencesRepository: AppPreferencesRepository
): ViewModel() {
    private val _state = MutableStateFlow(MainActivityUiState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            signOutIfNotRemembered()
            collectAppPreferences()
        }
    }

    private suspend fun signOutIfNotRemembered(){
        val rememberMe = appPreferencesRepository.appPreferences.map { it.rememberMe }.first()
        if (!rememberMe) userRepository.signOut()
    }

    private suspend fun collectAppPreferences(){
        appPreferencesRepository.appPreferences
            .collect { appPreferences ->
                _state.update { oldState ->
                    oldState.copy(
                        isLoading = false,
                        showOnboarding = appPreferences.showOnboarding
                    )
                }
            }
    }

    fun handleIntent(intent: MainActivityIntent) = when (intent) {
        is MainActivityIntent.AuthStateChange -> handleAuthStateChange(intent.isUserLoggedIn)
    }

    fun handleAuthStateChange(isLoggedIn: Boolean){
        _state.update { oldState ->
            oldState.copy(
                isLoggedIn = isLoggedIn, // This was missing!
                isLoading = false        // This hides the splash screen
            )
        }
    }

}