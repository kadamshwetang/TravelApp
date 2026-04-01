package com.example.travelapp.domain.usecases

import com.example.travelapp.domain.entities.User
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.utils.asResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.travelapp.utils.Result

interface ObserveUserUseCase {
    operator fun invoke(): Flow<Result<User>>
}

class ObserveUserUseCaseImpl @Inject constructor(
    private val userRepository: UserRepository
) : ObserveUserUseCase {
    override fun invoke(): Flow<Result<User>> {
        return userRepository.observeUser().asResult()
    }
}