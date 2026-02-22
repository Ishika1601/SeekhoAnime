package com.application.animechannel.service

import com.application.animechannel.data.endpoint.FetchAllAnimeEndpoint
import com.application.animechannel.data.endpoint.FetchAnimeByIdEndpoint
import com.application.animechannel.data.endpoint.FetchCharacterFromAnimeIdEndpoint
import com.application.animechannel.data.repo.FetchAllAnimeRepoImpl
import com.application.animechannel.data.repo.FetchAnimeResponseByIdRepoImpl
import com.application.animechannel.data.service.ApiService
import com.application.animechannel.domain.repo.FetchAllAnimeRepo
import com.application.animechannel.domain.repo.FetchAnimeByIdRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import retrofit2.Retrofit

@Module
@InstallIn(ViewModelComponent::class)
object BoxPayApiModule {
    @ViewModelScoped
    @Provides
    fun provideBoxPayService(
        client: Retrofit
    ): ApiService =
        client.create(ApiService::class.java)

    @ViewModelScoped
    @Provides
    fun getAllAnime(
        fetchAllAnimeEndpoint: FetchAllAnimeEndpoint
    ): FetchAllAnimeRepo = FetchAllAnimeRepoImpl(fetchAllAnimeEndpoint)

    @ViewModelScoped
    @Provides
    fun getAnimeByID(
        fetchAnimeByIdEndpoint: FetchAnimeByIdEndpoint,
        fetchCharacterFromAnimeIdEndpoint: FetchCharacterFromAnimeIdEndpoint
    ): FetchAnimeByIdRepo = FetchAnimeResponseByIdRepoImpl(fetchAnimeByIdEndpoint, fetchCharacterFromAnimeIdEndpoint)
}