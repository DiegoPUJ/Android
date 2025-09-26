package com.example.myapplication.data.datasource

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import javax.inject.Inject
import kotlinx.coroutines.tasks.await

class StorageRemoteDataSource @Inject constructor(
    private val storage: FirebaseStorage
) : StorageDataSource {

    override suspend fun uploadProfileImage(userId: String, file: Uri): String {
        val ref = storage.reference.child("profile_images/$userId.jpg")
        ref.putFile(file).await()
        return ref.downloadUrl.await().toString()
    }
}
