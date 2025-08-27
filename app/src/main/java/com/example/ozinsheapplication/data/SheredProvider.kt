package com.example.ozinsheapplication.data

import android.content.Context
import android.content.SharedPreferences

class SheredProvider(private val context: Context) {
    private val shered_token = "SAVE_TOKEN"

    private val preference: SharedPreferences
        get() = context.getSharedPreferences("APP_PREFERENCES", Context.MODE_PRIVATE)


    fun saveToken(token: String) {
        preference.edit().putString(shered_token, token).apply()
    }
    fun getToken():String {
        return preference.getString(shered_token, "without_token").toString()
    }
    fun cleardShered() {
        preference.edit().clear().apply()
    }

}