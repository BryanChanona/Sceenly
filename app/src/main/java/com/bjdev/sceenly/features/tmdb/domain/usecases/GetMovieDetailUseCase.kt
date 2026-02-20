package com.bjdev.sceenly.features.tmdb.domain.usecases
import com.bjdev.sceenly.features.tmdb.domain.entities.MovieDetail

import com.bjdev.sceenly.features.tmdb.domain.repositories.TMDBRepository
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(
    private val repository: TMDBRepository) {
    suspend operator fun invoke(movieId: Int):Result<MovieDetail>{
        return try {
            val movie = repository.getMovieDetails(movieId)
            if (movie != null){
                Result.success(movie)
            }else{
                Result.failure(Exception("No se encontró la pelicula"))
            }
        }catch (e: Exception){
            Result.failure(e)
        }
    }
}