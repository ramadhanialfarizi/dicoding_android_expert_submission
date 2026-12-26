package com.example.firstsubmissionexpert.domain.repository

import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventEntity
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import kotlinx.coroutines.flow.Flow

interface DetailEventRepository {
    suspend fun getDetailEvent(eventId: Int): DetailEventEntity

    suspend fun insertFavorite(data: EventDataEntity)

    suspend fun deleteFavorite(data: EventDataEntity)

    fun isFavorite(id: Int): Flow<Boolean>
}