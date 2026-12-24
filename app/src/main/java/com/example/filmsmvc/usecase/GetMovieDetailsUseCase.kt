package com.example.filmsmvc.usecase

import com.example.filmsmvc.data.MovieRepository
import javax.inject.Inject

//юзкейс деталей
class GetMovieDetailsUseCase @Inject constructor(private val repository: MovieRepository) {
    suspend operator fun invoke(imdbID: String) = repository.getMovieDetails(imdbID)
}