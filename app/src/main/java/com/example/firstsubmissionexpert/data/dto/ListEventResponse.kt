package com.example.firstsubmissionexpert.data.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ListEventResponse(
    @Json(name = "error")
    val error: Boolean? = null,

    @Json(name = "message")
    val message: String? = null,

    @Json(name = "listEvents")
    val listEvents: List<ListEventsItem?>? = null
)

@JsonClass(generateAdapter = true)
data class ListEventsItem(
    @Json(name = "id")
    val id: Int? = null,

    @Json(name = "name")
    val name: String? = null,

    @Json(name = "summary")
    val summary: String? = null,

    @Json(name = "description")
    val description: String? = null,

    @Json(name = "imageLogo")
    val imageLogo: String? = null,

    @Json(name = "mediaCover")
    val mediaCover: String? = null,

    @Json(name = "category")
    val category: String? = null,

    @Json(name = "ownerName")
    val ownerName: String? = null,

    @Json(name = "cityName")
    val cityName: String? = null,

    @Json(name = "quota")
    val quota: Int? = null,

    @Json(name = "registrants")
    val registrants: Int? = null,

    @Json(name = "beginTime")
    val beginTime: String? = null,

    @Json(name = "endTime")
    val endTime: String? = null,

    @Json(name = "link")
    val link: String? = null
)

