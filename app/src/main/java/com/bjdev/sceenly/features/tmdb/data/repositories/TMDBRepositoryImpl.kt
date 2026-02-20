package com.bjdev.sceenly.features.tmdb.data.repositories

import com.bjdev.sceenly.features.tmdb.data.datasource.remote.api.TMDBApi
import com.bjdev.sceenly.features.tmdb.data.datasource.remote.mapper.toDomain
import com.bjdev.sceenly.features.tmdb.domain.repositories.TMDBRepository
import com.bjdev.sceenly.features.tmdb.domain.entities.Movie
import com.bjdev.sceenly.features.tmdb.domain.entities.MovieDetail
import javax.inject.Inject

class TMDBRepositoryImpl @Inject constructor(
    private val api : TMDBApi
): TMDBRepository{
    override suspend fun getTrendingMovies(): List<Movie>{
        val response = api.getTrendingMovies()
        return response.results.map { it.toDomain() }
    }

    override suspend fun getMovieDetails(movieId: Int): MovieDetail {
        val response = api.getMoviesDetail(movieId)
        return response.toDomain()
    }
}