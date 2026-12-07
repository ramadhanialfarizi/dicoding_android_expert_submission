package com.example.firstsubmissionexpert.data.datasource.remote

import com.example.firstsubmissionexpert.data.dto.ListEventResponse

interface ListEventDatasource {
    suspend fun getEventList(active: Int, search: String = ""): ListEventResponse
}