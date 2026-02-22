package com.application.animechannel.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.application.animechannel.domain.model.MainUiState
import com.application.animechannel.domain.repo.FetchAllAnimeRepo
import com.application.animechannel.service.ApiResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainScreenViewModel @Inject constructor(
    private val fetchAllAnimeRepo: FetchAllAnimeRepo
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        fetchAnime()
    }

    fun fetchAnime() {
        // Validation: Don't fetch if already loading or if we reached the end
        val currentState = _uiState.value
        if (currentState.isLoading || currentState.isPaginationLoading || !currentState.hasNextPage) {
            return
        }

        viewModelScope.launch {
            // Set loading state
            _uiState.update {
                it.copy(
                    isLoading = it.currentPage == 1,
                    isPaginationLoading = it.currentPage > 1
                )
            }

            when (val result = fetchAllAnimeRepo.getAllAnime(currentState.currentPage)) {

                is ApiResponse.Loading -> {
                    _uiState.update {
                        it.copy(
                            isLoading = it.currentPage == 1,
                            isPaginationLoading = it.currentPage > 1
                        )
                    }
                }

                is ApiResponse.Success -> {
                    val responseData = result.data
                    val newList = responseData.data ?: emptyList()
                    val pagination = responseData.pagination

                    _uiState.update { state ->
                        state.copy(
                            animeList = state.animeList + newList,
                            isLoading = false,
                            isPaginationLoading = false,
                            // Update pagination info from your AllAnimeResponse
                            currentPage = (pagination?.currentPage ?: state.currentPage) + 1,
                            hasNextPage = pagination?.hasNextPage ?: false,
                            lastVisiblePage = pagination?.lastVisiblePage,
                            errorMessage = null
                        )
                    }
                }
                is ApiResponse.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isPaginationLoading = false,
                            errorMessage = result.message
                        )
                    }
                }
            }
        }
    }

    fun retryFetchAnime() {
        _uiState.update {
            it.copy(
                isLoading = it.currentPage == 1,
                isPaginationLoading = it.currentPage > 1
            )
        }
        fetchAnime()
    }
}