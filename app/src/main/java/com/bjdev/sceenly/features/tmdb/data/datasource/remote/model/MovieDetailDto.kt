package com.bjdev.sceenly.features.tmdb.data.datasource.remote.model

data class MovieDetailDto(
    val id: Int,
    val title: String,
    val overview: String,
    val poster_path: String?,
    val backdrop_path: String?,
    val release_date: String?,
    val vote_average: Double,
    val genres: List<GenreDto>,
    val runtime: Int?,
    val videos: VideosResponse?
)


data class GenreDto(
    val id: Int,
    val name: String
)