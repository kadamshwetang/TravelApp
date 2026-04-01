package com.example.travelapp.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.data.repositories.searchquey.SearchQueryRepository
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.domain.entities.SearchQuery
import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.domain.valueobjects.HotelFacility
import com.example.travelapp.domain.valueobjects.HotelSearchFilter
import com.example.travelapp.designsystem.components.HotelDisplayMode
import com.example.travelapp.utils.Result
import com.example.travelapp.utils.asResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchScreenViewModel @Inject constructor(
    private val searchQueryRepository: SearchQueryRepository,
    private val hotelRepository: HotelRepository
) : ViewModel() {
    private val _state = MutableStateFlow(SearchUiState())
    val state = _state.asStateFlow()

    private val searchInvocations = Channel<Unit>()

    init {
        collectSearchResults()
        collectCountries()
        collectRecentSearchQueries()

        searchInvocations.trySend(Unit)
    }

    private fun collectSearchResults() {
        viewModelScope.launch {
            state
                .map { value -> value.hotelCategory }
                .distinctUntilChanged()
                .combine(searchInvocations.receiveAsFlow()) { state, _ -> state }
                .collectLatest { _ ->
                    _state.update { it.updateIsSearching(true) }
                    searchHotels(
                        query = state.value.searchValue,
                        categories = state.value.hotelCategory.asSearchParam(),
                        filter = state.value.filter
                    ).collect { result ->
                        _state.update { it.updateIsSearching(false) }
                        when (result) {
                            is Result.Error -> _state.update { it.updateHotels(emptyList()) }
                            is Result.Success -> _state.update { it.updateHotels(result.data) }
                        }
                    }
                }
        }
    }



    fun BookmarkHotel(id: String, isBookmarked: Boolean) = handleBookmarkHotel(id, isBookmarked)
    fun ChangeDisplayMode(displayMode: HotelDisplayMode) = _state.update { it.updateDisplayMode(displayMode) }
    fun ChangeHotelCategory(category: HotelCategory?) = _state.update { it.updateHotelCategory(category) }
    fun DeleteRecentSearchQuery(id: String) = handleDeleteRecentSearchQuery(id)
    fun UpdateSearchBarFocus(isFocused: Boolean) = _state.update { it.updateIsSearchBarFocused(isFocused) }
    fun UpdateSearchValue(value: String) = _state.update { it.updateSearchValue(value) }
    fun ClickCountry(country: String) = _state.update { it.updateCountryFilter(country) }
    fun ClickFacility(facility: HotelFacility) = _state.update { it.updateFacilityFilter(facility) }
    fun ClickSort(sort: HotelSearchFilter.HotelSearchSort) = _state.update { it.updateSort(sort) }
    fun ApplyFilter() = handleApplyFilter()
    fun ResetFilter() = handleResetFilter()
    fun ResetUnappliedFilter() = _state.update { it.resetUnappliedFilter() }
    fun Search() = handleSearch()
    fun ChangePriceRange(range: HotelSearchFilter.PriceRange) = _state.update { it.updatePriceFilter(range) }


    private fun handleResetFilter() {
        _state.update { it.resetFilter() }
        searchInvocations.trySend(Unit)
    }

    private fun handleApplyFilter() {
        _state.update { it.applyFilter() }
        searchInvocations.trySend(Unit)
    }

    private fun handleBookmarkHotel(id: String, bookmarked: Boolean) {
        viewModelScope.launch {
            bookmarkHotel(hotelId = id, bookmark = !bookmarked)
        }
    }

    private fun handleDeleteRecentSearchQuery(id: String) {
        viewModelScope.launch {
            deleteSearchQuery(id)
        }
    }

    private fun handleSearch() {
        viewModelScope.launch {
            // remember the search query
            addSearchQuery(state.value.searchValue)
            searchInvocations.send(Unit)
        }
    }

    private fun collectCountries() {
        viewModelScope.launch {
            val result = getHotelCountries()
            when (result) {
                is Result.Error -> _state.update { it.updateCountries(emptyList()) }
                is Result.Success -> _state.update { it.updateCountries(result.data) }
            }
        }
    }


    private fun collectRecentSearchQueries() {
        viewModelScope.launch {
            getSearchQueries().collectLatest { result ->
                when (result) {
                    is Result.Error -> _state.update { it.updateSearchQueries(emptyList()) }
                    is Result.Success -> _state.update { it.updateSearchQueries(result.data) }
                }
            }
        }
    }

    private fun HotelCategory?.asSearchParam(): List<HotelCategory> {
        return if (this != null) {
            listOf(this)
        } else {
            HotelCategory.entries
        }
    }

    private suspend fun bookmarkHotel(hotelId: String, bookmark: Boolean): Result<Unit> {
        return try {
            if (bookmark) {
                hotelRepository.addBookmark(hotelId)
            } else {
                hotelRepository.deleteBookmark(hotelId)
            }
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

    private suspend fun getHotelCountries() : Result<List<String>> {
        return try {
            val countries = hotelRepository.getCountries()
            Result.Success(countries)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

    private suspend fun addSearchQuery(text: String): Result<Unit> {
        return try {
            searchQueryRepository.addSearchQuery(text)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

    private suspend fun deleteSearchQuery(id : String) : Result<Unit> {
        return try {
            searchQueryRepository.deleteSearchQuery(id)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

    private suspend fun getSearchQueries() : Flow<Result<List<SearchQuery>>> {
        return searchQueryRepository.getSearchQueries().asResult()
    }

    private suspend fun searchHotels(
        query: String,
        categories: List<HotelCategory>,
        filter: HotelSearchFilter
    ): Flow<Result<List<HotelSummary>>>{
        return try {
            val hotelsFlow = flowOf(
                hotelRepository.searchHotelsWithFilter(
                    query = query,
                    categories = categories,
                    filter = filter
                )
            )
            val bookmarkedHotelIdsFlow = hotelRepository.observeBookmarkedHotelIds()

            combine(hotelsFlow, bookmarkedHotelIdsFlow) { hotels, bookmarkedHotelIds ->
                val hotelSummaries = hotels.map { hotel ->
                    HotelSummary(hotel = hotel, isBookmarked = hotel.id in bookmarkedHotelIds)
                }
                Result.Success(hotelSummaries)
            }
        } catch (exception: Exception) {
            flowOf(Result.Error(exception))
        }
    }
}