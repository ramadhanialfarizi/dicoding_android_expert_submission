package com.example.firstsubmissionexpert.presentation.home.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstsubmissionexpert.domain.usecase.ListEventUsecase
import com.example.firstsubmissionexpert.presentation.home.state.OldEventState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OldEventViewmodel(private val listEventUsecase: ListEventUsecase) : ViewModel() {
    private val _oldEventState = MutableStateFlow(OldEventState())
    val oldEventState: StateFlow<OldEventState> = _oldEventState.asStateFlow()

    init {
        getOldEvent()
    }

    fun getOldEvent() {
        _oldEventState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            try {
                val response = listEventUsecase.getListEvent(
                    active = 0
                )
                _oldEventState.update {
                    it.copy(
                        isLoading = false,
                        isError = response.error ?: false
                    )
                }
                if(response.error == false) {
                    if (response.listEvents?.isNotEmpty() == true) {
                        _oldEventState.update {
                            it.copy(
                                listEvents = response.listEvents,
                                message = response.message.toString()
                            )
                        }
                    } else {
                        _oldEventState.update {
                            it.copy(
                                message = "Data Not Found"
                            )
                        }
                    }
                } else {
                    _oldEventState.update {
                        it.copy(
                            message = response.message.toString(),
                        )
                    }
                }
            } catch (e: Exception) {
                _oldEventState.update {
                    it.copy(
                        isLoading = false,
                        isError = true,
                        message = e.message.toString(),
                    )
                }
            }
        }
    }
}