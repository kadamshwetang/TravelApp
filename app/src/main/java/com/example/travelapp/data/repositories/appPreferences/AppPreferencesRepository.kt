package com.example.travelapp.data.repositories.appPreferences

import com.example.travelapp.domain.valueobjects.AppPreferences
import kotlinx.coroutines.flow.Flow

interface AppPreferencesRepository {
    val appPreferences: Flow<AppPreferences>
    suspend fun updateShowOnboarding(show: Boolean)
    suspend fun updateRememberMe(remember: Boolean)
}