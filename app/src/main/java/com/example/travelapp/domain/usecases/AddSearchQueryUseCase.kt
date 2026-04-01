package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.searchquey.SearchQueryRepository
import javax.inject.Inject
import com.example.travelapp.utils.Result
interface AddSearchQueryUseCase {
    suspend operator fun invoke(text: String): Result<Unit>
}

class AddSearchQueryUseCaseImpl @Inject constructor(
    private val searchQueryRepository: SearchQueryRepository
) : AddSearchQueryUseCase {
    override suspend fun invoke(text: String): Result<Unit> {
        return try {
            searchQueryRepository.addSearchQuery(text)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}