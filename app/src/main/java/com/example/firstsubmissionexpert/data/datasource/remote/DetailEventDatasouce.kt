package com.example.firstsubmissionexpert.data.datasource.remote

import com.example.firstsubmissionexpert.data.dto.DetailEventResponse

interface DetailEventDatasouce {
    suspend fun getEventDetail(eventId: Int): DetailEventResponse
}