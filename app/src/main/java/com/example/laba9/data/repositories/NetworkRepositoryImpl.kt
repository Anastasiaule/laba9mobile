package com.example.laba9.data.repositories

import com.example.laba9.domain.repositories.INetworkRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class NetworkRepositoryImpl : INetworkRepository {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    override suspend fun searchMonster(name: String): INetworkRepository.NetworkMonsterResult {
        return withContext(Dispatchers.IO) {
            val url = "https://www.dnd5eapi.co/api/monsters/${name.lowercase()}"

            val request = Request.Builder()
                .url(url)
                .header("User-Agent", "BattleTrackerDnD/1.0")
                .header("Accept", "application/json")
                .build()

            val response = client.newCall(request).execute()

            if (!response.isSuccessful) {
                throw Exception("Монстр '$name' не найден")
            }

            val jsonString = response.body?.string()
                ?: throw Exception("Пустой ответ от сервера")

            val json = JSONObject(jsonString)

            var armorClass = 10
            val armorClassArray = json.optJSONArray("armor_class")
            if (armorClassArray != null && armorClassArray.length() > 0) {
                armorClass = armorClassArray.getJSONObject(0).optInt("value", 10)
            }

            val actions = buildString {
                val actionsArray = json.optJSONArray("actions")
                if (actionsArray != null) {
                    for (i in 0 until minOf(actionsArray.length(), 3)) {
                        val action = actionsArray.getJSONObject(i)
                        append("⚔️ ${action.optString("name")}\n")
                        action.optString("desc").take(100).let { desc ->
                            if (desc.isNotEmpty()) append("   $desc\n")
                        }
                        append("\n")
                    }
                }
            }

            INetworkRepository.NetworkMonsterResult(
                name = json.optString("name", name),
                hitPoints = json.optInt("hit_points", 0),
                armorClass = armorClass,
                challengeRating = json.optDouble("challenge_rating", 0.0),
                type = json.optString("type", "Гуманоид"),
                size = json.optString("size", "Средний"),
                alignment = json.optString("alignment", "Нейтральный"),
                strength = json.optInt("strength", 10),
                dexterity = json.optInt("dexterity", 10),
                constitution = json.optInt("constitution", 10),
                intelligence = json.optInt("intelligence", 10),
                wisdom = json.optInt("wisdom", 10),
                charisma = json.optInt("charisma", 10),
                actions = actions
            )
        }
    }

    override suspend fun monsterExists(name: String): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val url = "https://www.dnd5eapi.co/api/monsters/${name.lowercase()}"
                val request = Request.Builder().url(url).build()
                val response = client.newCall(request).execute()
                response.isSuccessful
            } catch (e: Exception) {
                false
            }
        }
    }
}