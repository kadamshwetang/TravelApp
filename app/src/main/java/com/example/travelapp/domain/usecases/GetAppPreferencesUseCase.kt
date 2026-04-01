package com.example.travelapp.domain.usecases

import com.example.travelapp.domain.valueobjects.AppPreferences
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetAppPreferencesUseCase {
    operator fun invoke(): Flow<AppPreferences>
}

class GetAppPreferencesUseCaseImpl @Inject constructor(
    private val appPreferencesRepository: AppPreferencesRepository
) : GetAppPreferencesUseCase {
    override fun invoke(): Flow<AppPreferences> {
        return appPreferencesRepository.appPreferences
    }
}