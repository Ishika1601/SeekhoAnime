package com.application.animechannel.data.endpoint

import com.application.animechannel.data.BaseEndpoint
import com.application.animechannel.data.model.AllAnimeResponse
import com.application.animechannel.data.service.ApiService
import com.application.animechannel.service.ApiResponse
import com.application.animechannel.service.executeWithResponse
import javax.inject.Inject

class FetchAllAnimeEndpoint @Inject constructor(
    private val service: ApiService
) : BaseEndpoint<AllAnimeResponse>() {

    operator fun invoke(
        page : Int
    ): ApiResponse<AllAnimeResponse> {
        call = service.getAllAnime(page)
        return call.executeWithResponse()
    }

}