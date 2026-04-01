package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import com.example.travelapp.utils.Result
import javax.inject.Inject

interface UpdateRememberMeUseCase {
    suspend operator fun invoke(rememberMe: Boolean): Result<Unit>
}

class UpdateRememberMeUseCaseImpl @Inject constructor(
    private val appPreferencesRepository: AppPreferencesRepository
) : UpdateRememberMeUseCase {
    override suspend fun invoke(rememberMe: Boolean): Result<Unit> {
        return try {
            appPreferencesRepository.updateRememberMe(rememberMe)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}