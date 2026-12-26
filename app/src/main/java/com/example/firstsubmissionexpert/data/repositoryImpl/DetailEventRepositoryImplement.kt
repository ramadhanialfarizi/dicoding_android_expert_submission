package com.example.firstsubmissionexpert.data.repositoryImpl

import com.example.firstsubmissionexpert.data.datasource.local.DetailEventLocalDatasource
import com.example.firstsubmissionexpert.data.datasource.remote.DetailEventDatasouce
import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventDataEntity
import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventEntity
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import com.example.firstsubmissionexpert.domain.repository.DetailEventRepository
import kotlinx.coroutines.flow.Flow
import retrofit2.HttpException

class DetailEventRepositoryImplement(
    private val detailEventDatasouce: DetailEventDatasouce,
    private val detailEventLocalDatasource: DetailEventLocalDatasource
) : DetailEventRepository {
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

    override suspend fun insertFavorite(data: EventDataEntity) {
        detailEventLocalDatasource.insertFavorite(data)
    }

    override suspend fun deleteFavorite(data: EventDataEntity) {
        detailEventLocalDatasource.deleteFavorite(data)
    }

    override fun isFavorite(id: Int): Flow<Boolean> {
        return detailEventLocalDatasource.isFavorite(id)
    }
}