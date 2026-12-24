package com.example.filmsmvc.presenter

import com.example.filmsmvc.model.Movie

//интерфейс для View (Fragment)
interface MovieContract {
    interface View {
        fun showMovies(movies: List<Movie>)
        fun showLoading()
        fun hideLoading()
    }

    //интерфейс для Presenter
    interface Presenter {
        fun searchMovies(query: String)
        fun loadFavorites()
        fun toggleFavorite(movie: Movie)
        fun onMovieClicked(movie: Movie)
        fun onDestroy()
    }
}