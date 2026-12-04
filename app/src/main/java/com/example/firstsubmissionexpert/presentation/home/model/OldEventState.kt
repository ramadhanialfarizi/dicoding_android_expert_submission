package com.example.firstsubmissionexpert.presentation.home.model

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity

data class OldEventState(
    val message: String = "",
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val listEvents: List<EventDataEntity?>? = null
)
