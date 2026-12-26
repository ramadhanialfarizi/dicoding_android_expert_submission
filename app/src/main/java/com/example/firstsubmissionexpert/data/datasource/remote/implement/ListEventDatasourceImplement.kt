package com.example.firstsubmissionexpert.data.datasource.remote.implement

import android.util.Log
import com.example.core.BuildConfig
import com.example.firstsubmissionexpert.data.datasource.remote.api.ListEventApi
import com.example.firstsubmissionexpert.data.datasource.remote.ListEventDatasource
import com.example.firstsubmissionexpert.data.dto.ListEventResponse
import retrofit2.HttpException

class ListEventDatasourceImplement(private val listEventApi: ListEventApi) : ListEventDatasource {
    override suspend fun getEventList(
        active: Int,
        search: String
    ): ListEventResponse {
        try {
            val response = listEventApi.getListEvent(
                active = active,
                q = search
            )

            if(BuildConfig.DEBUG) {
                Log.d(TAG, "RESPONSE: $response")
            }

            return response
        } catch (e: HttpException) {
            val statusCode = e.code()
            Log.d(TAG, "status code: $statusCode")
            Log.d(TAG, "Error message: ${e.message}")

            throw e
        } catch (e: Exception) {
            Log.d(TAG, "Error: $e")
            throw e
        }
    }

    companion object {
        private const val TAG = "ListEventDatasourceImplement"
    }
}