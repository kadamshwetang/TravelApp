package com.example.travelapp.ui.home.mybookmark

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.designsystem.components.HotelDisplayMode
import com.example.travelapp.utils.Result
import com.example.travelapp.utils.asResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyBookmarkViewModel @Inject constructor(
    private val hotelRepository: HotelRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(MyBookmarkUiState())
    val state = _state.asStateFlow()

    init {
        collectBookmarkedHotels()
    }

    fun DeleteBookmark(hotelId: String) = handleDeleteBookmark(hotelId)
    fun ChangeViewMode(hotelDisplayMode: HotelDisplayMode) = _state.update { it.updateDisplayMode(hotelDisplayMode) }
    fun OpenBottomSheet(hotelId: String) = _state.update { it.updateHotelIdToDelete(hotelId) }
    fun HideBottomSheet() =  _state.update { it.updateHotelIdToDelete(null) }


    private fun collectBookmarkedHotels() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            getBookmarkedHotels()
                .collect { result ->
                    _state.update { it.updateIsLoading(false) }
                    when (result) {
                        is Result.Error -> _state.update { it.updateHotels(emptyList()) }
                        is Result.Success -> _state.update { it.updateHotels(result.data) }
                    }
                }
        }
    }

    private fun handleDeleteBookmark(hotelId: String) {
        viewModelScope.launch {
            _state.update { it.updateHotelIdToDelete(null) }
            _state.update { it.updateIsDeleting(true) }

            bookmarkHotel(hotelId = hotelId, bookmark = false)

            _state.update { it.updateIsDeleting(false) }
        }
    }

    suspend fun getBookmarkedHotels(): Flow<Result<List<HotelSummary>>>{
        return hotelRepository
            .observeBookmarkedHotelIds()
            .map { hotelIds -> hotelRepository.getHotelsByIds(hotelIds) }
            .map { hotels ->
                hotels.map { hotel -> HotelSummary(hotel = hotel, isBookmarked = true) }
            }
            .asResult()
    }

    suspend fun bookmarkHotel(hotelId: String, bookmark: Boolean): Result<Unit> {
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