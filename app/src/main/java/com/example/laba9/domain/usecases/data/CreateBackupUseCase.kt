package com.example.laba9.domain.usecases.data

import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IDataExportRepository

class CreateBackupUseCase(
    private val repository: IDataExportRepository
) {
    suspend operator fun invoke(participants: List<Participant>): Result<String> {
        return repository.createBackup(participants)
    }
}