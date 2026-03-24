package com.example.laba9.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laba9.domain.models.Monster
import com.example.laba9.domain.usecases.monster.AddMonsterUseCase
import com.example.laba9.domain.usecases.monster.DeleteMonsterUseCase
import com.example.laba9.domain.usecases.monster.GetMonstersUseCase
import com.example.laba9.domain.usecases.monster.UpdateMonsterUseCase
import com.example.laba9.presentation.states.MonsterUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MonsterLibraryViewModel @Inject constructor(
    private val getMonstersUseCase: GetMonstersUseCase,
    private val addMonsterUseCase: AddMonsterUseCase,
    private val updateMonsterUseCase: UpdateMonsterUseCase,
    private val deleteMonsterUseCase: DeleteMonsterUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<MonsterUiState>(MonsterUiState.Loading)
    val uiState: StateFlow<MonsterUiState> = _uiState.asStateFlow()

    init {
        loadMonsters()
    }

    fun loadMonsters() {
        viewModelScope.launch {
            _uiState.value = MonsterUiState.Loading
            try {
                val monsters = getMonstersUseCase()
                _uiState.value = MonsterUiState.Success(monsters)
            } catch (e: Exception) {
                _uiState.value = MonsterUiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    fun addMonster(monster: Monster) {
        viewModelScope.launch {
            val success = addMonsterUseCase(monster)
            if (success) {
                loadMonsters()
            } else {
                _uiState.value = MonsterUiState.Error("Монстр уже существует")
            }
        }
    }

    fun updateMonster(monster: Monster) {
        viewModelScope.launch {
            updateMonsterUseCase(monster)
            loadMonsters()
        }
    }

    fun deleteMonster(monster: Monster) {
        viewModelScope.launch {
            deleteMonsterUseCase(monster)
            loadMonsters()
        }
    }

    fun deleteMonsterByName(name: String) {
        viewModelScope.launch {
            deleteMonsterUseCase(name)
            loadMonsters()
        }
    }
}