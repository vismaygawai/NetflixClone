package com.vismay.domain.usecase

import com.vismay.domain.entity.Movies
import com.vismay.domain.gateway.NetflixGateway
import com.vismay.domain.util.DataPlaceholder
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.notNullValue
import org.hamcrest.MatcherAssert.assertThat
import org.mockito.Mock
import retrofit2.Response

abstract class AbstractUseCaseTest {

    protected val page = 1
    protected val dummyResponse = Response.success(DataPlaceholder.movies)

    @Mock
    protected lateinit var netflixGateway: NetflixGateway

    protected fun assertResponse(response: Response<Movies>) {
        assertThat(response.code(), `is`(dummyResponse.code()))
        assertThat(response.body(), notNullValue())
        assertThat(response.body(), `is`(DataPlaceholder.movies))
    }
}