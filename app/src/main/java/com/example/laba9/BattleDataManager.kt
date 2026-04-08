package com.example.laba9

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences

object BattleDataManager {
    private const val PREFS_NAME = "battle_data"
    private const val KEY_PARTICIPANTS = "participants"

    private val _participants = mutableListOf<String>()
    val participants: List<String> get() = _participants.toList()

    fun initialize(context: Context) {
        loadFromPrefs(context)
    }

    private fun loadFromPrefs(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedParticipants = prefs.getStringSet(KEY_PARTICIPANTS, setOf()) ?: setOf()
        _participants.clear()
        _participants.addAll(savedParticipants)
    }

    fun saveToPrefs(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putStringSet(KEY_PARTICIPANTS, _participants.toSet()).apply()
    }

    fun addParticipant(name: String): Boolean {
        return if (!_participants.contains(name)) {
            _participants.add(name)
            true
        } else {
            false
        }
    }

    fun notifyDataChanged(context: Context) {
        val intent = Intent("DATA_CHANGED")
        context.sendBroadcast(intent)
    }
}