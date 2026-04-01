package com.example.travelapp.data.repositories.user

import android.net.Uri
import com.example.travelapp.data.database.auth.AuthService
import com.example.travelapp.domain.valueobjects.Gender
import com.example.travelapp.data.database.user.Storage
import com.example.travelapp.domain.entities.User
import com.example.travelapp.data.database.user.UserDatabaseService
import com.example.travelapp.domain.usecases.SignInWithGoogleResult
import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.tasks.await
import java.time.LocalDate
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class UserRepositoryImpl @Inject constructor(
    private val auth: AuthService,
    private val db: UserDatabaseService,
    private val storage: Storage
): UserRepository {
    override val currentUser: FirebaseUser?
        get() = auth.currentUser

    private val uid: String
        get() = currentUser?.uid?:""

    private val email: String
        get() = currentUser?.email?:""

    override suspend fun authenticateWithGoogle(token: String): SignInWithGoogleResult? {
        val credential = GoogleAuthProvider.getCredential(token, null)
        return try {
            val authResult = auth.signInWithCredential(credential)
            val isNewUser = authResult.additionalUserInfo?.isNewUser!!
            SignInWithGoogleResult(isNewUser = isNewUser)
        } catch (e: Exception) {
            e.printStackTrace()
            if (e is CancellationException) throw e
            null
        }
    }

    override suspend fun signInWithEmailAndPassword(
        email: String,
        password: String
    ) {
        auth.signInWithEmailAndPassword(email, password)
    }

    override suspend fun createUserWithEmailAndPassword(
        email: String,
        password: String
    ) {
        auth.createUserWithEmailAndPassword(email, password)
    }

    override suspend fun signOut() {
        auth.signOut()
    }

    override suspend fun updatePassword(currentPassword: String, password: String) {
        val currentAuthUser = currentUser ?: throw IllegalStateException("No user logged in.")
        val credential = EmailAuthProvider.getCredential(email, currentPassword)

        currentAuthUser.reauthenticate(credential).await()
        currentAuthUser.updatePassword(password).await()
    }

    override suspend fun getUser(): User {
       return db.getUser(uid)!!//TODO: handle null
    }

    override fun observeUser(): Flow<User> {
        return db.observeUser(uid)
            .filterNotNull()
    }

    override fun observeUserPhoto(): Flow<Uri?> {
        return db.observeUserPhoto(uid)
    }

    override suspend fun uploadPhoto(uri: Uri): Uri {
        return storage.uploadPhoto(uid, uri)
    }

    override suspend fun deletePhoto() {
        return storage.deletePhoto(uid)
    }

    override suspend fun updateUserPhoto(photoUri: Uri?) {
        db.updateUserPhoto(uid, photoUri)
    }

    override suspend fun updateUser(
        fullName: String?,
        dateOfBirth: LocalDate?,
        gender: Gender?
    ) {
        val user = User(
            email = email,
            fullName = fullName,
            photoUri = null,
            gender = gender,
            dateOfBirth = dateOfBirth
        )
        db.updateUser(uid, user)
    }

    override suspend fun setNameAndEmailFromCurrentUser() {
        db.setUserNameAndEmail(uid, currentUser?.displayName?:"", email)
    }

    override suspend fun deleteProfile() {
        db.deleteUserDocument(uid)
    }
}