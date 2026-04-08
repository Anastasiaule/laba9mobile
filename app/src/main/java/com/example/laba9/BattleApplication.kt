package com.example.laba9

import android.app.Application
import com.example.laba9.data.database.DatabaseManager
import com.example.laba9.data.network.NetworkClient
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class BattleApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Инициализация GreenDAO
        DatabaseManager.init(this)

        // Инициализация менеджера данных (SharedPreferences) - для совместимости
        BattleDataManager.initialize(this)

        // Инициализация сетевого клиента
        NetworkClient.init(this)
    }
}