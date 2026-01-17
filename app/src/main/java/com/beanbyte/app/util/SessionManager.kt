package com.beanbyte.app.util

import android.content.Context
import android.content.SharedPreferences

/**
 * SessionManager untuk mengelola sesi pengguna
 * Menyimpan informasi login menggunakan SharedPreferences
 */
class SessionManager(context: Context) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREF_NAME,
        Context.MODE_PRIVATE
    )
    
    companion object {
        private const val PREF_NAME = "BeanByteSession"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_USER_ID = "userId"
        private const val KEY_USER_EMAIL = "userEmail"
        private const val KEY_USER_NAME = "userName"
        private const val KEY_USER_ROLE = "userRole"
    }
    
    /**
     * Simpan sesi login pengguna
     */
    fun createLoginSession(userId: String, email: String, nama: String, role: String) {
        prefs.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, true)
            putString(KEY_USER_ID, userId)
            putString(KEY_USER_EMAIL, email)
            putString(KEY_USER_NAME, nama)
            putString(KEY_USER_ROLE, role)
            apply()
        }
    }
    
    /**
     * Cek apakah pengguna sudah login
     */
    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }
    
    /**
     * Dapatkan ID pengguna yang sedang login
     */
    fun getUserId(): String? {
        return prefs.getString(KEY_USER_ID, null)
    }
    
    /**
     * Dapatkan email pengguna yang sedang login
     */
    fun getUserEmail(): String? {
        return prefs.getString(KEY_USER_EMAIL, null)
    }
    
    /**
     * Dapatkan nama pengguna yang sedang login
     */
    fun getUserName(): String? {
        return prefs.getString(KEY_USER_NAME, null)
    }
    
    /**
     * Dapatkan role pengguna yang sedang login
     */
    fun getUserRole(): String? {
        return prefs.getString(KEY_USER_ROLE, null)
    }
    
    /**
     * Cek apakah pengguna adalah admin
     */
    fun isAdmin(): Boolean {
        return getUserRole() == "admin"
    }
    
    /**
     * Hapus sesi login (logout)
     */
    fun logout() {
        prefs.edit().clear().apply()
    }
}
