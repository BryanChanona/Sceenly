package com.bjdev.sceenly.features.tmdb.domain.entities
//Dominio para consumir la api de TMDB
data class Movie(
    val id: Int,
    val title: String,
    val posterUrl: String?,
    val backdropUrl: String?,
    val releaseDate: String?,
    val rating: Double
)

