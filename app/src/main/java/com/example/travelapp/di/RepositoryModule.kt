package com.example.travelapp.di

import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepositoryImpl
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.data.repositories.hotel.HotelRepositoryImpl
import com.example.travelapp.data.repositories.searchquey.SearchQueryRepository
import com.example.travelapp.data.repositories.searchquey.SearchQueryRepositoryImpl
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.data.repositories.user.UserRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    fun bindsAppPreferencesRepository(impl: AppPreferencesRepositoryImpl): AppPreferencesRepository

    @Binds
    fun bindsUserRepository(impl: UserRepositoryImpl): UserRepository

    @Binds
    fun bindsHotelRepository(impl: HotelRepositoryImpl): HotelRepository

    @Binds
    fun bindsSearchQueryRepository(impl: SearchQueryRepositoryImpl): SearchQueryRepository
}