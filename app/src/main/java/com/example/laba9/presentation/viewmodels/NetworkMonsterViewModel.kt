package com.example.laba9.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laba9.domain.usecases.network.SearchMonsterOnlineUseCase
import com.example.laba9.presentation.states.NetworkUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NetworkMonsterViewModel @Inject constructor(
    private val searchMonsterUseCase: SearchMonsterOnlineUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<NetworkUiState>(NetworkUiState.Idle)
    val uiState: StateFlow<NetworkUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    fun searchMonster(name: String) {
        searchJob?.cancel()
        _uiState.value = NetworkUiState.Loading

        searchJob = viewModelScope.launch {
            searchMonsterUseCase(name).onSuccess { monster ->
                _uiState.value = NetworkUiState.Success(monster)
            }.onFailure { error ->
                _uiState.value = NetworkUiState.Error(error.message ?: "Монстр не найден")
            }
        }
    }

    fun cancelSearch() {
        searchJob?.cancel()
        _uiState.value = NetworkUiState.Idle
    }

    fun resetState() {
        _uiState.value = NetworkUiState.Idle
    }
}