package com.example.travelapp.ui.hoteldetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.domain.entities.HotelDetailsSummary
import com.example.travelapp.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HotelDetailsScreenViewModel @Inject constructor (
    savedStateHandle: SavedStateHandle,
    private val hotelRepository: HotelRepository
) : ViewModel() {
    private val hotelId: String = checkNotNull(savedStateHandle[HotelDetailsNavigation.ARGUMENT])
    private val _state = MutableStateFlow<HotelDetailsUiState>(HotelDetailsUiState.Loading)
    val state = _state.asStateFlow()

    init {
        collectHotelDetails()
    }

    fun ClickBookmark(hotelId: String, isBookmarked: Boolean) = handleClickBookmark(
        hotelId,
        isBookmarked
    )

    fun BookHotel(hotelId: String) = handleBookHotel(hotelId)

    private fun handleBookHotel(hotelId: String) {
        viewModelScope.launch {
            val result = bookHotel(hotelId)
            when (result) {
                is Result.Error -> TODO()
                is Result.Success -> _state.update { value ->
                    (value as HotelDetailsUiState.Success).updateIsHotelBooked(true)
                }
            }
        }
    }

    private fun handleClickBookmark(hotelId: String, bookmarked: Boolean) {
        viewModelScope.launch {
            bookmarkHotel(hotelId = hotelId, bookmark = !bookmarked)
        }
    }

    private fun collectHotelDetails() {
        viewModelScope.launch {
            getHotelDetails(hotelId)
                .collect { result ->
                    when (result) {
                        is Result.Error -> _state.value = HotelDetailsUiState.Error
                        is Result.Success -> _state.value = HotelDetailsUiState.Success(
                            hotelDetails = result.data.details,
                            isBookmarked = result.data.isBookmarked
                        )
                    }
                }
        }
    }

    private suspend fun getHotelDetails(id: String): Flow<Result<HotelDetailsSummary>> {
        return try {
            val bookmarkedFlow = hotelRepository.observeBookmarkedHotelIds()
            val hotelDetailsFlow = flowOf(hotelRepository.getHotelDetails(id))

            combine(hotelDetailsFlow, bookmarkedFlow) { details, bookmarkedHotelIds ->
                val hotelDetailsSummary = HotelDetailsSummary(
                    details = details,
                    isBookmarked = details.hotel.id in bookmarkedHotelIds
                )
                Result.Success(hotelDetailsSummary)
            }
        } catch (exception: Exception) {
            flowOf(Result.Error(exception))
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

    private suspend fun bookHotel(hotelId: String): Result<Unit> {
        return try {
            hotelRepository.addToBooked(hotelId)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}