package com.example.travelapp.data.database.hotel

import com.example.travelapp.domain.valueobjects.BookingStatus
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

interface HotelDatabaseService {
    fun getBookingDocuments(uid: String): Flow<List<BookingDocument>>
    suspend fun addToBooked(uid: String, bookingDocument: BookingDocument)
    suspend fun updateBookedHotelStatus(uid: String, hotelId: String, status: BookingStatus)
    suspend fun addBookmark(uid: String, hotelId: String)
    suspend fun getBookmarkedHotelIds(uid: String): List<String>
    suspend fun deleteBookmark(uid: String, hotelId: String)
    fun observeBookmarkedHotelIds(uid: String): Flow<List<String>>
}

class FirestoreHotelDatabaseService @Inject constructor(
    private val firestore: FirebaseFirestore
) : HotelDatabaseService {

    private fun getBookingCollection(uid: String) = firestore
        .collection(FirestoreHotelConfig.Collections.BookedHotels.ROOT)
        .document(uid)
        .collection(FirestoreHotelConfig.Collections.BookedHotels.BOOKINGS)

    private fun getBookmarkedDocument(uid: String) = firestore
        .collection(FirestoreHotelConfig.Collections.BookmarkedHotels.ROOT)
        .document(uid)

    private val bookmarksField = FirestoreHotelConfig.Collections.BookmarkedHotels.HOTEL_IDS


    override fun getBookingDocuments(uid: String): Flow<List<BookingDocument>> {
        return callbackFlow {
            val listener = getBookingCollection(uid)
                .addSnapshotListener { value, error ->
                    if (error != null) {
                        // In a Flow, closing with an error propagates it to the collector
                        // To prevent app crash, ensure the UI collector uses .catch {}
                        close(error)
                        return@addSnapshotListener
                    }

                    val data = value?.toObjects(BookingDocument::class.java) ?: emptyList()
                    trySend(data)
                }
            awaitClose { listener.remove() } // Added missing awaitClose for cleanup
        }
    }

    override suspend fun addToBooked(uid: String, bookingDocument: BookingDocument) {
        try {
            getBookingCollection(uid)
                .document()
                .set(bookingDocument)
                .await()
        } catch (e: Exception) {
            android.util.Log.e("Firestore", "Error adding to booked: ${e.message}")
        }
    }

    override suspend fun updateBookedHotelStatus(uid: String, hotelId: String, status: BookingStatus) {
        try {
            val snapshot = getBookingCollection(uid)
                .whereEqualTo("hotelId", hotelId)
                .get()
                .await()

            val document = snapshot.documents.firstOrNull()
                ?: return // Return early instead of throwing IllegalStateException

            getBookingCollection(uid)
                .document(document.id)
                .update("status", status) // Use update for single fields
                .await()
        } catch (e: Exception) {
            android.util.Log.e("Firestore", "Error updating status: ${e.message}")
        }
    }

    override suspend fun addBookmark(uid: String, hotelId: String) {
        try {
            val documentRef = getBookmarkedDocument(uid)
            firestore.runTransaction { transaction ->
                val doc = transaction.get(documentRef)
                if (!doc.exists()) {
                    val data = mapOf(bookmarksField to arrayListOf(hotelId))
                    transaction.set(documentRef, data)
                } else {
                    transaction.update(documentRef, bookmarksField, FieldValue.arrayUnion(hotelId))
                }
            }.await() // Transaction tasks also need to be awaited or handled
        } catch (e: Exception) {
            android.util.Log.e("Firestore", "Error adding bookmark: ${e.message}")
        }
    }

    override suspend fun getBookmarkedHotelIds(uid: String): List<String> {
        return try {
            val snapshot = getBookmarkedDocument(uid)
                .get()
                .await()

            val bookmarks = snapshot.get(bookmarksField) as? List<String>
            bookmarks ?: emptyList()
        } catch (e: Exception) {
            android.util.Log.e("Firestore", "Error getting bookmarks: ${e.message}")
            emptyList()
        }
    }

    override suspend fun deleteBookmark(uid: String, hotelId: String) {
        try {
            getBookmarkedDocument(uid)
                .update(bookmarksField, FieldValue.arrayRemove(hotelId))
                .await()
        } catch (e: Exception) {
            android.util.Log.e("Firestore", "Error deleting bookmark: ${e.message}")
        }
    }

    override fun observeBookmarkedHotelIds(uid: String): Flow<List<String>> {
        return callbackFlow {
            val listener = getBookmarkedDocument(uid)
                .addSnapshotListener { value, error ->
                    if (error != null) {
                        close(error)
                        return@addSnapshotListener
                    }
                    val data = value?.get(bookmarksField) as? List<String>
                    trySend(data ?: emptyList())
                }
            awaitClose { listener.remove() }
        }
    }

}