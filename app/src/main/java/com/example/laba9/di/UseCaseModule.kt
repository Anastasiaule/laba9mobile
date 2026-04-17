package com.example.laba9.di

import com.example.laba9.domain.repositories.IDataExportRepository
import com.example.laba9.domain.repositories.IMonsterRepository
import com.example.laba9.domain.repositories.INetworkRepository
import com.example.laba9.domain.repositories.IParticipantRepository
import com.example.laba9.domain.usecases.data.*
import com.example.laba9.domain.usecases.monster.*
import com.example.laba9.domain.usecases.network.SearchMonsterOnlineUseCase
import com.example.laba9.domain.usecases.participant.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
//Dependency Injection
@Module //инструкция по созданию для hilt
@InstallIn(SingletonComponent::class) //Инструкции из модуля будут всё время
object UseCaseModule {

    // Participant UseCases
    @Provides //Этот метод умеет создавать объект
    @Singleton
    fun provideGetParticipantsUseCase(
        repository: IParticipantRepository
    ): GetParticipantListUseCase {
        return GetParticipantListUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAddParticipantUseCase(
        repository: IParticipantRepository
    ): AddParticipantUseCase {
        return AddParticipantUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideUpdateParticipantUseCase(
        repository: IParticipantRepository
    ): UpdateParticipantUseCase {
        return UpdateParticipantUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteParticipantUseCase(
        repository: IParticipantRepository
    ): DeleteParticipantUseCase {
        return DeleteParticipantUseCase(repository)
    }

    // Monster UseCases
    @Provides
    @Singleton
    fun provideGetMonstersUseCase(
        repository: IMonsterRepository
    ): GetMonstersUseCase {
        return GetMonstersUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAddMonsterUseCase(
        repository: IMonsterRepository
    ): AddMonsterUseCase {
        return AddMonsterUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideUpdateMonsterUseCase(
        repository: IMonsterRepository
    ): UpdateMonsterUseCase {
        return UpdateMonsterUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteMonsterUseCase(
        repository: IMonsterRepository
    ): DeleteMonsterUseCase {
        return DeleteMonsterUseCase(repository)
    }

    // Data Export UseCases
    @Provides
    @Singleton
    fun provideExportToCsvUseCase(
        repository: IDataExportRepository
    ): ExportToCsvUseCase {
        return ExportToCsvUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideImportFromCsvUseCase(
        repository: IDataExportRepository
    ): ImportFromCsvUseCase {
        return ImportFromCsvUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideExportToXlsUseCase(
        repository: IDataExportRepository
    ): ExportToXlsUseCase {
        return ExportToXlsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideCreateBackupUseCase(
        repository: IDataExportRepository
    ): CreateBackupUseCase {
        return CreateBackupUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideRestoreBackupUseCase(
        repository: IDataExportRepository
    ): RestoreBackupUseCase {
        return RestoreBackupUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetFileInfoUseCase(
        repository: IDataExportRepository
    ): GetFileInfoUseCase {
        return GetFileInfoUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteFilesUseCase(
        repository: IDataExportRepository
    ): DeleteFilesUseCase {
        return DeleteFilesUseCase(repository)
    }

    // Network UseCases
    @Provides
    @Singleton
    fun provideSearchMonsterOnlineUseCase(
        repository: INetworkRepository
    ): SearchMonsterOnlineUseCase {
        return SearchMonsterOnlineUseCase(repository)
    }
}