package com.example.travelapp.ui.welcome.carousel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CarouselViewModel(
    private val appPreferencesRepository: AppPreferencesRepository
): ViewModel() {
    private var _uiState = MutableStateFlow(CarouselUiState())
    val uiState = _uiState.asStateFlow()

    fun handleNext() {
        if (uiState.value.slide == CarouselUiState.Slide.THIRD){
            finishOnboarding()
        }
    }

    fun handleSkip() {
        finishOnboarding()
    }

    private fun finishOnboarding() {
        viewModelScope.launch{
            appPreferencesRepository.updateShowOnboarding(false)
            _uiState.update {
                it.copy(isOnboardingDone = true)
            }
        }
    }
}