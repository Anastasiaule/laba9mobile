package com.example.laba9.domain.usecases.data

import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IDataExportRepository

class ExportToCsvUseCase(
    private val repository: IDataExportRepository
) {
    suspend operator fun invoke(participants: List<Participant>): Result<String> {
        return repository.exportToCsv(participants)
    }
}