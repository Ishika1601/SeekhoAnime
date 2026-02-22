package com.application.animechannel.domain.repo

import com.application.animechannel.data.model.AnimeMainCharacters
import com.application.animechannel.data.model.AnimeResponseById
import com.application.animechannel.domain.BaseRepo
import com.application.animechannel.service.ApiResponse

interface FetchAnimeByIdRepo : BaseRepo {

    suspend fun getAnimeById(
        animeId : Int
    ): ApiResponse<AnimeResponseById>

    suspend fun getMainCharactersFromAnimeId(
        animeId : Int
    ): ApiResponse<AnimeMainCharacters>
}