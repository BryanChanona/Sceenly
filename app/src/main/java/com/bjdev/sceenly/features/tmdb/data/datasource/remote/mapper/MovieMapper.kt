package com.bjdev.sceenly.features.tmdb.data.datasource.remote.mapper

import com.bjdev.sceenly.features.tmdb.data.datasource.remote.model.GenreDto
import com.bjdev.sceenly.features.tmdb.data.datasource.remote.model.MovieDetailDto
import com.bjdev.sceenly.features.tmdb.data.datasource.remote.model.MovieDto
import com.bjdev.sceenly.features.tmdb.data.datasource.remote.model.VideoDto
import com.bjdev.sceenly.features.tmdb.domain.entities.Genre
import com.bjdev.sceenly.features.tmdb.domain.entities.Movie
import com.bjdev.sceenly.features.tmdb.domain.entities.MovieDetail
import com.bjdev.sceenly.features.tmdb.domain.entities.Video


private const val IMAGE_BASE = "https://image.tmdb.org/t/p/w500"

fun MovieDto.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        posterUrl = poster_path?.let { IMAGE_BASE + it },
        backdropUrl = backdrop_path?.let { IMAGE_BASE + it },
        releaseDate = release_date,
        rating = vote_average.toDouble()
    )
}

fun MovieDetailDto.toDomain(): MovieDetail {
    return MovieDetail(
        id = id,
        title = title,
        overview = overview,
        posterUrl = poster_path?.let { IMAGE_BASE + it },
        backdropUrl = backdrop_path?.let { IMAGE_BASE + it },
        releaseDate = release_date,
        rating = vote_average.toDouble(),
        genres = genres.map { it.toDomain() },
        runtime = runtime,
        videos = videos?.results?.map { it.toDomain() } ?: emptyList()
    )
}

fun GenreDto.toDomain(): Genre{
    return Genre(
        id = this.id,
        name = this.name
    )
}
fun VideoDto.toDomain(): Video {
    return Video(
        name = this.name,
        key = this.key,
        type = this.type
    )
}


