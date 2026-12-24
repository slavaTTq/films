package com.example.filmsmvc.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.filmsmvc.model.Movie
import com.example.filmsmvc.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    private val searchUseCase: SearchMoviesUseCase,
    private val detailsUseCase: GetMovieDetailsUseCase,
    private val favoritesUseCase: GetFavoritesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> = _movies

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    //Обработка кнопки поиск.
    fun searchMovies(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = searchUseCase(query)
            _movies.value = result
            _isLoading.value = false
        }
    }

    //загрузка избранного
    fun loadFavorites() {
        viewModelScope.launch {
            _movies.value = favoritesUseCase()
        }
    }

    //клик по фильму в списке
    fun onMovieClicked(movie: Movie) {
        //если у фильма еще нет описания загружаем детали.
        if (movie.plot.isNullOrEmpty()) {
            viewModelScope.launch {
                val details = detailsUseCase(movie.imdbID)
                if (details != null) {
                    //обновляем текущий список чтобы добавить плот и рейтинг
                    val currentList = _movies.value.orEmpty().toMutableList()
                    val index = currentList.indexOfFirst { it.imdbID == movie.imdbID }
                    if (index != -1) {
                        currentList[index] = details.copy(isFavorite = movie.isFavorite)
                        _movies.value = currentList
                    }
                }
            }
        }
    }

    //Обработка кнопки лайк
    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            toggleFavoriteUseCase(movie)
            //Обновляем UI локально, чтобы не перезагружать весь список
            val currentList = _movies.value.orEmpty().toMutableList()
            val index = currentList.indexOfFirst { it.imdbID == movie.imdbID }
            if (index != -1) {
                currentList[index].isFavorite = movie.isFavorite
                _movies.value = currentList
            }
        }
    }
}