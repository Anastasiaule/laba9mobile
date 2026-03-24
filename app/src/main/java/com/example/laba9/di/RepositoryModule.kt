package com.example.laba9.di

import android.content.Context
import com.example.laba9.data.database.MonsterDao
import com.example.laba9.data.database.ParticipantDao
import com.example.laba9.data.repositories.*
import com.example.laba9.domain.repositories.IDataExportRepository
import com.example.laba9.domain.repositories.IMonsterRepository
import com.example.laba9.domain.repositories.INetworkRepository
import com.example.laba9.domain.repositories.IParticipantRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideParticipantRepository(
        participantDao: ParticipantDao
    ): IParticipantRepository {
        return ParticipantRepositoryImpl(participantDao)
    }

    @Provides
    @Singleton
    fun provideMonsterRepository(
        monsterDao: MonsterDao
    ): IMonsterRepository {
        return MonsterRepositoryImpl(monsterDao)
    }

    @Provides
    @Singleton
    fun provideDataExportRepository(
        @ApplicationContext context: Context
    ): IDataExportRepository {
        return DataExportRepositoryImpl(context)
    }

    @Provides
    @Singleton
    fun provideNetworkRepository(): INetworkRepository {
        return NetworkRepositoryImpl()
    }
}