package com.example.firstsubmissionexpert.domain.usecase.implement

import com.example.firstsubmissionexpert.domain.entity.list.ListEventEntity
import com.example.firstsubmissionexpert.domain.repository.ListEventRepository
import com.example.firstsubmissionexpert.domain.usecase.ListEventUsecase

class ListEventUsecaseImplement(private val listEventRepository: ListEventRepository): ListEventUsecase {
    override suspend fun getListEvent(
        active: Int,
        search: String
    ): ListEventEntity {
        return listEventRepository.getListEvent(active = active, search = search)
    }
}