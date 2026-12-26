package com.example.firstsubmissionexpert.data.datasource.remote.api

import com.example.firstsubmissionexpert.data.dto.DetailEventResponse
import com.example.firstsubmissionexpert.utils.Endpoint
import retrofit2.http.GET
import retrofit2.http.Path

interface DetailEventApi {
    @GET(Endpoint.DETAIL_EVENT)
    suspend fun getDetailEvent(
        @Path("id") id: Int
    ): DetailEventResponse
}