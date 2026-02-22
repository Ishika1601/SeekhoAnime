package com.application.animechannel.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.application.animechannel.domain.model.DetailUiState
import com.application.animechannel.domain.repo.FetchAnimeByIdRepo
import com.application.animechannel.service.ApiResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AnimeDetailsViewModel @Inject constructor(
    private val fetchAnimeByIdRepo: FetchAnimeByIdRepo
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun loadAnimeDetails(animeId: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            // Fetch both API calls in parallel
            val detailDeferred = async { fetchAnimeByIdRepo.getAnimeById(animeId) }
            val charactersDeferred = async { fetchAnimeByIdRepo.getMainCharactersFromAnimeId(animeId) }

            val detailResult = detailDeferred.await()
            val charResult = charactersDeferred.await()

            if (detailResult is ApiResponse.Success && charResult is ApiResponse.Success) {
                _uiState.update { it.copy(
                    isLoading = false,
                    anime = detailResult.data.data, // Adjust based on your DTO
                    characters = charResult.data.data?.filter { it.role == "Main" } ?: emptyList(),
                    errorMessage = null
                ) }
            } else {
                _uiState.update { it.copy(
                    isLoading = false,
                    errorMessage = "Failed to load details"
                ) }
            }
        }
    }

    fun retryFetchAnime(animeId: Int) {
        _uiState.update { it.copy(isLoading = true) }
        loadAnimeDetails(animeId = animeId)
    }
}