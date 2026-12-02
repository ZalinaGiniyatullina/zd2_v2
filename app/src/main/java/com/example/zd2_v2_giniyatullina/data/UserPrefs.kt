package com.example.zd2_v2_giniyatullina.data

import android.content.Context
import org.json.JSONObject

//Сохранение информации о пользователе в SharedPreferences
//Данные хранятся в виде JSON-строки

object UserPrefs {

    private const val FILE_NAME = "user_prefs"
    private const val KEY_USER = "user"

    //Сохраняет имя и пароль пользователя в формате JSON
    fun save(context: Context, name: String, password: String) {
        val json = JSONObject()
            .put("name", name)
            .put("password", password)
            .put("loginTime", System.currentTimeMillis())

        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_USER, json.toString())
            .apply()
    }

    //Читает JSON пользователя (или null, если его нет)
    fun load(context: Context): JSONObject? {
        val string = context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
            .getString(KEY_USER, null) ?: return null
        return JSONObject(string)
    }

    //Имя пользователя для приветствия
    fun getName(context: Context): String {
        return load(context)?.optString("name", "") ?: ""
    }

    //Выход из аккаунта
    fun clear(context: Context) {
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
            .edit()
            .clear()
            .apply()
    }
}
