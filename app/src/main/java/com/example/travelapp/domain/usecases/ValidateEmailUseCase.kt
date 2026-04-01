package com.example.travelapp.domain.usecases

import com.example.travelapp.utils.isValidEmail
import javax.inject.Inject

interface ValidateEmailUseCase {
    operator fun invoke(email: String): Boolean
}

class ValidateEmailUseCaseImpl @Inject constructor() : ValidateEmailUseCase {
    override operator fun invoke(email: String): Boolean {
        return isValidEmail(email)
    }
}
