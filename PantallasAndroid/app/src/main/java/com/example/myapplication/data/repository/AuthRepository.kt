package com.example.myapplication.data.repository

import android.net.Uri
import com.example.myapplication.data.datasource.AuthDataSource
import com.example.myapplication.data.datasource.StorageDataSource
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val authDataSource: AuthDataSource,
    private val storageDataSource: StorageDataSource
) {

    // Login
    suspend fun login(email: String, password: String): Result<Unit> =
        runCatching { authDataSource.login(email, password) }

    // Registro
    suspend fun register(email: String, password: String): Result<Unit> =
        runCatching { authDataSource.register(email, password) }

    // Logout
    fun logout() {
        authDataSource.logout()
    }

    /**
     * Sube una imagen de perfil a Storage, actualiza el perfil en Auth con esa URL
     * y retorna la URL final.
     */
    suspend fun updateProfileImage(userId: String, fileUri: Uri): Result<String> =
        runCatching {
            val url = storageDataSource.uploadProfileImage(userId, fileUri)
            authDataSource.updateProfileImage(url)
            url
        }
}
