package com.example.pr2
import android.content.Context

private const val PREFS_NAME = "sudoku_master_prefs"
private const val KEY_LOGIN = "key_login"

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun saveLogin(login: String) {
        prefs.edit().putString(KEY_LOGIN, login).apply()
    }

    fun getLogin(): String? = prefs.getString(KEY_LOGIN, null)

    fun clearLogin() {
        prefs.edit().remove(KEY_LOGIN).apply()
    }
}