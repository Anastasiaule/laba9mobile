package com.example.laba9.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laba9.domain.usecases.data.*
import com.example.laba9.domain.usecases.participant.AddParticipantUseCase
import com.example.laba9.domain.usecases.participant.GetParticipantListUseCase
import com.example.laba9.presentation.states.DataManagementUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DataManagementViewModel @Inject constructor(
    private val getParticipantsUseCase: GetParticipantListUseCase,
    private val addParticipantUseCase: AddParticipantUseCase,
    private val exportToCsvUseCase: ExportToCsvUseCase,
    private val importFromCsvUseCase: ImportFromCsvUseCase,
    private val exportToXlsUseCase: ExportToXlsUseCase,
    private val createBackupUseCase: CreateBackupUseCase,
    private val restoreBackupUseCase: RestoreBackupUseCase,
    private val getFileInfoUseCase: GetFileInfoUseCase,
    private val deleteFilesUseCase: DeleteFilesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<DataManagementUiState>(DataManagementUiState.Idle)
    val uiState: StateFlow<DataManagementUiState> = _uiState.asStateFlow()

    fun loadFileInfo() {
        viewModelScope.launch {
            val csvInfo = getFileInfoUseCase.getCsvInfo()
            val xlsInfo = getFileInfoUseCase.getXlsInfo()
            val backupInfo = getFileInfoUseCase.getBackupInfo()
            _uiState.value = DataManagementUiState.FileInfo(csvInfo, xlsInfo, backupInfo)
        }
    }

    fun exportToCsv() {
        viewModelScope.launch {
            try {
                val participants = getParticipantsUseCase()
                if (participants.isEmpty()) {
                    _uiState.value = DataManagementUiState.Error("Нет участников для экспорта")
                    return@launch
                }
                exportToCsvUseCase(participants).onSuccess { message ->
                    _uiState.value = DataManagementUiState.Success(message)
                    loadFileInfo()
                }.onFailure { error ->
                    _uiState.value = DataManagementUiState.Error(error.message ?: "Ошибка экспорта")
                }
            } catch (e: Exception) {
                _uiState.value = DataManagementUiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun importFromCsv() {
        viewModelScope.launch {
            try {
                importFromCsvUseCase().onSuccess { participants ->
                    participants.forEach { participant ->
                        addParticipantUseCase(participant.name, participant.type)
                    }
                    _uiState.value = DataManagementUiState.Success("Импортировано ${participants.size} участников")
                    loadFileInfo()
                }.onFailure { error ->
                    _uiState.value = DataManagementUiState.Error(error.message ?: "Ошибка импорта")
                }
            } catch (e: Exception) {
                _uiState.value = DataManagementUiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun exportToXls() {
        viewModelScope.launch {
            try {
                val participants = getParticipantsUseCase()
                if (participants.isEmpty()) {
                    _uiState.value = DataManagementUiState.Error("Нет участников для экспорта")
                    return@launch
                }
                exportToXlsUseCase(participants).onSuccess { message ->
                    _uiState.value = DataManagementUiState.Success(message)
                    loadFileInfo()
                }.onFailure { error ->
                    _uiState.value = DataManagementUiState.Error(error.message ?: "Ошибка экспорта")
                }
            } catch (e: Exception) {
                _uiState.value = DataManagementUiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun createBackup() {
        viewModelScope.launch {
            try {
                val participants = getParticipantsUseCase()
                if (participants.isEmpty()) {
                    _uiState.value = DataManagementUiState.Error("Нет данных для резервного копирования")
                    return@launch
                }
                createBackupUseCase(participants).onSuccess { message ->
                    _uiState.value = DataManagementUiState.Success(message)
                    loadFileInfo()
                }.onFailure { error ->
                    _uiState.value = DataManagementUiState.Error(error.message ?: "Ошибка создания бэкапа")
                }
            } catch (e: Exception) {
                _uiState.value = DataManagementUiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun restoreFromBackup() {
        viewModelScope.launch {
            try {
                restoreBackupUseCase().onSuccess { participants ->
                    participants.forEach { participant ->
                        addParticipantUseCase(participant.name, participant.type)
                    }
                    _uiState.value = DataManagementUiState.Success("Восстановлено ${participants.size} участников")
                    loadFileInfo()
                }.onFailure { error ->
                    _uiState.value = DataManagementUiState.Error(error.message ?: "Ошибка восстановления")
                }
            } catch (e: Exception) {
                _uiState.value = DataManagementUiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun deleteCsv() {
        viewModelScope.launch {
            if (deleteFilesUseCase.deleteCsv()) {
                _uiState.value = DataManagementUiState.Success("CSV файл удален")
                loadFileInfo()
            } else {
                _uiState.value = DataManagementUiState.Error("Файл не существует")
            }
        }
    }

    fun deleteXls() {
        viewModelScope.launch {
            if (deleteFilesUseCase.deleteXls()) {
                _uiState.value = DataManagementUiState.Success("XLS файл удален")
                loadFileInfo()
            } else {
                _uiState.value = DataManagementUiState.Error("Файл не существует")
            }
        }
    }

    fun deleteBackup() {
        viewModelScope.launch {
            if (deleteFilesUseCase.deleteBackup()) {
                _uiState.value = DataManagementUiState.Success("Резервная копия удалена")
                loadFileInfo()
            } else {
                _uiState.value = DataManagementUiState.Error("Файл не существует")
            }
        }
    }

    fun clearMessage() {
        if (_uiState.value is DataManagementUiState.Success || _uiState.value is DataManagementUiState.Error) {
            loadFileInfo()
        }
    }
}