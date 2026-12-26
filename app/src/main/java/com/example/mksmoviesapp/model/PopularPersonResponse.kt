package com.example.mksmoviesapp.model

data class PopularPersonResponse(
    val page: Int,
    val results: List<PopularPersonList>,
    val total_pages: Int,
    val total_results: Int
)