package com.example.mksmoviesapp.repository

import android.content.Context
import android.util.Log
import com.example.mksmoviesapp.application.MyApplication
import com.example.mksmoviesapp.model.MoviesList
import com.example.mksmoviesapp.model.PopularPersonList
import com.example.mksmoviesapp.model.TvShowsList
import com.example.mksmoviesapp.retrofit.ApiClient
import com.example.mksmoviesapp.utils.AppConstants
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

object MyRepository {
    private var sharedPreferences =
        MyApplication.instance.getSharedPreferences(AppConstants.PREF_NAME, Context.MODE_PRIVATE)
    private var editor = sharedPreferences.edit()

    fun setUserName(userName: String) {
        editor.putString(AppConstants.USER_NAME, userName)
        editor.commit()

    }

    fun setUserPassword(userPassword: String) {
        editor.putString(AppConstants.USER_PASSWORD, userPassword)
        editor.commit()
    }

    fun setUserConfirmPassword(userConfirmPassword: String) {
        editor.putString(AppConstants.USER_CONFIRM_PASSWORD, userConfirmPassword)
        editor.commit()
    }

    fun getUserName(): String {
        return sharedPreferences.getString(AppConstants.USER_NAME, "").toString()
    }

    fun getUserPassword(): String{
        return sharedPreferences.getString(AppConstants.USER_PASSWORD,"").toString()
    }

    fun getUserConfirmPassword(): String{
        return sharedPreferences.getString(AppConstants.USER_CONFIRM_PASSWORD,"").toString()
    }

    fun getBannerAdUnitId(): String = AppConstants.ADMOB_BANNER_AD_UNIT_ID

    fun getImageUrl(path: String?, size: String = "w500"): String =
        AppConstants.imageUrl(path, size)


    fun getPopularMovies(callback: (result: List<MoviesList>)-> Unit){
        try {
            CoroutineScope(Dispatchers.IO).launch {
                val response = ApiClient.apiInterface.getMovies(AppConstants.API_KEY)
                withContext(Dispatchers.Main){
                    if (response.isSuccessful){
                        response.body()?.results?.let { callback(it) }
//                        response.body()?.results?.let(callback)
                    }else{
                        Log.d("popular_movies_data", "something went wrong: ${Gson().toJson(response.errorBody())}")
                    }

                }
            }
        }catch (e: Exception){
            Log.d("popular_movies_data", e.toString())
        }

    }
    fun getPopularTvShows(callback: (result:List<TvShowsList>)-> Unit){
        CoroutineScope(Dispatchers.IO).launch{
            val response = ApiClient.apiInterface.getTVShows(AppConstants.API_KEY)
            withContext(Dispatchers.Main){
                response.body()?.results?.let { callback(it) }
            }
        }
    }

    fun getPopularPersons(callback: (result: List<PopularPersonList>)-> Unit){
        CoroutineScope(Dispatchers.IO).launch {
            val response = ApiClient.apiInterface.getPerson(AppConstants.API_KEY)
            withContext(Dispatchers.Main){
                response.body()?.results?.let { callback(it) }
            }
        }
    }
}