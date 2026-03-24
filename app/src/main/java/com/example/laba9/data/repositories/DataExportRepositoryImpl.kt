package com.example.laba9.data.repositories

import android.content.Context
import com.example.laba9.BinaryDataManager
import com.example.laba9.CSVDataManager
import com.example.laba9.XLSDataManager
import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IDataExportRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DataExportRepositoryImpl(
    private val context: Context
) : IDataExportRepository {

    override suspend fun exportToCsv(participants: List<Participant>): Result<String> {
        return withContext(Dispatchers.IO) {
            try {
                val names = participants.map { it.name }
                val success = CSVDataManager.exportToCSV(context, names)
                if (success) {
                    Result.success("Данные экспортированы в CSV")
                } else {
                    Result.failure(Exception("Ошибка экспорта в CSV"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun importFromCsv(): Result<List<Participant>> {
        return withContext(Dispatchers.IO) {
            try {
                val names = CSVDataManager.importFromCSV(context)
                val participants = names.map { name ->
                    Participant(name = name, type = "Игрок", health = 100, maxHealth = 100)
                }
                Result.success(participants)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun exportToXls(participants: List<Participant>): Result<String> {
        return withContext(Dispatchers.IO) {
            try {
                val names = participants.map { it.name }
                val success = XLSDataManager.exportToExcel(context, names)
                if (success) {
                    Result.success("Данные экспортированы в XLS")
                } else {
                    Result.failure(Exception("Ошибка экспорта в XLS"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun createBackup(participants: List<Participant>): Result<String> {
        return withContext(Dispatchers.IO) {
            try {
                val names = participants.map { it.name }
                val success = BinaryDataManager.createBackup(context, names)
                if (success) {
                    Result.success("Резервная копия создана")
                } else {
                    Result.failure(Exception("Ошибка создания бэкапа"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun restoreFromBackup(): Result<List<Participant>> {
        return withContext(Dispatchers.IO) {
            try {
                val names = BinaryDataManager.restoreFromBackup(context)
                val participants = names.map { name ->
                    Participant(name = name, type = "Игрок", health = 100, maxHealth = 100)
                }
                Result.success(participants)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun getCsvInfo(): String {
        return withContext(Dispatchers.IO) {
            CSVDataManager.getCSVFileInfo(context)
        }
    }

    override suspend fun getXlsInfo(): String {
        return withContext(Dispatchers.IO) {
            XLSDataManager.getXLSFileInfo(context)
        }
    }

    override suspend fun getBackupInfo(): String {
        return withContext(Dispatchers.IO) {
            BinaryDataManager.getBackupInfo(context)
        }
    }

    override suspend fun deleteCsv(): Boolean {
        return withContext(Dispatchers.IO) {
            CSVDataManager.deleteCSVFile(context)
        }
    }

    override suspend fun deleteXls(): Boolean {
        return withContext(Dispatchers.IO) {
            XLSDataManager.deleteXLSFile(context)
        }
    }

    override suspend fun deleteBackup(): Boolean {
        return withContext(Dispatchers.IO) {
            BinaryDataManager.deleteBackup(context)
        }
    }
}