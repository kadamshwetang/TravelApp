package com.example.travelapp.domain.usecases

import android.net.Uri
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.utils.asResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.travelapp.utils.Result

interface GetUserPhotoUseCase {
    operator fun invoke(): Flow<Result<Uri?>>
}

class GetUserPhotoUseCaseImpl @Inject constructor(
    private val userRepository: UserRepository
) : GetUserPhotoUseCase {
    override fun invoke(): Flow<Result<Uri?>> {
        return userRepository.observeUserPhoto().asResult()
    }
}