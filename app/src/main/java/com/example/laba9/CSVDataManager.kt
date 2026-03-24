package com.example.laba9

import android.content.Context
import java.io.*
import java.text.SimpleDateFormat
import java.util.*

/**
 * Менеджер для работы с CSV файлами
 */
object CSVDataManager {

    private const val CSV_FILENAME = "participants.csv"

    /**
     * Экспорт участников в CSV
     */
    fun exportToCSV(context: Context, participants: List<String>): Boolean {
        return try {
            val file = File(context.filesDir, CSV_FILENAME)
            FileWriter(file).use { writer ->
                // Заголовок
                writer.write("Имя,Тип,Дата экспорта\n")

                // Данные
                val date = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                    .format(Date())

                participants.forEach { participant ->
                    val type = detectType(participant)
                    writer.write("$participant,$type,$date\n")
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Импорт участников из CSV
     */
    fun importFromCSV(context: Context): List<String> {
        return try {
            val file = File(context.filesDir, CSV_FILENAME)
            if (!file.exists()) return emptyList()

            val participants = mutableListOf<String>()
            BufferedReader(FileReader(file)).use { reader ->
                // Пропускаем заголовок
                reader.readLine()

                var line: String?
                while (reader.readLine().also { line = it } != null) {
                    val columns = line!!.split(",")
                    if (columns.isNotEmpty()) {
                        participants.add(columns[0]) // Первая колонка - имя
                    }
                }
            }
            participants.distinct() // Убираем дубликаты
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    /**
     * Информация о CSV файле
     */
    fun getCSVFileInfo(context: Context): String {
        val file = File(context.filesDir, CSV_FILENAME)
        return if (file.exists()) {
            "Размер: ${file.length()} байт\nПуть: ${file.absolutePath}"
        } else {
            "Файл не существует"
        }
    }

    /**
     * Удаление CSV файла
     */
    fun deleteCSVFile(context: Context): Boolean {
        val file = File(context.filesDir, CSV_FILENAME)
        return file.exists() && file.delete()
    }

    /**
     * Определение типа участника по имени
     */
    private fun detectType(name: String): String = when {
        name.contains("дракон", ignoreCase = true) -> "Босс"
        name.contains("орк", ignoreCase = true) ||
                name.contains("гоблин", ignoreCase = true) ||
                name.contains("скелет", ignoreCase = true) -> "Монстр"
        else -> "Игрок"
    }
}