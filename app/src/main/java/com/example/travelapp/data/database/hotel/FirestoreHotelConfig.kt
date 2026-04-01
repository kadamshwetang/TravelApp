package com.example.travelapp.data.database.hotel

object FirestoreHotelConfig {
    object Collections {

        object BookedHotels {
            const val ROOT = "booked_hotels"
            const val BOOKINGS = "bookings"
        }

        object BookmarkedHotels {
            const val ROOT = "bookmarked_hotels"
            const val HOTEL_IDS = "hotel_ids"
        }
    }
}