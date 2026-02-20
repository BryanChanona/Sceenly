package com.bjdev.sceenly.features.tmdb.data.datasource.remote.api

import com.bjdev.sceenly.features.tmdb.data.datasource.remote.model.MovieDetailDto
import com.bjdev.sceenly.features.tmdb.data.datasource.remote.model.TrendingMoviesResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface TMDBApi {
    @GET("trending/movie/day")
    suspend fun getTrendingMovies(): TrendingMoviesResponse
    @GET("movie/{movie_id}?append_to_response=videos")
    suspend fun getMoviesDetail(
        @Path("movie_id") movieId: Int
    ): MovieDetailDto


}