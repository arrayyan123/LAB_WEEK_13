package com.example.lab_week_13

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.lab_week_13.databinding.ActivityMainBinding
import com.example.lab_week_13.model.Movie

class MainActivity : AppCompatActivity() {

    private val movieViewModel: MovieViewModel by viewModels {
        MovieViewModelFactory((application as MovieApplication).movieRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding: ActivityMainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        // We still use binding for the lifecycle owner
        binding.lifecycleOwner = this

        val movieAdapter = MovieAdapter(object : MovieAdapter.MovieClickListener {
            override fun onMovieClick(movie: Movie) {
                val intent = Intent(this@MainActivity, DetailsActivity::class.java).apply {
                    putExtra(DetailsActivity.EXTRA_TITLE, movie.title)
                    putExtra(DetailsActivity.EXTRA_RELEASE, movie.release_date)
                    putExtra(DetailsActivity.EXTRA_OVERVIEW, movie.overview)
                    putExtra(DetailsActivity.EXTRA_POSTER, movie.poster_path)
                }
                startActivity(intent)
            }
        })

        binding.movieList.adapter = movieAdapter

        // Observe LiveData and submit the list to the adapter
        movieViewModel.popularMovies.observe(this) { movies ->
            movieAdapter.addMovies(movies)
        }
    }
}

class MovieViewModelFactory(private val movieRepository: MovieRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MovieViewModel::class.java)) {
            return MovieViewModel(movieRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}