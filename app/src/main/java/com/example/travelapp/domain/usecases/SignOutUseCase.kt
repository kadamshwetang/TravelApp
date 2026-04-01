package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.user.UserRepository
import javax.inject.Inject

interface SignOutUseCase {
    suspend operator fun invoke()
}

class SignOutUseCaseImpl @Inject constructor(
    private val userRepository: UserRepository
) : SignOutUseCase {
    override suspend fun invoke() {
        try {
            userRepository.signOut()
        } catch (exception: Exception) {
            exception.printStackTrace()
        }
    }
}