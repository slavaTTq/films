package com.example.filmsmvc.usecase

import com.example.filmsmvc.data.MovieRepository
import javax.inject.Inject

//юзкейс избранного
class GetFavoritesUseCase @Inject constructor(private val repository: MovieRepository) {
    suspend operator fun invoke() = repository.getFavorites()
}