package com.example.travelapp.di

import com.example.travelapp.data.database.auth.AuthService
import com.example.travelapp.data.database.auth.FirebaseAuthService
import com.example.travelapp.data.database.hotel.FirestoreHotelDatabaseService
import com.example.travelapp.data.database.hotel.HotelDatabaseService
import com.example.travelapp.data.database.user.FirebaseCloudStorage
import com.example.travelapp.data.database.user.FirestoreUserDatabaseService
import com.example.travelapp.data.database.user.Storage
import com.example.travelapp.data.database.user.UserDatabaseService
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface NetworkModule {

    companion object {
        @Provides
        @Singleton
        fun providesFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

        @Provides
        @Singleton
        fun providesFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

        @Provides
        @Singleton
        fun providesStorage(): FirebaseStorage = FirebaseStorage.getInstance()
    }

    @Binds
    fun bindsAuthService(impl: FirebaseAuthService): AuthService

    @Binds
    fun bindsUserDatabaseService(impl: FirestoreUserDatabaseService): UserDatabaseService

    @Binds
    fun bindsHotelDatabaseService(impl: FirestoreHotelDatabaseService): HotelDatabaseService

    @Binds
    fun bindsStorage(impl: FirebaseCloudStorage): Storage
}