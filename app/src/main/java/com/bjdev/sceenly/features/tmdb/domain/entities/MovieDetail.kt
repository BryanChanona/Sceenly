package com.bjdev.sceenly.features.tmdb.domain.entities

data class MovieDetail(
    val id: Int,
    val title: String,
    val overview: String,
    val posterUrl: String?,
    val backdropUrl: String?,
    val releaseDate: String?,
    val rating: Double,
    val genres: List<Genre>,
    val runtime: Int?,
    val videos: List<Video>
)


