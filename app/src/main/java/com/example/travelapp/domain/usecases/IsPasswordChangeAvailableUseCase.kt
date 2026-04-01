package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.utils.Result
import javax.inject.Inject

interface IsPasswordChangeAvailableUseCase {
    suspend operator fun invoke(): Result<Boolean>
}

class IsPasswordChangeAvailableUseCaseImpl @Inject constructor(
    private val userRepository: UserRepository
) : IsPasswordChangeAvailableUseCase {
    override suspend fun invoke(): Result<Boolean> {
        return try {
            // val email = userRepository.currentUser!!.email!!
            // val signInMethods = userRepository.getSignInMethodsForEmail(email) Todo: Implement check for signing Method
            val passwordChangeAvailable = true//signInMethods.contains(EmailAuthProvider.EMAIL_PASSWORD_SIGN_IN_METHOD)
            Result.Success(passwordChangeAvailable)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

}