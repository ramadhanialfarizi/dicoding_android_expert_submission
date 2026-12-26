package com.example.firstsubmissionexpert.data.datasource.remote.implement

import android.util.Log
import com.example.core.BuildConfig
import com.example.firstsubmissionexpert.data.datasource.remote.api.DetailEventApi
import com.example.firstsubmissionexpert.data.datasource.remote.DetailEventDatasouce
import com.example.firstsubmissionexpert.data.dto.DetailEventResponse
import retrofit2.HttpException

class DetailEventDatasourceImplement(private val detailEventApi: DetailEventApi): DetailEventDatasouce {
    override suspend fun getEventDetail(eventId: Int): DetailEventResponse {
        try {
            val response = detailEventApi.getDetailEvent(
                id = eventId
            )

            if(BuildConfig.DEBUG) {
                Log.d(TAG, "RESPONSE: $response")
            }

            return response
        } catch (e: HttpException) {
            val statusCode = e.code()

            if(BuildConfig.DEBUG){
                Log.d(TAG, "status code: $statusCode")
                Log.d(TAG, "Error message: ${e.message}")
            }

            throw e
        } catch (e: Exception) {
            if(BuildConfig.DEBUG) {
                Log.d(TAG, "Error: $e")
            }
            throw e
        }
    }

    companion object {
        private const val TAG = "DetailEventDatasouceImplement"
    }
}