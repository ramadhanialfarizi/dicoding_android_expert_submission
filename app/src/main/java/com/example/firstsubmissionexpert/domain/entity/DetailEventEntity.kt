package com.example.firstsubmissionexpert.domain.entity

data class DetailEventEntity(
    val error: Boolean? = null,
    val message: String? = null,
    val data: DetailEventDataEntity?,
)

data class DetailEventDataEntity(
    val id: Int? = null,
    val name: String? = null,
    val summary: String? = null,
    val description: String? = null,
    val imageLogo: String? = null,
    val mediaCover: String? = null,
    val category: String? = null,
    val ownerName: String? = null,
    val cityName: String? = null,
    val quota: Int? = null,
    val registrants: Int? = null,
    val beginTime: String? = null,
    val endTime: String? = null,
    val link: String? = null
)
