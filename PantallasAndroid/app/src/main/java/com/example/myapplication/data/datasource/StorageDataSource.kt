package com.example.myapplication.data.datasource

import android.net.Uri

interface StorageDataSource {
    suspend fun uploadProfileImage(userId: String, uri: Uri): String
}