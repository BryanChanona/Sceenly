package com.bjdev.sceenly.features.tmdb.data.datasource.remote.model

import com.bjdev.sceenly.features.tmdb.domain.entities.Movie

data class TrendingMoviesResponse(
    val results: List<MovieDto>
)
data class MovieDto(
    val id: Int,
    val title: String,
    val poster_path: String?,
    val backdrop_path: String?,
    val release_date: String?,
    val vote_average: Double
)

