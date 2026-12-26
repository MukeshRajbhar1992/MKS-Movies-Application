package com.example.mksmoviesapp.viewModel

import android.Manifest
import android.text.TextUtils
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mksmoviesapp.application.MyApplication
import com.example.mksmoviesapp.database.AppDatabase
import com.example.mksmoviesapp.database.MyListItem
import com.example.mksmoviesapp.model.MoviesList
import com.example.mksmoviesapp.model.PopularPersonList
import com.example.mksmoviesapp.model.TvShowsList
import com.example.mksmoviesapp.repository.MyListRepository
import com.example.mksmoviesapp.repository.MyRepository
import com.example.mksmoviesapp.utils.AppUtils
import com.example.mksmoviesapp.utils.NetworkResult
import com.google.gson.Gson
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val myListRepository =
        MyListRepository(AppDatabase.get(MyApplication.instance).myListDao())
    val myList: LiveData<List<MyListItem>> = myListRepository.getAll()

//    fun isInMyList(id: Int?): LiveData<Boolean> =
//        if (id == null) MutableLiveData(false) else myListRepository.isSaved(id)
//
//    fun toggleMyList(movie: MoviesList, currentlySaved: Boolean) {
//        viewModelScope.launch {
//            myListRepository.toggle(movie, currentlySaved)
//        }
//    }
//    val myList: LiveData<List<MyListMovies>> = myListRepository.getAll()
    fun isMovieInMyList(id: Int?): LiveData<Boolean> =
        if (id == null) MutableLiveData(false) else myListRepository.isSaved(id, "movie")

    fun isTvInMyList(id: Int?): LiveData<Boolean> =
        if (id == null) MutableLiveData(false) else myListRepository.isSaved(id, "tv")

    fun isPersonInMyList(id: Int?): LiveData<Boolean> =
        if (id == null) MutableLiveData(false) else myListRepository.isSaved(id, "person")

    fun toggleMovieMyList(movie: MoviesList, currentlySaved: Boolean) {
        viewModelScope.launch { myListRepository.toggleMovie(movie, currentlySaved) }
    }

    fun toggleTvMyList(tv: TvShowsList, currentlySaved: Boolean) {
        viewModelScope.launch { myListRepository.toggleTvShow(tv, currentlySaved) }
    }

    fun togglePersonMyList(person: PopularPersonList, currentlySaved: Boolean) {
        viewModelScope.launch { myListRepository.togglePerson(person, currentlySaved) }
    }
    var selectedMovie by mutableStateOf<MoviesList?>(null)
    var selectedMovieAndTVShows by mutableStateOf<MyListItem?>(null)
    var selectedTvShows by mutableStateOf<TvShowsList?>(null)
    var selectedPopularPersons by mutableStateOf<PopularPersonList?>(null)
    val userNameLogin: MutableState<String> = mutableStateOf("")
    val userNameSignUp: MutableState<String> = mutableStateOf("")
    val userPasswordLogin: MutableState<String> = mutableStateOf("")
    val userPasswordSignUp: MutableState<String> = mutableStateOf("")
    val userConfirmPasswordSignUp: MutableState<String> = mutableStateOf("")
    val userNameLoginError: MutableState<String> = mutableStateOf("")
    val userNameSignUpError: MutableState<String> = mutableStateOf("")
    val userPasswordLoginError: MutableState<String> = mutableStateOf("")
    val userPasswordSignUpError: MutableState<String> = mutableStateOf("")
    val userConfirmPasswordSignUpError: MutableState<String> = mutableStateOf("")

    var popularMoviesResponse: MutableLiveData<NetworkResult<List<MoviesList>>> = MutableLiveData()
    var popularTvShowsResponse: MutableLiveData<NetworkResult<List<TvShowsList>>> =
        MutableLiveData()
    var popularPersonResponse: MutableLiveData<NetworkResult<List<PopularPersonList>>> =
        MutableLiveData()

    fun setUserName(userName: String) {
        MyRepository.setUserName(userName)
    }

    fun setUserPassword(userPassword: String) {
        MyRepository.setUserPassword(userPassword)
    }

    fun setUserConfirmPassword(userConfirmPassword: String) {
        MyRepository.setUserConfirmPassword(userConfirmPassword)
    }

    fun getUserName(): String {
        return MyRepository.getUserName()
    }

    fun getUserPassword(): String {
        return MyRepository.getUserPassword()
    }

    val bannerAdUnitId: String
        get() = MyRepository.getBannerAdUnitId()

    fun getImageUrl(path: String?, size: String = "w500"): String =
        MyRepository.getImageUrl(path, size)



    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    fun getPopularMovies() {
        if (AppUtils.isNetworkAvailable(MyApplication.instance)) {
            popularMoviesResponse.value = NetworkResult.Loading()
            try {
                MyRepository.getPopularMovies { result ->
                    Log.d("popular_movies_data", Gson().toJson(result))
                    if (result.isNotEmpty()) {
                        popularMoviesResponse.value = NetworkResult.Success(result)
                    } else {
                        popularMoviesResponse.value = NetworkResult.Error("Error in API call")
                    }
                }
            } catch (e: Exception) {
                popularMoviesResponse.value = NetworkResult.Error(e.message)
            }
        } else {
            popularMoviesResponse.value = NetworkResult.Error("No Internet connection !")
        }
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    fun getPopularTvShows() {
        if (AppUtils.isNetworkAvailable(MyApplication.instance)) {
            popularTvShowsResponse.value = NetworkResult.Loading()
            try {
                MyRepository.getPopularTvShows { result ->
                    if (result.isNotEmpty()) {
                        popularTvShowsResponse.value = NetworkResult.Success(result)
                    } else {
                        popularTvShowsResponse.value = NetworkResult.Error("Error in API call")
                    }
                }
            } catch (e: Exception) {
                popularTvShowsResponse.value = NetworkResult.Error(e.message)
            }
        } else {
            popularTvShowsResponse.value = NetworkResult.Error("No Internet connection !")
        }
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    fun getPopularPersons() {
        if (AppUtils.isNetworkAvailable(MyApplication.instance)) {
            popularPersonResponse.value = NetworkResult.Loading()
            try {
                MyRepository.getPopularPersons { result ->
                    if (result.isNotEmpty()) {
                        popularPersonResponse.value = NetworkResult.Success(result)
                    } else {
                        popularPersonResponse.value = NetworkResult.Error("Error in API call")
                    }
                }
            } catch (e: Exception) {
                popularPersonResponse.value = NetworkResult.Error(e.message)
            }
        } else {
            popularPersonResponse.value = NetworkResult.Error("No Internet connection !")
        }
    }

    fun inputsValidationForLogin(): Boolean {
        if (TextUtils.isEmpty(userNameLogin.value)) {
            userNameLoginError.value = "Enter your password"
            return false
        }
        if (TextUtils.isEmpty(userPasswordLogin.value)){
            userPasswordLoginError.value="Enter your password"
            return false
        }
        if(userPasswordLogin.value.length<6){
            userPasswordLoginError.value="Password must be at least 6 characters long"
            return false
        }
        return true
    }

    fun inputsValidationForSignUp(): Boolean{
        if (TextUtils.isEmpty(userNameSignUp.value)){
            userNameSignUpError.value ="Enter your name"
            return false
        }
        if (TextUtils.isEmpty(userPasswordSignUp.value)){
            userPasswordSignUpError.value ="Enter your password"
            return false
        }
        if(userPasswordSignUp.value.length <6){
            userPasswordSignUpError.value ="Password must be at least 6 characters long"
            return false
        }
        if (TextUtils.isEmpty(userConfirmPasswordSignUp.value)){
            userConfirmPasswordSignUpError.value ="Enter your confirm password"
            return false
        }
        if(userConfirmPasswordSignUp.value.length <6){
            userConfirmPasswordSignUpError.value ="Password must be at least 6 characters long"
            return false
        }
        return true
    }


}