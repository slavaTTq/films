package com.example.filmsmvc.data

import com.example.filmsmvc.api.OmdbApi
import com.example.filmsmvc.model.Movie
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepository @Inject constructor(
    private val api: OmdbApi,
    private val dao: MovieDao
) {
    //поиск фильмов через апи
    suspend fun searchMovies(query: String): List<Movie> {
        val response = api.searchMovies(query = query)
        return if (response.Response == "True" && response.Search != null) {
            response.Search
        } else {
            emptyList()
        }
    }

    //получение деталей
    suspend fun getMovieDetails(imdbID: String): Movie? {
        return try {
            api.getMovieDetails(imdbID = imdbID)
        } catch (e: Exception) {
            null
        }
    }

    //получение избранного из базы
    suspend fun getFavorites(): List<Movie> = dao.getFavorites()

    //переключение статуса лайка
    suspend fun toggleFavorite(movie: Movie) {
        movie.isFavorite = !movie.isFavorite
        if (movie.isFavorite) {
            dao.insertFavorite(movie)
        } else {
            dao.updateFavoriteStatus(movie.imdbID, false)
        }
    }

    //проверка, есть ли фильм в избранном
    suspend fun checkFavoriteStatus(imdbID: String): Boolean {
        return dao.isFavorite(imdbID) ?: false
    }

    //получить все фильмы из базы
    suspend fun getAllMovies(): List<Movie> = dao.getAllMovies()
}