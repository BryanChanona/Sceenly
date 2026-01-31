package com.bjdev.sceenly.features.tmdb.domain.repositories

import com.bjdev.sceenly.features.tmdb.domain.entities.Movie
import com.bjdev.sceenly.features.tmdb.domain.entities.MovieDetail

interface TMDBRepository {
    suspend fun getTrendingMovies():List<Movie>
    suspend fun getMovieDetails(movieId: Int): MovieDetail
}
