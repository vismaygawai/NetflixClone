package com.vismay.domain.usecase

import com.vismay.domain.entity.Movies
import com.vismay.domain.gateway.NetflixGateway
import retrofit2.Response
import javax.inject.Inject

class NowPlayingUseCase  @Inject constructor(
    private val nextflixGateway: NetflixGateway,
) {

    suspend operator fun invoke(page: Int): Response<Movies> {
        return nextflixGateway.getNowPlayingMovies(page)
    }
}