package com.bjdev.sceenly.features.tmdb.presentation.viewmodels

import androidx.lifecycle.ViewModelProvider
import com.bjdev.sceenly.features.tmdb.domain.usecases.GetTrendingMoviesUseCase

class GetTrendingMoviesViewModelFactory(
    private val getTrendingMoviesUseCase: GetTrendingMoviesUseCase

): ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GetTrendingMoviesViewModel::class.java)) {
            return GetTrendingMoviesViewModel(getTrendingMoviesUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }


}