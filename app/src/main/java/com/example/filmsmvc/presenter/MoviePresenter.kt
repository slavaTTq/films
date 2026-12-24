package com.example.filmsmvc.presenter

import com.example.filmsmvc.model.Movie
import com.example.filmsmvc.usecase.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

//presenter связывает view и model
class MoviePresenter(
    private val view: MovieContract.View,
    private val searchUseCase: SearchMoviesUseCase,
    private val detailsUseCase: GetMovieDetailsUseCase,
    private val favoritesUseCase: GetFavoritesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : MovieContract.Presenter {

    private var movies: List<Movie> = emptyList()

    override fun searchMovies(query: String) {
        view.showLoading()
        CoroutineScope(Dispatchers.Main).launch {
            val result = withContext(Dispatchers.IO) {
                searchUseCase(query)
            }
            movies = result
            view.showMovies(result)
            view.hideLoading()
        }
    }

    override fun loadFavorites() {
        CoroutineScope(Dispatchers.Main).launch {
            val result = withContext(Dispatchers.IO) {
                favoritesUseCase()
            }
            movies = result
            view.showMovies(result)
        }
    }

    override fun toggleFavorite(movie: Movie) {
        CoroutineScope(Dispatchers.IO).launch {
            toggleFavoriteUseCase(movie)
            //обновляем локально
            val index = movies.indexOfFirst { it.imdbID == movie.imdbID }
            if (index != -1) {
                val updatedMovie = movies[index].copy(isFavorite = movie.isFavorite)
                movies = movies.toMutableList().apply { this[index] = updatedMovie }
                withContext(Dispatchers.Main) {
                    view.showMovies(movies)
                }
            }
        }
    }

    override fun onMovieClicked(movie: Movie) {
        if (movie.plot.isNullOrEmpty()) {
            CoroutineScope(Dispatchers.Main).launch {
                val details = withContext(Dispatchers.IO) {
                    detailsUseCase(movie.imdbID)
                }
                if (details != null) {
                    val index = movies.indexOfFirst { it.imdbID == movie.imdbID }
                    if (index != -1) {
                        val updatedMovie = details.copy(isFavorite = movie.isFavorite)
                        movies = movies.toMutableList().apply { this[index] = updatedMovie }
                        view.showMovies(movies)
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        //очистка при уничтожении view
    }
}