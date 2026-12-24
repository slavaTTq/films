package com.example.filmsmvc.data

import androidx.room.*
import com.example.filmsmvc.model.Movie

@Dao
interface MovieDao {
    //запос к базе
    @Query("SELECT * FROM movies WHERE isFavorite = 1")
    suspend fun getFavorites(): List<Movie>

    //добавление в избранное.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(movie: Movie)

    //обновление статуса
    @Query("UPDATE movies SET isFavorite = :isFavorite WHERE imdbID = :imdbID")
    suspend fun updateFavoriteStatus(imdbID: String, isFavorite: Boolean)

    //проверка, есть ли фильм в избранном
    @Query("SELECT isFavorite FROM movies WHERE imdbID = :imdbID")
    suspend fun isFavorite(imdbID: String): Boolean?

    //получить все фильмы из базы
    @Query("SELECT * FROM movies")
    suspend fun getAllMovies(): List<Movie>
}