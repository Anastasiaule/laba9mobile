package com.example.laba9

import android.content.Context
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.*

/**
 * Менеджер для экспорта в XLS (табулированный формат)
 */
object XLSDataManager {

    private const val XLS_FILENAME = "battle_report.xls"

    /**
     * Экспорт в XLS (на самом деле TSV - Tab Separated Values)
     */
    fun exportToExcel(context: Context, participants: List<String>): Boolean {
        return try {
            val file = File(context.filesDir, XLS_FILENAME)
            FileWriter(file).use { writer ->
                // Заголовок
                writer.write("ОТЧЕТ ПО УЧАСТНИКАМ БОЯ\n")
                writer.write("Создан: ${SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())}\n\n")

                // Статистика
                val stats = calculateStats(participants)
                writer.write("СТАТИСТИКА:\n")
                writer.write("Всего участников:\t${stats.total}\n")
                writer.write("Игроки:\t${stats.players}\n")
                writer.write("Монстры:\t${stats.monsters}\n")
                writer.write("Боссы:\t${stats.bosses}\n\n")

                // Таблица участников
                writer.write("СПИСОК УЧАСТНИКОВ:\n")
                writer.write("Имя\tТип\tЗдоровье\tУрон\n")

                participants.forEach { participant ->
                    val type = detectType(participant)
                    val health = getHealth(type)
                    val damage = getDamage(type)
                    writer.write("$participant\t$type\t$health\t$damage\n")
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Информация о XLS файле
     */
    fun getXLSFileInfo(context: Context): String {
        val file = File(context.filesDir, XLS_FILENAME)
        return if (file.exists()) {
            "Размер: ${file.length()} байт\nПуть: ${file.absolutePath}"
        } else {
            "Файл не существует"
        }
    }

    /**
     * Удаление XLS файла
     */
    fun deleteXLSFile(context: Context): Boolean {
        val file = File(context.filesDir, XLS_FILENAME)
        return file.exists() && file.delete()
    }

    private data class Stats(
        val total: Int,
        val players: Int,
        val monsters: Int,
        val bosses: Int
    )

    private fun calculateStats(participants: List<String>): Stats {
        var players = 0
        var monsters = 0
        var bosses = 0

        participants.forEach { name ->
            when {
                name.contains("дракон", ignoreCase = true) -> bosses++
                name.contains("орк", ignoreCase = true) ||
                        name.contains("гоблин", ignoreCase = true) ||
                        name.contains("скелет", ignoreCase = true) -> monsters++
                else -> players++
            }
        }

        return Stats(
            total = participants.size,
            players = players,
            monsters = monsters,
            bosses = bosses
        )
    }

    private fun detectType(name: String): String = when {
        name.contains("дракон", ignoreCase = true) -> "Босс"
        name.contains("орк", ignoreCase = true) ||
                name.contains("гоблин", ignoreCase = true) ||
                name.contains("скелет", ignoreCase = true) -> "Монстр"
        else -> "Игрок"
    }

    private fun getHealth(type: String): String = when (type) {
        "Босс" -> "200"
        "Монстр" -> "50"
        else -> "100"
    }

    private fun getDamage(type: String): String = when (type) {
        "Босс" -> "40"
        "Монстр" -> "10"
        else -> "15"
    }
}