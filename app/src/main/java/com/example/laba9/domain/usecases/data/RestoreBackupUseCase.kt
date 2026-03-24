package com.example.laba9.domain.usecases.data

import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IDataExportRepository

class RestoreBackupUseCase(
    private val repository: IDataExportRepository
) {
    suspend operator fun invoke(): Result<List<Participant>> {
        return repository.restoreFromBackup()
    }
}