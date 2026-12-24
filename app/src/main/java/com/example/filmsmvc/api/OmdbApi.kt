package com.example.filmsmvc.api

import com.example.filmsmvc.model.Movie
import retrofit2.http.GET
import retrofit2.http.Query

interface OmdbApi {
    //поиск фильмов
    @GET("/")
    suspend fun searchMovies(
        @Query("apikey") apiKey: String = "3034c149",
        @Query("s") query: String,
        @Query("type") type: String = "movie"
    ): MovieSearchResponse

    //детали фильма по id
    @GET("/")
    suspend fun getMovieDetails(
        @Query("apikey") apiKey: String = "3034c149",
        @Query("i") imdbID: String
    ): Movie
}

//обертка только для ответа поиска, чтобы достать масив
data class MovieSearchResponse(
    val Search: List<Movie>?,
    val Response: String
)