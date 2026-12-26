package com.example.mksmoviesapp.model

data class MoviesResponse(
    val page: Int,
    val results: List<MoviesList>,
    val total_pages: Int,
    val total_results: Int
)