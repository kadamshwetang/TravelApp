package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.searchquey.SearchQueryRepository
import com.example.travelapp.utils.Result
import javax.inject.Inject

interface DeleteSearchQueryUseCase {
    suspend operator fun invoke(id: String): Result<Unit>
}

class DeleteSearchQueryUseCaseImpl @Inject constructor(
    private val searchQueryRepository: SearchQueryRepository
) : DeleteSearchQueryUseCase {
    override suspend fun invoke(id: String): Result<Unit> {
        return try {
            searchQueryRepository.deleteSearchQuery(id)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}