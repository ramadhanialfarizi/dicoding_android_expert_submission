package com.example.firstsubmissionexpert.utils.di

import com.example.core.database.AppDatabase
import com.example.core.network.NetworkModule
import com.example.core.sharedPref.SharedPref
import com.example.firstsubmissionexpert.data.datasource.local.DetailEventLocalDatasource
import com.example.firstsubmissionexpert.data.datasource.local.SettingsLocalDatasource
import com.example.firstsubmissionexpert.data.datasource.local.implement.DetailEventLocalDatasourceImplement
import com.example.firstsubmissionexpert.data.datasource.local.implement.SettingsLocalDatasourceImplement
import com.example.firstsubmissionexpert.data.datasource.remote.DetailEventDatasouce
import com.example.firstsubmissionexpert.data.datasource.remote.ListEventDatasource
import com.example.firstsubmissionexpert.data.datasource.remote.api.DetailEventApi
import com.example.firstsubmissionexpert.data.datasource.remote.api.ListEventApi
import com.example.firstsubmissionexpert.data.datasource.remote.implement.DetailEventDatasourceImplement
import com.example.firstsubmissionexpert.data.datasource.remote.implement.ListEventDatasourceImplement
import com.example.firstsubmissionexpert.data.repositoryImpl.DetailEventRepositoryImplement
import com.example.firstsubmissionexpert.data.repositoryImpl.ListEventRepositoryImplement
import com.example.firstsubmissionexpert.data.repositoryImpl.SettingsRepositoryImplement
import com.example.firstsubmissionexpert.domain.repository.DetailEventRepository
import com.example.firstsubmissionexpert.domain.repository.ListEventRepository
import com.example.firstsubmissionexpert.domain.repository.SettingsRepository
import com.example.firstsubmissionexpert.domain.usecase.DetailEventUsecase
import com.example.firstsubmissionexpert.domain.usecase.ListEventUsecase
import com.example.firstsubmissionexpert.domain.usecase.SettingsUsecase
import com.example.firstsubmissionexpert.domain.usecase.implement.DetailEventUsecaseImplement
import com.example.firstsubmissionexpert.domain.usecase.implement.ListEventUsecaseImplement
import com.example.firstsubmissionexpert.domain.usecase.implement.SettingsUsecaseImplement
import com.example.firstsubmissionexpert.presentation.detail.viewmodel.DetailViewmodel
import com.example.firstsubmissionexpert.presentation.home.viewmodel.LatestEventViewmodel
import com.example.firstsubmissionexpert.presentation.home.viewmodel.OldEventViewmodel
import com.example.firstsubmissionexpert.presentation.home.viewmodel.SettingsViewmodel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

/**
 * Single -> untuk Singleton
 * Factory -> Koin akan membuat instance baru setiap kali di-inject
 * viewModel -> untuk inject viewModel
 * */

val databaseModule = module {
    single { AppDatabase.getDatabase(get()).eventDao() }
}

val apiModule = module {
    single { NetworkModule.api.create(ListEventApi::class.java) }
    single { NetworkModule.api.create(DetailEventApi::class.java) }
}

val datasourceModule = module {
    single { SharedPref(get()) }
    single {
        ListEventDatasourceImplement(get()) as ListEventDatasource
    }
    single {
        DetailEventDatasourceImplement(get()) as DetailEventDatasouce
    }
    single {
        DetailEventLocalDatasourceImplement(get()) as DetailEventLocalDatasource
    }
    single {
        SettingsLocalDatasourceImplement(get()) as SettingsLocalDatasource
    }
}

val repositoryModule = module {
    single { ListEventRepositoryImplement(get()) as ListEventRepository }
    single { DetailEventRepositoryImplement(get(), get()) as DetailEventRepository }
    single { SettingsRepositoryImplement(get()) as SettingsRepository }
}

val usecaseModule = module {
    factory { ListEventUsecaseImplement(get()) as ListEventUsecase }
    factory { DetailEventUsecaseImplement(get()) as DetailEventUsecase }
    factory { SettingsUsecaseImplement(get()) as SettingsUsecase }
}

val viewModelModule = module {
    viewModel { LatestEventViewmodel(get()) }
    viewModel { OldEventViewmodel(get()) }
    viewModel { SettingsViewmodel(get()) }
    viewModel { (id: Int) -> DetailViewmodel(get(), id) }
}