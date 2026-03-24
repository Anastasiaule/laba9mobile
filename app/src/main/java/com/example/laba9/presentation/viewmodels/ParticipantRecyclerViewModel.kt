package com.example.laba9.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.usecases.participant.AddParticipantUseCase
import com.example.laba9.domain.usecases.participant.DeleteParticipantUseCase
import com.example.laba9.domain.usecases.participant.GetParticipantListUseCase
import com.example.laba9.domain.usecases.participant.UpdateParticipantUseCase
import com.example.laba9.presentation.states.ParticipantRecyclerUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ParticipantRecyclerViewModel @Inject constructor(
    private val getParticipantsUseCase: GetParticipantListUseCase,
    private val addParticipantUseCase: AddParticipantUseCase,
    private val updateParticipantUseCase: UpdateParticipantUseCase,
    private val deleteParticipantUseCase: DeleteParticipantUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ParticipantRecyclerUiState>(ParticipantRecyclerUiState.Loading)
    val uiState: StateFlow<ParticipantRecyclerUiState> = _uiState.asStateFlow()

    init {
        loadParticipants()
    }

    fun loadParticipants() {
        viewModelScope.launch {
            _uiState.value = ParticipantRecyclerUiState.Loading
            try {
                val participants = getParticipantsUseCase()
                _uiState.value = ParticipantRecyclerUiState.Success(participants)
            } catch (e: Exception) {
                _uiState.value = ParticipantRecyclerUiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    fun addParticipant(name: String) {
        viewModelScope.launch {
            addParticipantUseCase(name).onSuccess {
                loadParticipants()
            }.onFailure { error ->
                _uiState.value = ParticipantRecyclerUiState.Error(error.message ?: "Ошибка добавления")
            }
        }
    }

    fun updateParticipant(oldName: String, newName: String) {
        viewModelScope.launch {
            val existing = getParticipantsUseCase().find { it.name == oldName }
            if (existing != null) {
                val updated = existing.copy(name = newName)
                updateParticipantUseCase(updated)
                loadParticipants()
            }
        }
    }

    fun deleteParticipant(participant: Participant) {
        viewModelScope.launch {
            deleteParticipantUseCase(participant).onSuccess {
                loadParticipants()
            }
        }
    }
}