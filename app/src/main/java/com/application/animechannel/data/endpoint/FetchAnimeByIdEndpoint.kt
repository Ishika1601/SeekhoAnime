package com.application.animechannel.data.endpoint

import com.application.animechannel.data.BaseEndpoint
import com.application.animechannel.data.model.AnimeResponseById
import com.application.animechannel.data.service.ApiService
import com.application.animechannel.service.ApiResponse
import com.application.animechannel.service.executeWithResponse
import javax.inject.Inject

class FetchAnimeByIdEndpoint @Inject constructor(
    private val service: ApiService
) : BaseEndpoint<AnimeResponseById>() {

    operator fun invoke(
        animeId : Int
    ): ApiResponse<AnimeResponseById> {
        call = service.getAnimeOnId(animeId)
        return call.executeWithResponse()
    }

}