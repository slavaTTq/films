package com.example.filmsmvc.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.filmsmvc.model.Movie

@Database(entities = [Movie::class], version = 1)
abstract class MovieDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
}