package com.example.filmsmvc.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.filmsmvc.R
import com.example.filmsmvc.databinding.ItemMovieBinding
import com.example.filmsmvc.model.Movie

class MovieAdapter(
    private val onItemClick: (Movie) -> Unit,
    private val onFavoriteClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    private var movies: List<Movie> = emptyList()

    fun submitList(newMovies: List<Movie>) {
        movies = newMovies
        notifyDataSetChanged()
    }

    inner class MovieViewHolder(val binding: ItemMovieBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movies[position]
        holder.binding.apply {
            textTitle.text = movie.title
            textYear.text = movie.year ?: "Год неизвестен"

            //если есть рейтинг из деталей показываем его
            textRating.text = if (!movie.rating.isNullOrEmpty()) "★ ${movie.rating}" else ""

            //заглушка если постера нет.
            val posterUrl = if (movie.poster != "N/A") movie.poster else null
            imagePoster.load(posterUrl) {
                placeholder(R.drawable.ic_launcher_foreground)
                error(R.drawable.ic_launcher_foreground)
            }

            buttonFavorite.setImageResource(
                if (movie.isFavorite) android.R.drawable.btn_star_big_on
                else android.R.drawable.btn_star_big_off
            )

            root.setOnClickListener { onItemClick(movie) }
            buttonFavorite.setOnClickListener { onFavoriteClick(movie) }
        }
    }

    override fun getItemCount() = movies.size
}