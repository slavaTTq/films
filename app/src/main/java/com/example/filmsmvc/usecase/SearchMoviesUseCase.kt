package com.example.filmsmvc.usecase

import com.example.filmsmvc.data.MovieRepository
import com.example.filmsmvc.model.Movie
import javax.inject.Inject

//юзкейс поиска
class SearchMoviesUseCase @Inject constructor(private val repository: MovieRepository) {
    suspend operator fun invoke(query: String): List<Movie> {
        val movies = repository.searchMovies(query)
        //проверяем для каждого фильма, есть ли он в избранном
        return movies.map { movie ->
            val isFav = repository.checkFavoriteStatus(movie.imdbID)
            movie.copy(isFavorite = isFav)
        }
    }
}