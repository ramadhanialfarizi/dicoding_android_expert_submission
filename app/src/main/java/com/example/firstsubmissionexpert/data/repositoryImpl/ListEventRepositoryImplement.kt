package com.example.firstsubmissionexpert.data.repositoryImpl

import com.example.firstsubmissionexpert.data.datasource.remote.ListEventDatasource
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import com.example.firstsubmissionexpert.domain.entity.list.ListEventEntity
import com.example.firstsubmissionexpert.domain.repository.ListEventRepository
import retrofit2.HttpException

class ListEventRepositoryImplement(private val listEventDatasource: ListEventDatasource): ListEventRepository {
    override suspend fun getListEvent(
        active: Int,
        search: String
    ): ListEventEntity {
        try {
            val response = listEventDatasource.getEventList(
                active = active,
                search = search
            )

            val resultEntity = mutableListOf<EventDataEntity>()

            response.listEvents?.forEach { data ->
                val dataEntity = EventDataEntity(
                    id = data?.id,
                    name = data?.name,
                    summary = data?.summary,
                    description = data?.description,
                    imageLogo = data?.imageLogo,
                    mediaCover = data?.mediaCover,
                    category = data?.category,
                    ownerName = data?.ownerName,
                    cityName = data?.cityName,
                    quota = data?.quota,
                    registrants = data?.registrants,
                    beginTime = data?.beginTime,
                    endTime = data?.endTime,
                    link = data?.link,
                )

                resultEntity.add(dataEntity)
            }

            val eventListEntity = ListEventEntity(
                error = response.error,
                message = response.message,
                listEvents = resultEntity
            )

            return eventListEntity
        } catch (e: HttpException){
            throw e
        } catch (e: Exception) {
            throw e
        }
    }
}