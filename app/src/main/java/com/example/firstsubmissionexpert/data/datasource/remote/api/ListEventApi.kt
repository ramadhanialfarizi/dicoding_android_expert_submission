package com.example.firstsubmissionexpert.data.datasource.remote.api

import com.example.firstsubmissionexpert.data.dto.ListEventResponse
import com.example.firstsubmissionexpert.utils.Endpoint
import retrofit2.http.GET
import retrofit2.http.Query

interface ListEventApi {
    @GET(Endpoint.GET_ALL_EVENT)
    suspend fun getListEvent(
        @Query("active")
        active: Int,

        @Query("q")
        q: String
    ): ListEventResponse
}