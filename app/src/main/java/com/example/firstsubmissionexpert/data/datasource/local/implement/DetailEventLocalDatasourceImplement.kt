package com.example.firstsubmissionexpert.data.datasource.local.implement

import com.example.core.database.EventDao
import com.example.core.database.EventTable
import com.example.firstsubmissionexpert.data.datasource.local.DetailEventLocalDatasource
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import kotlinx.coroutines.flow.Flow

class DetailEventLocalDatasourceImplement(private val eventDao: EventDao) :
    DetailEventLocalDatasource {
    override suspend fun insertFavorite(data: EventDataEntity) {
        eventDao.insert(data.toTable())
    }

    override suspend fun deleteFavorite(data: EventDataEntity) {
        eventDao.delete(data.toTable())
    }

    override fun isFavorite(id: Int): Flow<Boolean> {
        return eventDao.isFavorite(id)
    }

    private fun EventDataEntity.toTable(): EventTable {
        return EventTable(
            id = id ?: 0,
            name = name,
            summary = summary,
            description = description,
            imageLogo = imageLogo,
            mediaCover = mediaCover,
            category = category,
            ownerName = ownerName,
            cityName = cityName,
            quota = quota,
            registrants = registrants,
            beginTime = beginTime,
            endTime = endTime,
            link = link,
        )
    }
}