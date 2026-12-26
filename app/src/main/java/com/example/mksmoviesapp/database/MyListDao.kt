package com.example.mksmoviesapp.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MyListDao {
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insert(movie: MyListMovies)
//
//    @Query("DELETE FROM my_list WHERE id = :id")
//    suspend fun deleteById(id: Int)
//
//    @Query("SELECT EXISTS(SELECT 1 FROM my_list WHERE id = :id)")
//    fun isSaved(id: Int): LiveData<Boolean>
//
//    @Query("SELECT * FROM my_list")
//    fun getAll(): LiveData<List<MyListMovies>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: MyListItem)

    @Query("DELETE FROM my_list WHERE id = :id AND type = :type")
    suspend fun delete(id: Int, type: String)

    @Query("SELECT EXISTS(SELECT 1 FROM my_list WHERE id = :id AND type = :type)")
    fun isSaved(id: Int, type: String): LiveData<Boolean>

    @Query("SELECT * FROM my_list")
    fun getAll(): LiveData<List<MyListItem>>
}