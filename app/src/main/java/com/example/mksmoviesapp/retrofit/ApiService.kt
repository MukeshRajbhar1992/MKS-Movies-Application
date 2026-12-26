package com.example.mksmoviesapp.retrofit

import com.example.mksmoviesapp.model.MoviesResponse
import com.example.mksmoviesapp.model.PopularPersonResponse
import com.example.mksmoviesapp.model.TvShowsResponse

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("/3/movie/popular?")
    suspend fun getMovies(@Query("api_key") key: String): Response<MoviesResponse>

    @GET("/3/tv/popular?")
    suspend fun getTVShows(@Query("api_key") key: String): Response<TvShowsResponse>

    @GET("/3/person/popular?")
    suspend fun getPerson(@Query("api_key") key:String) : Response<PopularPersonResponse>
}