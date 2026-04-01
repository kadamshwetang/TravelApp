package com.example.travelapp.data.database.api.dummyDataGenerator

import com.example.travelapp.data.database.api.model.HotelProfile
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class HotelsResponse(
    val data: List<HotelProfile>
)
