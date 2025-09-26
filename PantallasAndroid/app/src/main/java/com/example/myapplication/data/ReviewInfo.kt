package com.example.myapplication.data

import androidx.annotation.DrawableRes

data class ReviewInfo(
    val userImageUrl: String? = null,
    val placeImageUrl: String? = null,
    val id: Int,
    val name: String,
    val placeName: String,
    val reviewText: String,
    val likes: Int,
    val comments: Int,
    val gastroBarId: Int
)
