package com.bjdev.sceenly.features.tmdb.presentation.screens

import com.bjdev.sceenly.features.tmdb.domain.entities.Movie

data class TMDBUiState(
    val isLoading: Boolean = false,
    val data : List<Movie> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)
