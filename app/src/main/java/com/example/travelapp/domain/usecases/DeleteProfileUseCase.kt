package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.utils.Result
import com.google.firebase.auth.FirebaseAuthRecentLoginRequiredException
import javax.inject.Inject

interface DeleteProfileUseCase {
    suspend operator fun invoke(): Result<DeleteProfileResult>
}

sealed interface DeleteProfileResult {
    object Success : DeleteProfileResult
    object RecentLoginRequired : DeleteProfileResult
}

class DeleteProfileUseCaseImpl @Inject constructor(
    private val userRepository: UserRepository
) : DeleteProfileUseCase {
    override suspend fun invoke(): Result<DeleteProfileResult> {
        return try {
            userRepository.deleteProfile()
            Result.Success(DeleteProfileResult.Success)
        } catch (exception: FirebaseAuthRecentLoginRequiredException) {
            Result.Success(DeleteProfileResult.RecentLoginRequired)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}