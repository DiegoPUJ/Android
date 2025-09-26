package com.example.myapplication.utils


sealed class AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>()
    data class Error(val error: AppError) : AppResult<Nothing>()
}

sealed class AppError(message: String? = null, cause: Throwable? = null) : Throwable(message, cause) {
    data object Network : AppError()
    data object InvalidCredentials : AppError()
    data object UserNotFound : AppError()
    data object QuotaExceeded : AppError()
    data class Unknown(val original: Throwable?) : AppError(original?.message, original)
}
