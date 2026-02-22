package com.application.animechannel.data.endpoint

import com.application.animechannel.data.BaseEndpoint
import com.application.animechannel.data.model.AnimeMainCharacters
import com.application.animechannel.data.service.ApiService
import com.application.animechannel.service.ApiResponse
import com.application.animechannel.service.executeWithResponse
import javax.inject.Inject

class FetchCharacterFromAnimeIdEndpoint @Inject constructor(
    private val service: ApiService
) : BaseEndpoint<AnimeMainCharacters>() {

    operator fun invoke(
        animeId : Int
    ): ApiResponse<AnimeMainCharacters> {
        call = service.getAnimeCharacters(animeId)
        return call.executeWithResponse()
    }

}