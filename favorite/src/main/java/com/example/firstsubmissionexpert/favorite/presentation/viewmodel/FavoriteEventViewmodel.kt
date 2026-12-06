package com.example.firstsubmissionexpert.favorite.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstsubmissionexpert.favorite.domain.usecase.FavoriteUsecase
import com.example.firstsubmissionexpert.favorite.presentation.model.FavoriteState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update

class FavoriteEventViewmodel(private val favoriteUsecase: FavoriteUsecase) : ViewModel() {
    private val _favoriteEventState = MutableStateFlow(FavoriteState())
    val favoriteEventState: StateFlow<FavoriteState> = _favoriteEventState.asStateFlow()

    private var favoriteJob: Job? = null

    init {
        getFavoriteData()
    }

    fun getFavoriteData() {
        favoriteJob?.cancel()
        favoriteJob = favoriteUsecase.getAllFavorite()
            .flowOn(Dispatchers.IO)
            .onStart {
                _favoriteEventState.update { it.copy(isLoading = true) }
            }
            .onEach { data ->
                if (data.isNotEmpty()) {
                    _favoriteEventState.update {
                        it.copy(
                            isLoading = false,
                            data = data,
                            isError = false,
                            message = "",
                        )
                    }
                } else {
                    _favoriteEventState.update {
                        it.copy(
                            isLoading = false,
                            isError = true,
                            data = emptyList(),
                            message = "You have no favorites yet",
                        )
                    }
                }
            }
            .catch { e ->
                _favoriteEventState.update {
                    it.copy(
                        isLoading = false,
                        isError = true,
                        message = e.message.toString(),
                    )
                }
            }
            .launchIn(viewModelScope)
    }
}