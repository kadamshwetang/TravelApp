package com.example.travelapp.domain.usecases

//interface UpdateThemePreferenceUseCase {
//    suspend operator fun invoke(theme: Theme): Result<Unit>
//}
//
//class UpdateThemePreferenceUseCaseImpl @Inject constructor(
//    private val appPreferencesRepository: AppPreferencesRepository
//) : UpdateThemePreferenceUseCase {
//    override suspend fun invoke(theme: Theme): Result<Unit> {
//        return try {
//            appPreferencesRepository.updateThemePreference(theme)
//            Result.Success(Unit)
//        } catch (e: Throwable) {
//            Result.Error(e)
//        }
//    }
//}