package com.example.lab_week_13

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.lab_week_13.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.util.Calendar

class MovieViewModel(movieRepository: MovieRepository) : ViewModel() {

    val popularMovies: LiveData<List<Movie>> = movieRepository.fetchMovies()
        .map { popularMovies ->
            val currentYear = Calendar.getInstance().get(Calendar.YEAR).toString()
            popularMovies
                .filter { movie ->
                    movie.release_date?.startsWith(currentYear) == true
                }
                .sortedByDescending { it.popularity }
        }
        .catch { 
            emit(emptyList()) // Emit an empty list on error.
        }
        .asLiveData(Dispatchers.IO) // Convert the Flow to LiveData on a background thread.
}
