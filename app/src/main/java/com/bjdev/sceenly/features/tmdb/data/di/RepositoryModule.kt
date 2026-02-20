package com.bjdev.sceenly.features.tmdb.data.di

import com.bjdev.sceenly.features.tmdb.data.repositories.TMDBRepositoryImpl
import com.bjdev.sceenly.features.tmdb.domain.repositories.TMDBRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule{
    @Binds
    abstract fun bindTMDBRepository(
        tmdbRepositoryImpl: TMDBRepositoryImpl
    ): TMDBRepository

}