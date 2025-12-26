package com.example.lab_week_13

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class MovieWorker(
   appContext: Context, params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val movieRepository = (applicationContext as MovieApplication).movieRepository
        
        return try {
            movieRepository.fetchMoviesFromNetwork()
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}