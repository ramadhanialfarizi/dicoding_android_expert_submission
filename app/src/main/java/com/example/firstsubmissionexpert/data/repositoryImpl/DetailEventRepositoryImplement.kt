package com.example.firstsubmissionexpert.data.repositoryImpl

import com.example.firstsubmissionexpert.data.datasource.DetailEventDatasouce
import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventDataEntity
import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventEntity
import com.example.firstsubmissionexpert.domain.repository.DetailEventRepository
import retrofit2.HttpException

class DetailEventRepositoryImplement(private val detailEventDatasouce: DetailEventDatasouce): DetailEventRepository {
    override suspend fun getDetailEvent(eventId: Int): DetailEventEntity {
        try {
            val response = detailEventDatasouce.getEventDetail(
                eventId = eventId
            )

            val dataEvent = DetailEventDataEntity(
                id = response.event?.id,
                name = response.event?.name,
                summary = response.event?.summary,
                description = response.event?.description,
                imageLogo = response.event?.imageLogo,
                mediaCover = response.event?.mediaCover,
                category = response.event?.category,
                ownerName = response.event?.ownerName,
                cityName = response.event?.cityName,
                quota = response.event?.quota,
                registrants = response.event?.registrants,
                beginTime = response.event?.beginTime,
                endTime = response.event?.endTime,
                link = response.event?.link
            )

            val actorDetailEntity = DetailEventEntity(
                error = response.error,
                message = response.message,
                data = dataEvent
            )

            return actorDetailEntity;
        } catch (e: HttpException) {
            throw e
        } catch (e: Exception) {
            throw e
        }
    }
}