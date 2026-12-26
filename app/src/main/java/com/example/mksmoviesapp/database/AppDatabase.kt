package com.example.mksmoviesapp.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [MyListItem::class], version = 2,  exportSchema = false)
abstract  class AppDatabase : RoomDatabase() {
    abstract fun myListDao(): MyListDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun get(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext, AppDatabase::class.java, "movies.db"
                )
                    .fallbackToDestructiveMigration() // dev only
             .build().also { INSTANCE = it }
            }
    }

}