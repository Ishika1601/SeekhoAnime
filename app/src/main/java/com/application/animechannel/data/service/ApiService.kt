package com.application.animechannel.data.service

import com.application.animechannel.data.model.AllAnimeResponse
import com.application.animechannel.data.model.AnimeMainCharacters
import com.application.animechannel.data.model.AnimeResponseById
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("top/anime")
    fun getAllAnime(
        @Query("page") page : Int
    ) : Call<AllAnimeResponse>

    @GET("anime/{animeId}")
    fun getAnimeOnId(
        @Path("animeId") animeId : Int
    ) : Call<AnimeResponseById>

    @GET("anime/{animeId}/characters")
    fun getAnimeCharacters(
        @Path("animeId") animeId : Int
    ) : Call<AnimeMainCharacters>
}