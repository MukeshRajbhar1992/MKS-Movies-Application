package com.example.mksmoviesapp.utils

import com.example.mksmoviesapp.BuildConfig

object AppConstants {
    // Loaded from secrets.properties via BuildConfig
    const val API_KEY = BuildConfig.TMDB_API_KEY
    const val BASE_URL = BuildConfig.TMDB_BASE_URL
    const val IMAGE_BASE_URL = BuildConfig.TMDB_IMAGE_BASE_URL
    const val ADMOB_BANNER_AD_UNIT_ID = BuildConfig.ADMOB_BANNER_AD_UNIT_ID
    const val PREF_NAME = BuildConfig.PREF_NAME

    // SharedPreferences field keys
    const val USER_NAME = "userName"
    const val USER_PASSWORD = "userPassword"
    const val USER_CONFIRM_PASSWORD = "userConfirmPassword"

    fun imageUrl(path: String?, size: String = "w500"): String =
        "${IMAGE_BASE_URL}${size}${path.orEmpty()}"
}