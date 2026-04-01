package com.example.travelapp.domain.usecases

import com.example.travelapp.domain.entities.SearchQuery
import com.example.travelapp.data.repositories.searchquey.SearchQueryRepository
import com.example.travelapp.utils.asResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.travelapp.utils.Result

interface GetSearchQueriesUseCase {
    operator fun invoke(): Flow<Result<List<SearchQuery>>>
}

class GetSearchQueriesUseCaseImpl @Inject constructor(
    private val searchQueryRepository: SearchQueryRepository
) : GetSearchQueriesUseCase {
    override fun invoke(): Flow<Result<List<SearchQuery>>> {
        return searchQueryRepository.getSearchQueries().asResult()
    }
}