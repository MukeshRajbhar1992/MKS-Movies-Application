package com.example.mksmoviesapp.repository

import androidx.lifecycle.LiveData
import com.example.mksmoviesapp.database.MyListDao
import com.example.mksmoviesapp.database.MyListItem
import com.example.mksmoviesapp.model.MoviesList
import com.example.mksmoviesapp.model.PopularPersonList
import com.example.mksmoviesapp.model.TvShowsList

class MyListRepository(private val dao: MyListDao) {
//    fun isSaved(id: Int): LiveData<Boolean> = dao.isSaved(id)
//    fun getAll(): LiveData<List<MyListMovies>> = dao.getAll()
//
//    suspend fun toggle(movie: MoviesList, currentlySaved: Boolean) {
//        val id = movie.id ?: return
//        if (currentlySaved) {
//            dao.deleteById(id)
//        } else {
//            dao.insert(
//                MyListMovies(
//                    id = id,
//                    title = movie.title,
//                    backdropPath = movie.backdrop_path,
//                    releaseDate = movie.release_date,
//                    overview = movie.overview
//                )
//            )
//        }
//    }


    fun isSaved(id: Int, type: String): LiveData<Boolean> = dao.isSaved(id, type)
    fun getAll(): LiveData<List<MyListItem>> = dao.getAll()

    suspend fun toggleMovie(movie: MoviesList, currentlySaved: Boolean) {
        val id = movie.id ?: return
        if (currentlySaved) dao.delete(id, "movie")
        else dao.insert(
            MyListItem(
                id = id,
                type = "movie",
                title = movie.title,
                backdropPath = movie.backdrop_path,
                releaseDate = movie.release_date,
                overview = movie.overview
            )
        )
    }

    suspend fun toggleTvShow(tv: TvShowsList, currentlySaved: Boolean) {
        val id = tv.id ?: return
        if (currentlySaved) dao.delete(id, "tv")
        else dao.insert(
            MyListItem(
                id = id,
                type = "tv",
                title = tv.name,                 // TV shows use "name"
                backdropPath = tv.backdrop_path,
                releaseDate = tv.first_air_date, // TV shows use "first_air_date"
                overview = tv.overview
            )
        )
    }

    suspend fun togglePerson(person: PopularPersonList, currentlySaved: Boolean) {
        val id = person.id
        if (currentlySaved) dao.delete(id, "person")
        else dao.insert(
            MyListItem(
                id = id,
                type = "person",
                title = person.name,
                backdropPath = person.profile_path,
                releaseDate = null,
                overview = person.known_for_department
            )
        )
    }
}