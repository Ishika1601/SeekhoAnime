package com.application.animechannel.data.model

import com.google.gson.annotations.SerializedName

data class AnimeResponse(
    @SerializedName("mal_id")
    val animeId : Int?,
    val url : String?,
    val images : Images?,
    val trailer : Trailer?,
    val approved : Boolean?,
    val title : String?,
    @SerializedName("title_english")
    val titleEnglish : String?,
    @SerializedName("title_japanese")
    val titleJapanese : String?,
    val type : String?,
    val source : String?,
    val episodes : Int?,
    val status : String?,
    val airing : Boolean?,
    val duration : String?,
    val rating : String?,
    val score: Float?,
    val rank : Int?,
    val synopsis : String?,
    val year : Int?,
    val season : String?,
    val genres : List<Genre>?
) {
    data class Images(
        val jpg : ImageUrl?,
        val webp : ImageUrl?
    )

    data class ImageUrl(
        @SerializedName("image_url")
        val imageUrl : String?,
        @SerializedName("small_image_url")
        val smallImageUrl : String?,
        @SerializedName("large_image_url")
        val largeImageUrl : String?
    )

    data class Trailer (
        @SerializedName("embed_url")
        val embedUrl : String?
    )

    data class Genre(
        @SerializedName("mal_id")
        val genreId : Int?,
        val type : String?,
        val name : String?,
        val url : String?
    )
}

data class AnimeResponseById(
    val data : AnimeResponse?
)