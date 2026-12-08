package com.example.firstsubmissionexpert.presentation.home.viewmodel

import androidx.lifecycle.ViewModel
import com.example.firstsubmissionexpert.domain.usecase.ListEventUsecase
import com.example.firstsubmissionexpert.presentation.home.model.ListEventState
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

class LatestEventViewmodel(private val listEventUsecase: ListEventUsecase) : ViewModel() {
    private val _listEventState = MutableStateFlow(ListEventState())
    val listEventState: StateFlow<ListEventState> = _listEventState.asStateFlow()

    private val disposables = CompositeDisposable()

    init {
        getLatestEvent()
    }

    fun getLatestEvent() {
        _listEventState.update { it.copy(isLoading = true) }

        rxSingle { listEventUsecase.getListEvent(active = 1) }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribeBy(
                onSuccess = { response ->
                    _listEventState.update {
                        it.copy(
                            isLoading = false,
                            isError = response.error ?: false,
                            listEvents = if (response.error == false) response.listEvents else it.listEvents,
                            message = if (response.error == false && response.listEvents?.isEmpty() == true)
                                "Data Not Found" else response.message.toString()
                        )
                    }
                },
                onError = { e ->
                    _listEventState.update {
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