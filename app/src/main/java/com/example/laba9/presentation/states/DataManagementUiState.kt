package com.example.laba9.presentation.states

sealed class DataManagementUiState {
    object Idle : DataManagementUiState()
    data class FileInfo(val csvInfo: String, val xlsInfo: String, val backupInfo: String) : DataManagementUiState()
    data class Success(val message: String) : DataManagementUiState()
    data class Error(val message: String) : DataManagementUiState()
}