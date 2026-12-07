package com.example.firstsubmissionexpert.presentation.detail.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventEntity
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import com.example.firstsubmissionexpert.domain.usecase.DetailEventUsecase
import com.example.firstsubmissionexpert.domain.usecase.ListEventUsecase
import com.example.firstsubmissionexpert.presentation.detail.model.DetailEventState
import com.example.firstsubmissionexpert.presentation.home.model.OldEventState
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.kotlin.addTo
import io.reactivex.rxjava3.kotlin.subscribeBy
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.rx3.rxSingle

class DetailViewmodel(
    private val detailEventUsecase: DetailEventUsecase,
    private val eventId: Int
) : ViewModel() {
    private val _detailEventState = MutableStateFlow(DetailEventState())
    val detailEventState: StateFlow<DetailEventState> = _detailEventState.asStateFlow()

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()

    private val disposables = CompositeDisposable()
    private var favoriteJob: Job? = null

    init {
        getDetailData(eventId)
        checkFavoriteStatus(eventId)
    }

    fun getDetailData(id: Int) {
        _detailEventState.update { it.copy(isLoading = true) }

        rxSingle { detailEventUsecase.getEventDetail(id) }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribeBy(
                onSuccess = { response ->
                    _detailEventState.update {
                        it.copy(
                            isLoading = false,
                            isError = response.error ?: false,
                            data = if (response.error == false) response.data else it.data,
                            message = if (response.error == false && response.data == null)
                                "Data Not Found" else response.message.toString()
                        )
                    }
                },
                onError = { e ->
                    _detailEventState.update {
                        it.copy(
                            isLoading = false,
                            isError = true,
                            message = e.message.toString()
                        )
                    }
                }
            ).addTo(disposables)
    }

    override fun onCleared() {
        super.onCleared()
        disposables.clear()
    }

    private fun checkFavoriteStatus(id: Int) {
        favoriteJob?.cancel()
        favoriteJob = detailEventUsecase.isFavorite(id).flowOn(Dispatchers.IO)
            .onEach { data ->
                _isFavorite.value = data
            }.catch {
                _isFavorite.value = false
            }.launchIn(viewModelScope)
    }

    private fun addToFavorite(data: EventDataEntity) {
        viewModelScope.launch {
            detailEventUsecase.insertFavorite(data)
            _isFavorite.value = true
        }
    }

    private fun deleteFavorite(data: EventDataEntity) {
        viewModelScope.launch {
            detailEventUsecase.deleteFavorite(data)
            _isFavorite.value = false
        }
    }

    fun toggleFavorite(detail: DetailEventEntity) {
        val eventEntity = EventDataEntity(
            id = detail.data?.id,
            name = detail.data?.name,
            summary = detail.data?.summary,
            description = detail.data?.description,
            imageLogo = detail.data?.imageLogo,
            mediaCover = detail.data?.mediaCover,
            category = detail.data?.category,
            ownerName = detail.data?.ownerName,
            cityName = detail.data?.cityName,
            quota = detail.data?.quota,
            registrants = detail.data?.registrants,
            beginTime = detail.data?.beginTime,
            endTime = detail.data?.endTime,
            link = detail.data?.link,
        )

        if (_isFavorite.value) {
            deleteFavorite(eventEntity)
        } else {
            addToFavorite(eventEntity)
        }
    }
}