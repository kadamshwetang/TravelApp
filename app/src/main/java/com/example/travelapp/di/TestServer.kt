package com.example.travelapp.di

import com.example.travelapp.data.database.api.TestHotelServiceImpl
import com.example.travelapp.data.repositories.hotel.HotelService
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface TestServer {

    @Binds
    @Singleton
    abstract fun providesHotelService(impl: TestHotelServiceImpl): HotelService
}