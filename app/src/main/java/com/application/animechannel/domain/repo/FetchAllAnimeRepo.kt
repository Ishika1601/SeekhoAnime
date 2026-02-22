package com.application.animechannel.domain.repo

import com.application.animechannel.data.model.AllAnimeResponse
import com.application.animechannel.domain.BaseRepo
import com.application.animechannel.service.ApiResponse

interface FetchAllAnimeRepo : BaseRepo {

    suspend fun getAllAnime(
        page : Int
    ): ApiResponse<AllAnimeResponse>
}