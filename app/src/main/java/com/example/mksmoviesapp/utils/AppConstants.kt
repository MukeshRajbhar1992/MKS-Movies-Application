package com.example.mksmoviesapp.utils

import com.example.mksmoviesapp.BuildConfig

object AppConstants {
    const val API_KEY = BuildConfig.TMDB_API_KEY
    const val BASE_URL ="https://api.themoviedb.org"

    // sharedPreference
    const val PREF_NAME = "mukeshSharedP"
    const val USER_NAME = "userName"
    const val USER_PASSWORD = "userPassword"
    const val USER_CONFIRM_PASSWORD = "userConfirmPassword"
}