package com.example.firstsubmissionexpert.presentation.detail.model

import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventDataEntity

data class DetailEventState(
    val message: String = "",
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val data: DetailEventDataEntity? = null,
)
