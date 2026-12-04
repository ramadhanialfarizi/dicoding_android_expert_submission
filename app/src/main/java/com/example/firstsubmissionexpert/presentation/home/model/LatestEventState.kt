package com.example.firstsubmissionexpert.presentation.home.model

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity

data class LatestEventState(
    val error: Boolean? = null,
    val message: String? = null,
    val listEvents: List<EventDataEntity?>? = null
)
