package com.example.travelapp

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.travelapp.data.database.api.TestHotelServiceImpl
import com.example.travelapp.data.database.auth.AuthService
import com.example.travelapp.data.database.auth.FirebaseAuthService
import com.example.travelapp.data.database.hotel.FirestoreHotelDatabaseService
import com.example.travelapp.data.database.hotel.HotelDatabaseService
import com.example.travelapp.data.database.user.FirebaseCloudStorage
import com.example.travelapp.data.database.user.FirestoreUserDatabaseService
import com.example.travelapp.data.database.user.Storage
import com.example.travelapp.data.database.user.UserDatabaseService
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepositoryImpl
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.data.repositories.hotel.HotelRepositoryImpl
import com.example.travelapp.data.repositories.hotel.HotelService
import com.example.travelapp.data.repositories.searchquey.SearchQueryRepository
import com.example.travelapp.data.repositories.searchquey.SearchQueryRepositoryImpl
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.data.repositories.user.UserRepositoryImpl
import com.google.firebase.Firebase
import com.google.firebase.appcheck.appCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TravelApplication: Application()
//{
//    lateinit var container: AppContainer
//
//    override fun onCreate() {
//        super.onCreate()
//
//        val providerFactory = if (BuildConfig.DEBUG) {
//            DebugAppCheckProviderFactory.getInstance()
//        } else {
//            PlayIntegrityAppCheckProviderFactory.getInstance()
//        }
//
//        // Initialize App Check here
//        Firebase.appCheck.installAppCheckProviderFactory(
//            providerFactory
//        )
//
//        container = DefaultAppContainer(this)
//    }
//}

//interface AppContainer {
//
//    val hotelRepository: HotelRepository
//
//    val userRepository: UserRepository
//
//    val appPreferencesRepository: AppPreferencesRepository
//
//    val searchQueryRepository: SearchQueryRepository
//}
//
//private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "travelApp_preferences")
//class DefaultAppContainer(private val context: Context) : AppContainer {
//
//    private val firestore by lazy { Firebase.firestore }
//    private val firebaseAuth by lazy { Firebase.auth }
//    private val firebaseCloudStorage by lazy { Firebase.storage }
//
//
//    private val authService: AuthService by lazy {
//        FirebaseAuthService(auth = firebaseAuth)
//    }
//
//    private val userDatabase: UserDatabaseService by lazy {
//        FirestoreUserDatabaseService(firestore = firestore)
//    }
//
//    private val hotelDatabase: HotelDatabaseService by lazy {
//        FirestoreHotelDatabaseService(firestore = firestore)
//    }
//
//    private val hotelService: HotelService by lazy {
//        TestHotelServiceImpl(context = context)
//    }
//
//    private val storageService: Storage by lazy {
//        FirebaseCloudStorage(firebaseCloudStorage)
//    }
//
//
//    override val userRepository: UserRepository by lazy {
//        UserRepositoryImpl(
//            auth = authService,
//            db = userDatabase,
//            storage = storageService
//        )
//    }
//
//    override val hotelRepository: HotelRepository by lazy {
//        HotelRepositoryImpl(
//            hotelService = hotelService,
//            hotelDatabase = hotelDatabase,
//            userRepository = userRepository
//        )
//    }
//
//    override val appPreferencesRepository: AppPreferencesRepository by lazy {
//        AppPreferencesRepositoryImpl(
//            dataStore = context.dataStore
//        )
//    }
//
//    override val searchQueryRepository: SearchQueryRepository by lazy {
//        SearchQueryRepositoryImpl(
//            firestore = firestore,
//            userRepository = userRepository
//        )
//    }
//
//}