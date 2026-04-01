package com.example.travelapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.domain.entities.User
import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.utils.Result
import com.example.travelapp.utils.asResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val hotelRepository: HotelRepository
) : ViewModel() {
    private val _state = MutableStateFlow(HomeUiState())
    val state = _state.asStateFlow()

    init {
        collectUserName()
        collectRecentlyBookedHotels()
        collectHotelsByCategory()
    }


    fun changeHotelCategory(category: HotelCategory) = _state.update { it.updateHotelCategory(category) }

    fun handleBookmarkHotel(hotelId: String, bookmarked: Boolean) {
        viewModelScope.launch {
            bookmarkHotel(
                hotelId = hotelId,
                bookmark = !bookmarked
            )
        }
    }

    private fun handleChangeHotelCategory(category: HotelCategory) {
        _state.update { it.updateHotelCategory(category) }

    }


    private fun collectHotelsByCategory() {
        viewModelScope.launch {
            state
                .map { it.hotelCategory }
                .distinctUntilChanged()
                .collectLatest { hotelCategory ->
                    _state.update { it.updateIsHotelByCategoryLoading(true) }
                    getHotelsByCategory(hotelCategory)
                        .collectLatest { result ->
                            _state.update { it.updateIsHotelByCategoryLoading(false) }

                            when (result) {
                                is Result.Success -> _state.update { it.updateHotels(result.data) }
                                is Result.Error -> {
                                    result.exception?.printStackTrace()
                                    _state.update { it.updateRecentlyBookedHotels(emptyList()) }
                                }
                            }
                        }
                }
        }
    }

    private fun collectUserName() {
        viewModelScope.launch {
            observeUser()
                .filter { it is Result.Success }
                .map { result ->
                    result as Result.Success
                    result.data.fullName
                }
                .collect { name ->
                    _state.update { it.updateUserName(name) }
                }
        }
    }

    private fun collectRecentlyBookedHotels() {
        viewModelScope.launch {
            getRecentlyBookedHotels(limited = true)
                .collectLatest { result ->
                    when (result) {
                        is Result.Success -> _state.update { it.updateRecentlyBookedHotels(result.data) }
                        is Result.Error -> {
                            result.exception?.printStackTrace()
                            _state.update { it.updateRecentlyBookedHotels(emptyList()) }
                        }
                    }
                }
        }
    }

    private suspend fun observeUser(): Flow<Result<User>> {
        return userRepository.observeUser().asResult()
    }
    private suspend fun getHotelsByCategory(category: HotelCategory): Flow<Result<List<HotelSummary>>>{
        return try {
            val bookmarkedFlow = hotelRepository.observeBookmarkedHotelIds()
            val hotelsFlow = flowOf(hotelRepository.getHotelsByCategories(listOf(category), 5))

            combine(hotelsFlow, bookmarkedFlow) { hotels, bookmarkedHotelIds ->
                val hotelSummaries = hotels.map { hotel ->
                    HotelSummary(
                        hotel = hotel,
                        isBookmarked = hotel.id in bookmarkedHotelIds
                    )
                }

                Result.Success(hotelSummaries)
            }
        } catch (exception: Exception) {
            flowOf(Result.Error(exception))
        }
    }
    suspend fun getRecentlyBookedHotels(limited: Boolean):
            Flow<Result<List<HotelSummary>>> {
        return try {
            val bookedHotelIds = listOf(
                "b4376320-a671-4752-9cf1-35be0a7b6a48",
                "fa8982e3-5c62-4df0-95ad-cc465919937a",
                "f3fb59fb-6940-4390-8e77-505757bfcbca",
                "eee4a28b-28c7-47d3-a62e-6e9c2b1f66e8",
                "560bca39-f9b9-468c-a7dc-5e63ad6dee9b",
                "36cdb039-62e9-41bd-bd08-9130198c3c3d",
                "4795b64c-35fd-44b2-913b-af15422fbb4f",
            )

            var hotels = hotelRepository.getHotelsByIds(bookedHotelIds)
            if (limited) hotels = hotels.take(5)

            val bookmarksFlow = hotelRepository.observeBookmarkedHotelIds()
            combine(bookmarksFlow, flowOf(hotels)) { bookmarks, _ ->
                val hotelSummaries = hotels.map { hotel ->
                    HotelSummary(
                        hotel = hotel,
                        isBookmarked = hotel.id in bookmarks
                    )
                }
                Result.Success(hotelSummaries)
            }
        } catch (exception: Exception) {
            flowOf(Result.Error(exception))
        }
    }

    private suspend fun bookmarkHotel(
        hotelId: String, bookmark: Boolean
    ): Result<Unit> {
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
}