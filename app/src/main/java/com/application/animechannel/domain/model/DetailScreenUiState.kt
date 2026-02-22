package com.application.animechannel.domain.model

import com.application.animechannel.data.model.AnimeMainCharacters
import com.application.animechannel.data.model.AnimeResponse

data class DetailUiState(
    val isLoading: Boolean = false,
    val anime: AnimeResponse? = null, // Your detail model
    val characters: List<AnimeMainCharacters.Data> = emptyList(),   // Your character model
    val errorMessage: String? = null
)