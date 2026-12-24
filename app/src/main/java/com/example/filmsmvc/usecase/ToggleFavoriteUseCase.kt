package com.example.filmsmvc.usecase

import com.example.filmsmvc.data.MovieRepository
import com.example.filmsmvc.model.Movie
import javax.inject.Inject

//юзкейс переключения лайка
class ToggleFavoriteUseCase @Inject constructor(private val repository: MovieRepository) {
    suspend operator fun invoke(movie: Movie) = repository.toggleFavorite(movie)
}