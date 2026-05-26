package com.vismay.domain.gateway

import com.vismay.domain.entity.Movies
import retrofit2.Response

interface NetflixGateway {
    suspend fun getPopularMovies(page: Int): Response<Movies>
    suspend fun getNowPlayingMovies(page: Int): Response<Movies>
    suspend fun getUpcomingMovies(page: Int): Response<Movies>
}