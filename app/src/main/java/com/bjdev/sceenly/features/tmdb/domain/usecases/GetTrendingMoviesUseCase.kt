package com.bjdev.sceenly.features.tmdb.domain.usecases

import com.bjdev.sceenly.features.tmdb.domain.entities.Movie
import com.bjdev.sceenly.features.tmdb.domain.repositories.TMDBRepository
import javax.inject.Inject

class GetTrendingMoviesUseCase @Inject constructor(
    private val repository : TMDBRepository)  {

    suspend operator fun invoke():Result<List<Movie>>{
        return try{
            val data = repository.getTrendingMovies()
            if (data.isNotEmpty()){
                Result.success(data)
            }else{
                Result.failure(Exception("No se encontraron datos"))
            }
        }catch (e: Exception){
            Result.failure(e)
        }
    }
}