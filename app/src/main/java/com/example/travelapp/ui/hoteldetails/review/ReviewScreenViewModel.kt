package com.example.travelapp.ui.hoteldetails.review

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.domain.entities.HotelReviews
import com.example.travelapp.domain.valueobjects.RatingFilter
import com.example.travelapp.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReviewScreenViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val hotelRepository: HotelRepository
) : ViewModel() {
    private val hotelId: String = checkNotNull(savedStateHandle[ReviewNavigation.ARGUMENT])
    private val _state = MutableStateFlow(ReviewUiState())
    val state = _state.asStateFlow()

    init {
        collectHotelDetails()
    }

    fun UpdateRatingFilter(ratingFilter: RatingFilter) = _state.update { it.updateRatingFilter(ratingFilter) }

    private fun collectHotelDetails() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            val result = getHotelReviews(hotelId)
            _state.update { it.updateIsLoading(false) }
            when (result) {
                is Result.Error -> _state.update { it.updateIsError(true) }
                is Result.Success -> _state.update {
                    it.updateReviews(
                        reviews = result.data.reviews,
                        averageRating = result.data.averageRating,
                        numberOfReviews = result.data.numberOfReviews
                    )
                }
            }
        }
    }

    private suspend fun getHotelReviews(hotelId: String): Result<HotelReviews> {
        return try {
            val hotelDetails = hotelRepository.getHotelDetails(hotelId)
            val reviews = hotelDetails.reviews
            val averageRating = hotelDetails.hotel.rating
            val numberOfReviews = reviews.size
            Result.Success(
                HotelReviews(
                    numberOfReviews = numberOfReviews,
                    averageRating = averageRating,
                    reviews = reviews
                )
            )
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}