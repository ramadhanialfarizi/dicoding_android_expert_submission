package com.example.firstsubmissionexpert.domain.repository

import com.example.firstsubmissionexpert.domain.entity.list.ListEventEntity

interface ListEventRepository {
    suspend fun getListEvent(active: Int, search: String = ""): ListEventEntity
}