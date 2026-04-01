package com.example.travelapp.data.database.api.dummyDataGenerator

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CountriesResponse(
    val data: List<String>
)