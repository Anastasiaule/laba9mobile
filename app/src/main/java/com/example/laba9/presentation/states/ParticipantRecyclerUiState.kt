package com.example.laba9.presentation.states

import com.example.laba9.domain.models.Participant

sealed class ParticipantRecyclerUiState {
    object Loading : ParticipantRecyclerUiState()
    data class Success(val participants: List<Participant>) : ParticipantRecyclerUiState()
    data class Error(val message: String) : ParticipantRecyclerUiState()
}