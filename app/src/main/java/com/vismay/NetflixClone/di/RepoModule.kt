package com.vismay.netflixclone.di

import com.vismay.data.NextflixRepository
import com.vismay.domain.gateway.NetflixGateway
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepoModule {

    @Provides
    @Singleton
    fun provideNextflixGateway(
        nextflixRepository: NextflixRepository
    ): NetflixGateway = nextflixRepository
}