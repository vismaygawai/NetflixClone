package com.vismay.data

import com.vismay.data.remote.RemoteDataSource
import com.vismay.domain.entity.Movies
import com.vismay.domain.gateway.NetflixGateway
import retrofit2.Response
import javax.inject.Inject

class NetflixRepository @Inject constructor(
    private val remoteDataSource: RemoteDataSource
): NetflixGateway {

    override suspend fun getPopularMovies(page: Int): Response<Movies> {
        return remoteDataSource.getPopularMovies(page)
    }

    override suspend fun getNowPlayingMovies(page: Int): Response<Movies> {
        return remoteDataSource.getNowPlaying(page)
    }

    override suspend fun getUpcomingMovies(page: Int): Response<Movies> {
        return remoteDataSource.getUpcoming(page)
    }

}