package com.beanbyte.app.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build

/**
 * Utility class untuk network operations
 */
object NetworkUtils {
    
    /**
     * Cek apakah device terhubung ke internet
     */
    fun isNetworkAvailable(context: Context): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val network = connectivityManager.activeNetwork ?: return false
            val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
            
            return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                   capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
        } else {
            @Suppress("DEPRECATION")
            val networkInfo = connectivityManager.activeNetworkInfo
            @Suppress("DEPRECATION")
            return networkInfo != null && networkInfo.isConnected
        }
    }
    
    /**
     * Get user-friendly error message dari exception
     */
    fun getErrorMessage(exception: Exception): String {
        return when {
            exception is java.net.UnknownHostException -> 
                "Tidak dapat terhubung ke server. Pastikan XAMPP berjalan dan IP address benar."
            exception is java.net.SocketTimeoutException -> 
                "Koneksi timeout. Periksa koneksi internet Anda."
            exception is java.net.ConnectException -> 
                "Gagal terhubung ke server. Pastikan backend XAMPP sudah berjalan."
            exception.message?.contains("Unable to resolve host") == true -> 
                "Tidak dapat menemukan server. Periksa konfigurasi IP address."
            else -> 
                "Terjadi kesalahan: ${exception.message ?: "Unknown error"}"
        }
    }
}
