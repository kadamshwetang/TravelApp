package com.example.travelapp.data.database.user

import android.net.Uri
import androidx.core.net.toUri
import com.example.travelapp.domain.entities.User
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

object FirestoreUserConfig {
    object Collections {
        const val USERS = "users"
    }
}

interface UserDatabaseService {
    suspend fun getUser(id: String): User?
    suspend fun updateUser(id: String, user: User)
    suspend fun setUserNameAndEmail(id: String, fullName: String?, email: String)
    fun observeUserPhoto(id: String): Flow<Uri?>
    suspend fun updateUserPhoto(id: String, photoUri: Uri?)
    suspend fun deleteUserDocument(id: String)
    fun observeUser(id: String): Flow<User?>
}

class FirestoreUserDatabaseService @Inject constructor(
    private val firestore: FirebaseFirestore
) : UserDatabaseService {

    private val usersCollection = firestore.collection(FirestoreUserConfig.Collections.USERS)

    override suspend fun getUser(id: String): User? {
        return usersCollection
            .document(id)
            .get()
            .await()
            .toObject(UserDocument::class.java)
            ?.toDomain()
    }

    override suspend fun updateUser(
        id: String,
        user: User
    ) {
        val data = UserDocument.fromDomain(user).run {
            mapOf(
                "email" to email,
                "fullName" to fullName,
                "photoUri" to photoUri,
                "gender" to gender,
                "dateOfBirth" to dateOfBirth
            )
        }

        usersCollection
            .document(id)
            .set(data, SetOptions.merge())
            .await()
    }

    override suspend fun setUserNameAndEmail(
        id: String,
        fullName: String?,
        email: String
    ) {
        val data = mapOf(
            "email" to email,
            "fullName" to fullName
        )

        usersCollection
            .document(id)
            .set(data, SetOptions.merge())
            .await()
    }

    override fun observeUserPhoto(id: String): Flow<Uri?> {
        val userRef = usersCollection
            .document(id)

        return callbackFlow {
            val listener = userRef.addSnapshotListener { value, error ->
                if (error != null){
                    close(error)
                    return@addSnapshotListener
                }

                val uriString = value?.getString("photoUri")
                val uri = uriString?.toUri()
                trySend(uri)
            }

            awaitClose {
                listener.remove()
            }
        }
    }

    override suspend fun updateUserPhoto(id: String, photoUri: Uri?) {
        usersCollection
            .document(id)
            .set(mapOf("photoUri" to photoUri), SetOptions.merge())
            .await()
    }

    override suspend fun deleteUserDocument(id: String) {
        usersCollection
            .document(id)
            .delete()
            .await()
    }

    override fun observeUser(id: String): Flow<User?> {
        val userRef = usersCollection
            .document(id)
        return callbackFlow {
            val registration = userRef.addSnapshotListener { value, error ->
                if(error != null){
                    close(error)
                    return@addSnapshotListener
                }
                val userDocument = value?.toObject<UserDocument>()
                val user = userDocument?.toDomain()

                trySend(user)
            }

            awaitClose {
                registration.remove()
            }
        }
    }

}