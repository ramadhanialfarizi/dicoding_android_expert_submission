package com.example.firstsubmissionexpert.favorite.presentation.model

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity

data class FavoriteState(
    val message: String = "",
    val data: List<EventDataEntity>? = null,
    val isLoading: Boolean = false,
    val isError: Boolean = false,
)
