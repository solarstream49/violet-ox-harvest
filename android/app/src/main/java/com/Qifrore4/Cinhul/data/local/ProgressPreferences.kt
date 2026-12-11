package com.Qifrore4.Cinhul.data.local

import android.content.Context
import android.content.SharedPreferences

class ProgressPreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("violet_ox_harvest", Context.MODE_PRIVATE)

    fun int(key: String, fallback: Int): Int = prefs.getInt(key, fallback)

    fun putInt(key: String, value: Int) {
        prefs.edit().putInt(key, value).apply()
    }

    fun string(key: String, fallback: String): String = prefs.getString(key, fallback) ?: fallback

    fun putString(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    companion object {
        const val KEY_BEST_OVERALL = "best_score_overall"
        const val KEY_BEST_FIELD = "best_score_field_"
        const val KEY_UNLOCKED = "unlocked_field"
        const val KEY_SELECTED = "selected_field"
        const val KEY_DIFFICULTY = "difficulty_mode"
        const val KEY_TOTAL_BUNDLES = "total_bundles"
    }
}
