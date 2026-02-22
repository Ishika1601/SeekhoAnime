package com.application.animechannel.domain.model

import com.application.animechannel.data.model.AnimeResponse

data class MainUiState(
    val animeList: List<AnimeResponse> = emptyList(),
    val isLoading: Boolean = false,
    val isPaginationLoading: Boolean = false,
    val errorMessage: String? = null,

    // Pagination tracking based on your model
    val currentPage: Int = 1,
    val hasNextPage: Boolean = true,
    val lastVisiblePage: Int? = null
)