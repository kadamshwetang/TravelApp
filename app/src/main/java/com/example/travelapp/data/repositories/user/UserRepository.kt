package com.example.travelapp.data.repositories.user

import android.net.Uri
import com.example.travelapp.domain.valueobjects.Gender
import com.example.travelapp.domain.entities.User
import com.example.travelapp.domain.usecases.SignInWithGoogleResult
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface UserRepository {

    val currentUser: FirebaseUser?

    //auth methods
    suspend fun authenticateWithGoogle(token: String): SignInWithGoogleResult?
    suspend fun signInWithEmailAndPassword(email: String, password: String)
    suspend fun createUserWithEmailAndPassword(email: String, password: String)
    suspend fun signOut()
    suspend fun updatePassword(currentPassword: String, password: String)

    //userDocument methods
    suspend fun getUser(): User
    fun observeUser(): Flow<User>
    fun observeUserPhoto(): Flow<Uri?>
    suspend fun uploadPhoto(uri: Uri): Uri
    suspend fun deletePhoto()
    suspend fun updateUserPhoto(photoUri: Uri?)
    suspend fun updateUser(fullName: String?, dateOfBirth: LocalDate?, gender: Gender?)
    suspend fun setNameAndEmailFromCurrentUser()
    suspend fun deleteProfile()
}