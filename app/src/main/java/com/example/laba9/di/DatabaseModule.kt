package com.example.laba9.di

import android.content.Context
import com.example.laba9.data.database.DaoMaster
import com.example.laba9.data.database.DaoSession
import com.example.laba9.data.database.MonsterDao
import com.example.laba9.data.database.ParticipantDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDaoSession(@ApplicationContext context: Context): DaoSession {
        val helper = DaoMaster.DevOpenHelper(context, "battle-db")
        val db = helper.writableDb
        return DaoMaster(db).newSession()
    }

    @Provides
    @Singleton
    fun provideParticipantDao(daoSession: DaoSession): ParticipantDao {
        return daoSession.participantDao
    }

    @Provides
    @Singleton
    fun provideMonsterDao(daoSession: DaoSession): MonsterDao {
        return daoSession.monsterDao
    }
}