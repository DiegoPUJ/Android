package com.example.myapplication.data.datasource

interface AuthDataSource {
    suspend fun login(email: String, password: String)
    suspend fun register(email: String, password: String)
    fun logout()
    suspend fun updateProfileImage(photoUrl: String)
}
