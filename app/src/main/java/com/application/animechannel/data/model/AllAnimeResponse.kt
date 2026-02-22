package com.application.animechannel.data.model

import com.google.gson.annotations.SerializedName

data class AllAnimeResponse(
    val pagination : Pagination?,
    val data : List<AnimeResponse>?
) {
    data class Pagination(
        @SerializedName("last_visible_page")
        val lastVisiblePage : Int?,
        @SerializedName("has_next_page")
        val hasNextPage : Boolean?,
        @SerializedName("current_page")
        val currentPage : Int?,
        val items : Items?
    )

    data class Items(
        val count : Int?,
        val total : Int?,
        @SerializedName("per_page")
        val perPageItem : Int?
    )

}