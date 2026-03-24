package com.example.laba9.presentation.states

import com.example.laba9.domain.models.Monster

sealed class NetworkUiState {
    object Idle : NetworkUiState()
    object Loading : NetworkUiState()
    data class Success(val monster: Monster) : NetworkUiState()
    data class Error(val message: String) : NetworkUiState()
}