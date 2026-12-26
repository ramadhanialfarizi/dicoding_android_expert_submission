package com.example.firstsubmissionexpert.favorite.domain.usecase.implementation

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import com.example.firstsubmissionexpert.favorite.domain.repository.FavoriteRepository
import com.example.firstsubmissionexpert.favorite.domain.usecase.FavoriteUsecase
import kotlinx.coroutines.flow.Flow

class FavoriteUsecaseImplement(private val favoriteRepository: FavoriteRepository): FavoriteUsecase {
    override fun getAllFavorite(): Flow<List<EventDataEntity>> {
        return favoriteRepository.getAllFavorite()
    }
}