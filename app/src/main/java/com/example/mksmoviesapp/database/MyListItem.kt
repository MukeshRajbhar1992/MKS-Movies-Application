package com.example.mksmoviesapp.database

import androidx.room.Entity

//@Entity(tableName = "my_list")
//data class MyListMovies(
//    @PrimaryKey val id: Int,
//    val title: String?,
//    val backdropPath: String?,
//    val releaseDate: String?,
//    val overview: String?
//)
@Entity(tableName = "my_list", primaryKeys = ["id", "type"])
data class MyListItem(
    val id: Int,
    val type: String,            // "movie", "tv", or "person"
    val title: String?,
    val backdropPath: String?,
    val releaseDate: String?,    // for TV shows, use first_air_date
    val overview: String?
)

