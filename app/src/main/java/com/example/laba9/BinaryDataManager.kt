package com.example.laba9

import android.content.Context
import java.io.*
import java.text.SimpleDateFormat
import java.util.*

/**
 * Менеджер для работы с бинарными файлами (резервное копирование)
 */
object BinaryDataManager {

    private const val BINARY_FILENAME = "battle_backup.dat"

    data class BackupData(
        val participants: List<String>,
        val backupDate: Long,
        val version: String = "1.0"
    ) : Serializable

    /**
     * Создание резервной копии
     */
    fun createBackup(context: Context, participants: List<String>): Boolean {
        return try {
            val backupData = BackupData(
                participants = participants,
                backupDate = System.currentTimeMillis()
            )

            val file = File(context.filesDir, BINARY_FILENAME)
            ObjectOutputStream(FileOutputStream(file)).use { oos ->
                oos.writeObject(backupData)
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Восстановление из резервной копии
     */
    fun restoreFromBackup(context: Context): List<String> {
        return try {
            val file = File(context.filesDir, BINARY_FILENAME)
            if (!file.exists()) return emptyList()

            ObjectInputStream(FileInputStream(file)).use { ois ->
                val backupData = ois.readObject() as BackupData
                backupData.participants
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    /**
     * Информация о резервной копии
     */
    fun getBackupInfo(context: Context): String {
        val file = File(context.filesDir, BINARY_FILENAME)
        if (!file.exists()) {
            return "Файл не существует"
        }

        return try {
            ObjectInputStream(FileInputStream(file)).use { ois ->
                val backupData = ois.readObject() as BackupData
                val date = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                    .format(Date(backupData.backupDate))

                """
                Размер: ${file.length()} байт
                Дата: $date
                Участников: ${backupData.participants.size}
                Версия: ${backupData.version}
                """.trimIndent()
            }
        } catch (e: Exception) {
            "Ошибка чтения файла: ${e.message}"
        }
    }

    /**
     * Удаление резервной копии
     */
    fun deleteBackup(context: Context): Boolean {
        val file = File(context.filesDir, BINARY_FILENAME)
        return file.exists() && file.delete()
    }
}