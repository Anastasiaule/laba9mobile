package com.example.laba9.domain.usecases.data

import com.example.laba9.domain.repositories.IDataExportRepository

class DeleteFilesUseCase(
    private val repository: IDataExportRepository
) {
    suspend fun deleteCsv(): Boolean = repository.deleteCsv()
    suspend fun deleteXls(): Boolean = repository.deleteXls()
    suspend fun deleteBackup(): Boolean = repository.deleteBackup()
}