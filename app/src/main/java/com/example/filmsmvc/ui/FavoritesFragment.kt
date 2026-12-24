package com.example.filmsmvc.ui

import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.filmsmvc.R
import com.example.filmsmvc.databinding.FragmentSearchBinding
import com.example.filmsmvc.model.Movie
import com.example.filmsmvc.presenter.MovieContract
import com.example.filmsmvc.presenter.MoviePresenter
import com.example.filmsmvc.usecase.*
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class FavoritesFragment : Fragment(R.layout.fragment_search), MovieContract.View {

    @Inject
    lateinit var searchUseCase: SearchMoviesUseCase

    @Inject
    lateinit var detailsUseCase: GetMovieDetailsUseCase

    @Inject
    lateinit var favoritesUseCase: GetFavoritesUseCase

    @Inject
    lateinit var toggleFavoriteUseCase: ToggleFavoriteUseCase

    private lateinit var binding: FragmentSearchBinding
    private lateinit var adapter: MovieAdapter
    private lateinit var presenter: MoviePresenter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentSearchBinding.bind(view)

        //скрываем поиск, т.к. тут только избранное
        binding.editTextSearch.visibility = View.GONE
        binding.buttonSearch.visibility = View.GONE

        //создаём presenter
        presenter = MoviePresenter(
            this,
            searchUseCase,
            detailsUseCase,
            favoritesUseCase,
            toggleFavoriteUseCase
        )

        setupRecyclerView()

        //загружаем избранное при открытии
        presenter.loadFavorites()
    }

    private fun setupRecyclerView() {
        adapter = MovieAdapter(
            onItemClick = { movie -> presenter.onMovieClicked(movie) },
            onFavoriteClick = { movie -> presenter.toggleFavorite(movie) }
        )
        binding.recyclerView.adapter = adapter

        //т11 адаптивный дизайн
        val orientation = resources.configuration.orientation
        if (orientation == Configuration.ORIENTATION_LANDSCAPE) {
            binding.recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        } else {
            binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        }
    }

    //реализация методов View
    override fun showMovies(movies: List<Movie>) {
        adapter.submitList(movies)
    }

    override fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
    }

    override fun hideLoading() {
        binding.progressBar.visibility = View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.onDestroy()
    }
}