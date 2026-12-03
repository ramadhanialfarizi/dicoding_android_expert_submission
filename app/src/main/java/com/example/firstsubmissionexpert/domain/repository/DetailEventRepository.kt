package com.example.firstsubmissionexpert.domain.repository

import com.example.firstsubmissionexpert.domain.entity.DetailEventEntity

interface DetailEventRepository {
    suspend fun getDetailEvent(eventId: Int): DetailEventEntity
}