package com.example.travelapp.domain.usecases

import com.example.travelapp.domain.entities.User
import com.example.travelapp.data.repositories.user.UserRepository
import javax.inject.Inject
import com.example.travelapp.utils.Result

interface GetUserUseCase {
    suspend operator fun invoke(): Result<User>
}

class GetUserUseCaseImpl @Inject constructor(
    private val userRepository: UserRepository
) : GetUserUseCase {
    override suspend fun invoke(): Result<User> {
        return try {
            Result.Success(userRepository.getUser())
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}