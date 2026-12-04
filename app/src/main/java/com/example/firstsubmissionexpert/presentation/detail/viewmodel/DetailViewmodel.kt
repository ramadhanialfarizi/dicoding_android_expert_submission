package com.example.firstsubmissionexpert.presentation.detail.viewmodel

import androidx.lifecycle.ViewModel
import com.example.firstsubmissionexpert.domain.usecase.DetailEventUsecase
import com.example.firstsubmissionexpert.domain.usecase.ListEventUsecase
import com.example.firstsubmissionexpert.presentation.detail.model.DetailEventState
import com.example.firstsubmissionexpert.presentation.home.model.OldEventState
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.kotlin.addTo
import io.reactivex.rxjava3.kotlin.subscribeBy
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.rx3.rxSingle

class DetailViewmodel(private val detailEventUsecase: DetailEventUsecase, private val eventId: Int) : ViewModel() {
    private val _detailEventState = MutableStateFlow(DetailEventState())
    val detailEventState: StateFlow<DetailEventState> = _detailEventState.asStateFlow()

    private val disposables = CompositeDisposable()

    init {
        getDetailData(eventId)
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
}