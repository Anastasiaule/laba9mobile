package com.example.laba9.domain.usecases.data

import com.example.laba9.domain.repositories.IDataExportRepository

class GetFileInfoUseCase(
    private val repository: IDataExportRepository
) {
    suspend fun getCsvInfo(): String = repository.getCsvInfo()
    suspend fun getXlsInfo(): String = repository.getXlsInfo()
    suspend fun getBackupInfo(): String = repository.getBackupInfo()
}