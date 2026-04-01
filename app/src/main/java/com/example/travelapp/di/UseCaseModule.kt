package com.example.travelapp.di

import com.example.travelapp.domain.usecases.AddSearchQueryUseCase
import com.example.travelapp.domain.usecases.AddSearchQueryUseCaseImpl
import com.example.travelapp.domain.usecases.BookHotelUseCase
import com.example.travelapp.domain.usecases.BookHotelUseCaseImpl
import com.example.travelapp.domain.usecases.BookmarkHotelUseCase
import com.example.travelapp.domain.usecases.BookmarkHotelUseCaseImpl
import com.example.travelapp.domain.usecases.CancelBookingUseCase
import com.example.travelapp.domain.usecases.CancelBookingUseCaseImpl
import com.example.travelapp.domain.usecases.ChangePasswordUseCase
import com.example.travelapp.domain.usecases.ChangePasswordUseCaseImpl
import com.example.travelapp.domain.usecases.DeleteProfileUseCase
import com.example.travelapp.domain.usecases.DeleteProfileUseCaseImpl
import com.example.travelapp.domain.usecases.DeleteSearchQueryUseCase
import com.example.travelapp.domain.usecases.DeleteSearchQueryUseCaseImpl
import com.example.travelapp.domain.usecases.FinishOnboardingUseCase
import com.example.travelapp.domain.usecases.FinishOnboardingUseCaseImpl
import com.example.travelapp.domain.usecases.GetAppPreferencesUseCase
import com.example.travelapp.domain.usecases.GetAppPreferencesUseCaseImpl
import com.example.travelapp.domain.usecases.GetBookedHotelsUseCase
import com.example.travelapp.domain.usecases.GetBookedHotelsUseCaseImpl
import com.example.travelapp.domain.usecases.GetBookingPriceUseCase
import com.example.travelapp.domain.usecases.GetBookingPriceUseCaseImpl
import com.example.travelapp.domain.usecases.GetBookmarkedHotelsUseCase
import com.example.travelapp.domain.usecases.GetBookmarkedHotelsUseCaseImpl
import com.example.travelapp.domain.usecases.GetHotelCountriesUseCase
import com.example.travelapp.domain.usecases.GetHotelCountriesUseCaseImpl
import com.example.travelapp.domain.usecases.GetHotelDetailsUseCase
import com.example.travelapp.domain.usecases.GetHotelDetailsUseCaseImpl
import com.example.travelapp.domain.usecases.GetHotelImagesUseCase
import com.example.travelapp.domain.usecases.GetHotelImagesUseCaseImpl
import com.example.travelapp.domain.usecases.GetHotelReviewsUseCase
import com.example.travelapp.domain.usecases.GetHotelReviewsUseCaseImpl
import com.example.travelapp.domain.usecases.GetHotelsByCategoryUseCase
import com.example.travelapp.domain.usecases.GetHotelsByCategoryUseCaseImpl
import com.example.travelapp.domain.usecases.GetRecentlyBookedHotelsUseCase
import com.example.travelapp.domain.usecases.GetRecentlyBookedHotelsUseCaseImpl
import com.example.travelapp.domain.usecases.GetSearchQueriesUseCase
import com.example.travelapp.domain.usecases.GetSearchQueriesUseCaseImpl
import com.example.travelapp.domain.usecases.GetUserPhotoUseCase
import com.example.travelapp.domain.usecases.GetUserPhotoUseCaseImpl
import com.example.travelapp.domain.usecases.GetUserUseCase
import com.example.travelapp.domain.usecases.GetUserUseCaseImpl
import com.example.travelapp.domain.usecases.IsPasswordChangeAvailableUseCase
import com.example.travelapp.domain.usecases.IsPasswordChangeAvailableUseCaseImpl
import com.example.travelapp.domain.usecases.ObserveUserUseCase
import com.example.travelapp.domain.usecases.ObserveUserUseCaseImpl
import com.example.travelapp.domain.usecases.SearchHotelsUseCase
import com.example.travelapp.domain.usecases.SearchHotelsUseCaseImpl
import com.example.travelapp.domain.usecases.SignInWithEmailAndPasswordUseCase
import com.example.travelapp.domain.usecases.SignInWithEmailAndPasswordUseCaseImpl
import com.example.travelapp.domain.usecases.SignInWithGoogleUseCase
import com.example.travelapp.domain.usecases.SignInWithGoogleUseCaseImpl
import com.example.travelapp.domain.usecases.SignOutUseCase
import com.example.travelapp.domain.usecases.SignOutUseCaseImpl
import com.example.travelapp.domain.usecases.SignUpWithEmailAndPasswordUseCase
import com.example.travelapp.domain.usecases.SignUpWithEmailAndPasswordUseCaseImpl
import com.example.travelapp.domain.usecases.UpdateProfileUseCase
import com.example.travelapp.domain.usecases.UpdateProfileUseCaseImpl
import com.example.travelapp.domain.usecases.UpdateRememberMeUseCase
import com.example.travelapp.domain.usecases.UpdateRememberMeUseCaseImpl
import com.example.travelapp.domain.usecases.UpdateUserPhotoUseCase
import com.example.travelapp.domain.usecases.UpdateUserPhotoUseCaseImpl
import com.example.travelapp.domain.usecases.ValidateEmailUseCase
import com.example.travelapp.domain.usecases.ValidateEmailUseCaseImpl
import com.example.travelapp.domain.usecases.ValidatePasswordUseCase
import com.example.travelapp.domain.usecases.ValidatePasswordUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface UseCaseModule {

    @Binds
    fun bindsFinishOnboardingUseCase(impl: FinishOnboardingUseCaseImpl): FinishOnboardingUseCase

//    @Binds
//    fun bindsUpdateThemePreferenceUseCase(impl: UpdateThemePreferenceUseCaseImpl): UpdateThemePreferenceUseCase

    @Binds
    fun bindsGetAppPreferencesUseCase(impl: GetAppPreferencesUseCaseImpl): GetAppPreferencesUseCase

    @Binds
    fun bindsSignInWithGoogleUseCase(impl: SignInWithGoogleUseCaseImpl): SignInWithGoogleUseCase

    @Binds
    fun bindsSignInWithEmailAndPasswordUseCase(impl: SignInWithEmailAndPasswordUseCaseImpl): SignInWithEmailAndPasswordUseCase

    @Binds
    fun bindsSignUpWithEmailAndPasswordUseCase(impl: SignUpWithEmailAndPasswordUseCaseImpl): SignUpWithEmailAndPasswordUseCase

    @Binds
    fun bindsValidateEmailUseCase(impl: ValidateEmailUseCaseImpl): ValidateEmailUseCase

    @Binds
    fun bindsValidatePasswordUseCase(impl: ValidatePasswordUseCaseImpl): ValidatePasswordUseCase

    @Binds
    fun bindsSignOutUseCase(impl: SignOutUseCaseImpl): SignOutUseCase

    @Binds
    fun bindsUpdateProfileUseCase(impl: UpdateProfileUseCaseImpl): UpdateProfileUseCase

    @Binds
    fun bindsUpdateUserPhotoUseCase(impl: UpdateUserPhotoUseCaseImpl): UpdateUserPhotoUseCase

    @Binds
    fun bindsGetUserPhotoUseCase(impl: GetUserPhotoUseCaseImpl): GetUserPhotoUseCase

    @Binds
    fun bindsGetUserUseCase(impl: GetUserUseCaseImpl): GetUserUseCase

    @Binds
    fun bindsObserveUserUseCase(impl: ObserveUserUseCaseImpl): ObserveUserUseCase

    @Binds
    fun bindsUpdateRememberMeUseCase(impl: UpdateRememberMeUseCaseImpl): UpdateRememberMeUseCase

    @Binds
    fun bindsDeleteProfileUseCase(impl: DeleteProfileUseCaseImpl): DeleteProfileUseCase

    @Binds
    fun bindsChangePasswordUseCase(impl: ChangePasswordUseCaseImpl): ChangePasswordUseCase

    @Binds
    fun bindsIsPasswordChangeAvailableUseCase(impl: IsPasswordChangeAvailableUseCaseImpl): IsPasswordChangeAvailableUseCase

    @Binds
    fun bindsGetHotelsByCategoryUseCase(impl: GetHotelsByCategoryUseCaseImpl): GetHotelsByCategoryUseCase

    @Binds
    fun bindsBookmarkHotelUseCase(impl: BookmarkHotelUseCaseImpl): BookmarkHotelUseCase

    @Binds
    fun bindsGetRecentlyBookedHotelsUseCase(impl: GetRecentlyBookedHotelsUseCaseImpl): GetRecentlyBookedHotelsUseCase

    @Binds
    fun bindsGetBookmarkedHotelsUseCase(impl: GetBookmarkedHotelsUseCaseImpl): GetBookmarkedHotelsUseCase

    @Binds
    fun bindsDeleteSearchQueryUseCase(impl: DeleteSearchQueryUseCaseImpl): DeleteSearchQueryUseCase

    @Binds
    fun bindsGetSearchQueriesUseCase(impl: GetSearchQueriesUseCaseImpl): GetSearchQueriesUseCase

    @Binds
    fun bindsAddSearchQueryUseCase(impl: AddSearchQueryUseCaseImpl): AddSearchQueryUseCase

    @Binds
    fun bindsSearchHotelsUseCase(impl: SearchHotelsUseCaseImpl): SearchHotelsUseCase

    @Binds
    fun bindsGetHotelCountriesUseCase(impl: GetHotelCountriesUseCaseImpl): GetHotelCountriesUseCase

    @Binds
    fun bindsGetHotelDetailsUseCase(impl: GetHotelDetailsUseCaseImpl): GetHotelDetailsUseCase

    @Binds
    fun bindsGetHotelReviewsUseCase(impl: GetHotelReviewsUseCaseImpl): GetHotelReviewsUseCase

    @Binds
    fun bindsGetHotelImagesUseCase(impl: GetHotelImagesUseCaseImpl): GetHotelImagesUseCase

    @Binds
    fun bindsGetBookingPriceUseCase(impl: GetBookingPriceUseCaseImpl): GetBookingPriceUseCase

    @Binds
    fun bindsBookHotelUseCase(impl: BookHotelUseCaseImpl): BookHotelUseCase

    @Binds
    fun bindsGetBookedHotelsUseCase(impl: GetBookedHotelsUseCaseImpl): GetBookedHotelsUseCase

    @Binds
    fun bindsCancelBookingUseCase(impl: CancelBookingUseCaseImpl): CancelBookingUseCase
}