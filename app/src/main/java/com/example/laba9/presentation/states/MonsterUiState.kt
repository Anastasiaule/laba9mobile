package com.example.laba9.presentation.states

import com.example.laba9.domain.models.Monster

sealed class MonsterUiState {
    object Loading : MonsterUiState()
    data class Success(val monsters: List<Monster>) : MonsterUiState()
    data class Error(val message: String) : MonsterUiState()
}