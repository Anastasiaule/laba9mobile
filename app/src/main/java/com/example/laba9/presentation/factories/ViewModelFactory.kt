package com.example.laba9.presentation.factories

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.laba9.data.database.DatabaseManager
import com.example.laba9.data.repositories.*
import com.example.laba9.domain.usecases.data.*
import com.example.laba9.domain.usecases.monster.*
import com.example.laba9.domain.usecases.participant.*
import com.example.laba9.domain.usecases.network.SearchMonsterOnlineUseCase
import com.example.laba9.presentation.viewmodels.*

class ViewModelFactory(private val context: Context) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(BattleViewModel::class.java) -> {
                val participantDao = DatabaseManager.participantDao
                    ?: throw IllegalStateException("Database not initialized")

                val repository = ParticipantRepositoryImpl(participantDao)

                BattleViewModel(
                    getParticipantsUseCase = GetParticipantListUseCase(repository),
                    addParticipantUseCase = AddParticipantUseCase(repository),
                    deleteParticipantUseCase = DeleteParticipantUseCase(repository)
                ) as T
            }

            modelClass.isAssignableFrom(MonsterLibraryViewModel::class.java) -> {
                val monsterDao = DatabaseManager.monsterDao
                    ?: throw IllegalStateException("Database not initialized")

                val repository = MonsterRepositoryImpl(monsterDao)

                MonsterLibraryViewModel(
                    getMonstersUseCase = GetMonstersUseCase(repository),
                    addMonsterUseCase = AddMonsterUseCase(repository),
                    updateMonsterUseCase = UpdateMonsterUseCase(repository),
                    deleteMonsterUseCase = DeleteMonsterUseCase(repository)
                ) as T
            }

            modelClass.isAssignableFrom(ParticipantRecyclerViewModel::class.java) -> {
                val participantDao = DatabaseManager.participantDao
                    ?: throw IllegalStateException("Database not initialized")

                val repository = ParticipantRepositoryImpl(participantDao)

                ParticipantRecyclerViewModel(
                    getParticipantsUseCase = GetParticipantListUseCase(repository),
                    addParticipantUseCase = AddParticipantUseCase(repository),
                    updateParticipantUseCase = UpdateParticipantUseCase(repository),
                    deleteParticipantUseCase = DeleteParticipantUseCase(repository)
                ) as T
            }

            modelClass.isAssignableFrom(DataManagementViewModel::class.java) -> {
                val participantDao = DatabaseManager.participantDao
                    ?: throw IllegalStateException("Database not initialized")

                val participantRepository = ParticipantRepositoryImpl(participantDao)
                val dataExportRepository = DataExportRepositoryImpl(context)

                DataManagementViewModel(
                    getParticipantsUseCase = GetParticipantListUseCase(participantRepository),
                    addParticipantUseCase = AddParticipantUseCase(participantRepository),
                    exportToCsvUseCase = ExportToCsvUseCase(dataExportRepository),
                    importFromCsvUseCase = ImportFromCsvUseCase(dataExportRepository),
                    exportToXlsUseCase = ExportToXlsUseCase(dataExportRepository),
                    createBackupUseCase = CreateBackupUseCase(dataExportRepository),
                    restoreBackupUseCase = RestoreBackupUseCase(dataExportRepository),
                    getFileInfoUseCase = GetFileInfoUseCase(dataExportRepository),
                    deleteFilesUseCase = DeleteFilesUseCase(dataExportRepository)
                ) as T
            }

            modelClass.isAssignableFrom(NetworkMonsterViewModel::class.java) -> {
                val networkRepository = NetworkRepositoryImpl()
                val searchMonsterUseCase = SearchMonsterOnlineUseCase(networkRepository)

                NetworkMonsterViewModel(searchMonsterUseCase) as T
            }

            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}