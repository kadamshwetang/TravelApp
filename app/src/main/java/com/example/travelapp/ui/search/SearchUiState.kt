package com.example.travelapp.ui.search

import androidx.compose.runtime.Immutable
import com.example.travelapp.domain.entities.SearchQuery
import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.domain.valueobjects.HotelFacility
import com.example.travelapp.domain.valueobjects.HotelSearchFilter
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.domain.valueobjects.StatefulHotelSearchFilter
import com.example.travelapp.designsystem.components.HotelDisplayMode

@Immutable
data class SearchUiState(
    val searchValue: String = "",
    val isSearching: Boolean = false,
    val hotelCategory: HotelCategory? = null,
    val displayMode: HotelDisplayMode = HotelDisplayMode.LIST,
    val isSearchBarFocused: Boolean = false,
    val searchQueries: List<SearchQuery> = emptyList(),
    val statefulFilter: StatefulHotelSearchFilter = StatefulHotelSearchFilter(),
    val hotels: List<HotelSummary> = emptyList(),
    val countries: List<String> = listOf("England","Spain","USA","Italy","India")
) {

    val filter: HotelSearchFilter
        get() = statefulFilter.value

    val numberOfHotels: Int
        get() = hotels.size


    fun updateIsSearching(value: Boolean) = copy(isSearching = value)

    fun updateSearchValue(value: String) = copy(searchValue = value)

    fun updateHotelCategory(value: HotelCategory?) = copy(hotelCategory = value)

    fun updateDisplayMode(value: HotelDisplayMode) = copy(displayMode = value)

    fun updateIsSearchBarFocused(value: Boolean) = copy(isSearchBarFocused = value)

    fun updateSearchQueries(value: List<SearchQuery>) = copy(searchQueries = value)


    fun updateHotels(value: List<HotelSummary>) = copy(hotels = value)

    fun updateCountries(value: List<String>) = copy(countries = value)

    fun updateCountryFilter(value: String) = copy(
        statefulFilter = statefulFilter.updateCountry(value)
    )

    fun updateFacilityFilter(value: HotelFacility) = copy(
        statefulFilter = statefulFilter.updateFacility(value)
    )

    fun updateSort(value: HotelSearchFilter.HotelSearchSort) = copy(
        statefulFilter = statefulFilter.updateSort(value)
    )

    fun resetFilter() = copy(statefulFilter = statefulFilter.resetFilter())

    fun resetUnappliedFilter() = copy(
        statefulFilter = statefulFilter.resetCurrentFilter()
    )

    fun applyFilter() = copy(statefulFilter = statefulFilter.applyFilter())
    fun updatePriceFilter(value: HotelSearchFilter.PriceRange) = copy(
        statefulFilter = statefulFilter.updatePriceRange(value)
    )

}