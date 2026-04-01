package com.example.travelapp.domain.entities

import com.example.travelapp.R
import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.domain.valueobjects.HotelFacility

data class Hotel(
    val id: String,
    val imageUrl: String?,
    val name: String,
    val country: String,
    val city: String,
    val rating: Double,
    val numberOfReviews: Int,
    val price: Double
)



fun HotelFacility.asStringRes() = when (this) {
    HotelFacility.SWIMMING_POOL -> R.string.swimming_pool
    HotelFacility.WI_FI -> R.string.wifi
    HotelFacility.RESTAURANT -> R.string.restaurant
    HotelFacility.PARKING -> R.string.parking
    HotelFacility.MEETING_ROOM -> R.string.meeting_room
    HotelFacility.ELEVATOR -> R.string.elevator
    HotelFacility.FITNESS_CENTER -> R.string.fitness_center
    HotelFacility.DAY_AND_NIGHT_OPEN -> R.string._24_hours_open
}

fun HotelFacility.asDrawableRes() = when (this) {
    HotelFacility.SWIMMING_POOL -> R.drawable.ic_swimming_pool
    HotelFacility.WI_FI -> R.drawable.ic_wi_fi
    HotelFacility.RESTAURANT -> R.drawable.ic_restaurant
    HotelFacility.PARKING -> R.drawable.ic_parking
    HotelFacility.MEETING_ROOM -> R.drawable.ic_meeting_room
    HotelFacility.ELEVATOR -> R.drawable.ic_elevator
    HotelFacility.FITNESS_CENTER -> R.drawable.ic_fitness_center
    HotelFacility.DAY_AND_NIGHT_OPEN -> R.drawable.ic_24_7
}