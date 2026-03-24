package com.example.laba9.domain.repositories

import com.example.laba9.domain.models.Participant

interface IDataExportRepository {
    suspend fun exportToCsv(participants: List<Participant>): Result<String>
    suspend fun importFromCsv(): Result<List<Participant>>
    suspend fun exportToXls(participants: List<Participant>): Result<String>
    suspend fun createBackup(participants: List<Participant>): Result<String>
    suspend fun restoreFromBackup(): Result<List<Participant>>
    suspend fun getCsvInfo(): String
    suspend fun getXlsInfo(): String
    suspend fun getBackupInfo(): String
    suspend fun deleteCsv(): Boolean
    suspend fun deleteXls(): Boolean
    suspend fun deleteBackup(): Boolean
}