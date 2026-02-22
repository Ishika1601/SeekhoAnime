package com.application.animechannel.data.repo

import com.application.animechannel.data.endpoint.FetchAnimeByIdEndpoint
import com.application.animechannel.data.endpoint.FetchCharacterFromAnimeIdEndpoint
import com.application.animechannel.data.model.AnimeMainCharacters
import com.application.animechannel.data.model.AnimeResponseById
import com.application.animechannel.domain.repo.FetchAnimeByIdRepo
import com.application.animechannel.service.ApiResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FetchAnimeResponseByIdRepoImpl @Inject constructor(
    private val fetchAnimeByIdEndpoint: FetchAnimeByIdEndpoint,
    private val fetchCharacterFromAnimeIdEndpoint: FetchCharacterFromAnimeIdEndpoint
) : FetchAnimeByIdRepo {
    override suspend fun getAnimeById(
        animeId : Int
    ): ApiResponse<AnimeResponseById> =
        withContext(Dispatchers.IO) {
            fetchAnimeByIdEndpoint.invoke(animeId)
        }

    override suspend fun getMainCharactersFromAnimeId(
        animeId: Int
    ): ApiResponse<AnimeMainCharacters> =
        withContext(Dispatchers.IO) {
            fetchCharacterFromAnimeIdEndpoint.invoke(animeId)
        }

    override fun cancelAll() {
        fetchAnimeByIdEndpoint.cancel()
        fetchCharacterFromAnimeIdEndpoint.cancel()
    }

}