package com.example.myapplication.utils


import android.content.Context
import com.example.myapplication.R

fun AppError.toUserMessage(ctx: Context) = when (this) {
    AppError.Network            -> ctx.getString(R.string.err_network)
    AppError.InvalidCredentials -> ctx.getString(R.string.err_invalid_credentials)
    AppError.UserNotFound       -> ctx.getString(R.string.err_user_not_found)
    AppError.QuotaExceeded      -> ctx.getString(R.string.err_quota_exceeded)
    is AppError.Unknown         -> ctx.getString(R.string.err_unknown)
}
