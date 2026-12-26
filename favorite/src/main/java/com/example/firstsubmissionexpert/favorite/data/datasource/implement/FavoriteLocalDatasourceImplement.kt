package com.example.firstsubmissionexpert.favorite.data.datasource.implement

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import com.example.firstsubmissionexpert.favorite.data.datasource.FavoriteLocalDatasource
import com.example.core.database.EventDao
import com.example.core.database.EventTable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoriteLocalDatasourceImplement(private val eventDao: EventDao): FavoriteLocalDatasource {
    override fun getAllFavorite(): Flow<List<EventDataEntity>> {
        return eventDao.getAllEvents().map { data ->
            data.map { it.toEntity() }
        }
    }

    // This function bellow is switch to DetailLocalDatasource in app module
//    override suspend fun insertFavorite(data: EventDataEntity) {
//        eventDao.insert(data.toTable())
//    }
//
//    override suspend fun deleteFavorite(data: EventDataEntity) {
//        eventDao.delete(data.toTable())
//    }
//
//    override fun isFavorite(id: Int): Flow<Boolean> {
//        return eventDao.isFavorite(id)
//    }

    private fun EventTable.toEntity(): EventDataEntity {
        return EventDataEntity(
            id = id,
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

    // This function bellow is switch to DetailLocalDatasource in app module
//    private fun EventDataEntity.toTable(): EventTable {
//        return EventTable(
//            id = id ?: 0,
//            name = name,
//            summary = summary,
//            description = description,
//            imageLogo = imageLogo,
//            mediaCover = mediaCover,
//            category = category,
//            ownerName = ownerName,
//            cityName = cityName,
//            quota = quota,
//            registrants = registrants,
//            beginTime = beginTime,
//            endTime = endTime,
//            link = link,
//        )
//    }
}