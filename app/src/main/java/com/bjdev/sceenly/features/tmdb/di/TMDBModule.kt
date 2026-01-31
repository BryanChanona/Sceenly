package com.bjdev.sceenly.features.tmdb.di

import com.bjdev.sceenly.core.di.AppContainer
import com.bjdev.sceenly.features.tmdb.domain.usecases.GetMovieDetailUseCase
import com.bjdev.sceenly.features.tmdb.domain.usecases.GetTrendingMoviesUseCase
import com.bjdev.sceenly.features.tmdb.presentation.viewmodels.GetTrendingMoviesViewModel
import com.bjdev.sceenly.features.tmdb.presentation.viewmodels.GetTrendingMoviesViewModelFactory

class TMDBModule(
    private val appContainer: AppContainer
) {
    private fun provideGetTrendingMoviesUseCase(): GetTrendingMoviesUseCase{
        return GetTrendingMoviesUseCase(appContainer.tmdbRepository)
    }
    private fun provideGetMovieDetailUseCase(): GetMovieDetailUseCase{
        return GetMovieDetailUseCase(appContainer.tmdbRepository)
    }

    fun provideGetTrendingMoviesViewModelFactory(): GetTrendingMoviesViewModelFactory{
        return GetTrendingMoviesViewModelFactory(getTrendingMoviesUseCase = provideGetTrendingMoviesUseCase())
    }


}