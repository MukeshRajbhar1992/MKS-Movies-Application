package com.example.mksmoviesapp.model

data class TvShowsResponse(
    val page: Int,
    val results: List<TvShowsList>,
    val total_pages: Int,
    val total_results: Int
)