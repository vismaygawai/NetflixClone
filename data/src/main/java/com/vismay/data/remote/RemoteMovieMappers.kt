package com.vismay.data.remote

import com.vismay.data.remote.response.Movie
import com.vismay.data.remote.response.MoviesResponse
import com.vismay.domain.entity.*
import retrofit2.Response

/**
 * Created by tfakioglu on 14.December.2021
 */
fun Response<MoviesResponse>.asMovies(): Response<Movies> = Response.success(body()?.let {
    Movies(
        results = it.results.map { movies -> movies.asMovie() },
        currentPage = 1,
        totalPages = it.totalPages,
    )
})

fun Movie.asMovie() = NetworkMovie(
    id = id,
    title = title,
    overview = overview,
    posterPath = posterPath,
    voteAverage = voteAverage,
)