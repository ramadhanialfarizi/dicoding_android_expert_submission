package com.example.firstsubmissionexpert.domain.entity.detail

data class DetailEventEntity(
    val error: Boolean? = null,
    val message: String? = null,
    val data: DetailEventDataEntity?,
)
