package com.application.animechannel.data.repo

import com.application.animechannel.data.endpoint.FetchAllAnimeEndpoint
import com.application.animechannel.data.model.AllAnimeResponse
import com.application.animechannel.domain.repo.FetchAllAnimeRepo
import com.application.animechannel.service.ApiResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FetchAllAnimeRepoImpl @Inject constructor(
    private val fetchAllAnimeEndpoint: FetchAllAnimeEndpoint
) : FetchAllAnimeRepo {
    override suspend fun getAllAnime(
        page : Int
    ): ApiResponse<AllAnimeResponse> =
        withContext(Dispatchers.IO) {
            fetchAllAnimeEndpoint.invoke(page)
        }

    override fun cancelAll() {
        fetchAllAnimeEndpoint.cancel()
    }

}