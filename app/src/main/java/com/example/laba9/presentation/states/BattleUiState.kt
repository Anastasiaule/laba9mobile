package com.example.laba9.presentation.states

import com.example.laba9.domain.models.Participant

/**
 * Состояние UI для экрана битвы
 * Sealed class для ограниченного набора состояний
 */
sealed class BattleUiState {
    object Loading : BattleUiState()
    data class Success(val participants: List<Participant>) : BattleUiState()
    data class Error(val message: String) : BattleUiState()
}