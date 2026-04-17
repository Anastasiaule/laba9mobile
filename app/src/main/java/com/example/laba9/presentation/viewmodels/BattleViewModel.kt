package com.example.laba9.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laba9.domain.usecases.participant.AddParticipantUseCase
import com.example.laba9.domain.usecases.participant.DeleteParticipantUseCase
import com.example.laba9.domain.usecases.participant.GetParticipantListUseCase
import com.example.laba9.presentation.states.BattleUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel //Hilt может создавать эту ViewModel
class BattleViewModel @Inject constructor(//указание того что нужно для создания
    private val getParticipantsUseCase: GetParticipantListUseCase,
    private val addParticipantUseCase: AddParticipantUseCase,
    private val deleteParticipantUseCase: DeleteParticipantUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<BattleUiState>(BattleUiState.Loading)
    val uiState: StateFlow<BattleUiState> = _uiState.asStateFlow()

    init {
        loadParticipants()
    }

    fun loadParticipants() {
        viewModelScope.launch {
            _uiState.value = BattleUiState.Loading
            try {
                val participants = getParticipantsUseCase()
                _uiState.value = BattleUiState.Success(participants)
            } catch (e: Exception) {
                _uiState.value = BattleUiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    fun addParticipant(name: String, type: String = "Игрок") {
        viewModelScope.launch {
            addParticipantUseCase(name, type).onSuccess {
                loadParticipants()
            }.onFailure { error ->
                _uiState.value = BattleUiState.Error(error.message ?: "Ошибка добавления")
            }
        }
    }

    fun deleteParticipant(participant: com.example.laba9.domain.models.Participant) {
        viewModelScope.launch {
            deleteParticipantUseCase(participant).onSuccess {
                loadParticipants()
            }.onFailure { error ->
                _uiState.value = BattleUiState.Error(error.message ?: "Ошибка удаления")
            }
        }
    }

    fun clearError() {
        if (_uiState.value is BattleUiState.Error) {
            loadParticipants()
        }
    }
}