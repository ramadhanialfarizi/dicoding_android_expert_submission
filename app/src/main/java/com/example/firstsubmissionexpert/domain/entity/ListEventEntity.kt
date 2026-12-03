package com.example.firstsubmissionexpert.domain.entity

data class ListEventEntity(
    val error: Boolean? = null,
    val message: String? = null,
    val listEvents: List<EventDataEntity?>? = null
)
