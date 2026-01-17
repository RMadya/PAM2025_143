package com.beanbyte.app.data.repository

import android.util.Log
import com.beanbyte.app.data.model.Pengguna
import com.beanbyte.app.data.model.LoginRequest
import com.beanbyte.app.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository untuk operasi data pengguna
 * API-ONLY: Semua data dari XAMPP MySQL via API
 */
class AuthRepository {
    
    private val apiService = RetrofitClient.apiService
    
    companion object {
        private const val TAG = "AuthRepository"
    }
    
    /**
     * Login pengguna via API
     * @return Pengguna object jika berhasil, null jika gagal
     * @throws Exception dengan pesan error yang user-friendly
     */
    suspend fun login(email: String, password: String): Pengguna? {
        return withContext(Dispatchers.IO) {
            try {
                Log.d(TAG, "Attempting login for email: $email")
                
                val response = apiService.login(LoginRequest(email, password))
                
                if (response.isSuccessful) {
                    val body = response.body()
                    Log.d(TAG, "Login response: success=${body?.success}, message=${body?.message}")
                    
                    if (body?.success == true && body.data != null) {
                        val userData = body.data
                        Log.d(TAG, "Login successful for user: ${userData.nama} (${userData.role})")
                        
                        // Create Pengguna object from API response
                        return@withContext Pengguna(
                            idUser = userData.idUser,
                            email = userData.email,
                            nama = userData.nama,
                            nomorHp = userData.nomorHp,
                            password = password,
                            role = userData.role
                        )
                    } else {
                        Log.w(TAG, "Login failed: ${body?.message}")
                        throw Exception(body?.message ?: "Email atau password salah")
                    }
                } else {
                    Log.e(TAG, "Login HTTP error: ${response.code()} - ${response.message()}")
                    throw Exception("Server error: ${response.message()}")
                }
            } catch (e: Exception) {
                Log.e(TAG, "Login exception: ${e.javaClass.simpleName} - ${e.message}", e)
                
                // Re-throw dengan pesan yang lebih user-friendly
                when (e) {
                    is java.net.UnknownHostException -> 
                        throw Exception("Tidak dapat terhubung ke server. Pastikan XAMPP berjalan dan IP address benar.")
                    is java.net.SocketTimeoutException -> 
                        throw Exception("Koneksi timeout. Periksa koneksi internet Anda.")
                    is java.net.ConnectException -> 
                        throw Exception("Gagal terhubung ke server. Pastikan backend XAMPP sudah berjalan.")
                    else -> throw e
                }
            }
        }
    }
    
    /**
     * Registrasi pengguna baru via API
     * @return true jika berhasil, false jika gagal
     * @throws Exception dengan pesan error yang user-friendly
     */
    suspend fun register(pengguna: Pengguna): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                Log.d(TAG, "Attempting registration for email: ${pengguna.email}")
                
                val response = apiService.register(pengguna)
                
                if (response.isSuccessful) {
                    val body = response.body()
                    Log.d(TAG, "Register response: success=${body?.success}, message=${body?.message}")
                    
                    if (body?.success == true) {
                        Log.d(TAG, "Registration successful for: ${pengguna.nama}")
                        return@withContext true
                    } else {
                        Log.w(TAG, "Registration failed: ${body?.message}")
                        throw Exception(body?.message ?: "Gagal mendaftar")
                    }
                } else {
                    Log.e(TAG, "Register HTTP error: ${response.code()} - ${response.message()}")
                    throw Exception("Server error: ${response.message()}")
                }
            } catch (e: Exception) {
                Log.e(TAG, "Register exception: ${e.javaClass.simpleName} - ${e.message}", e)
                
                // Re-throw dengan pesan yang lebih user-friendly
                when (e) {
                    is java.net.UnknownHostException -> 
                        throw Exception("Tidak dapat terhubung ke server. Pastikan XAMPP berjalan dan IP address benar.")
                    is java.net.SocketTimeoutException -> 
                        throw Exception("Koneksi timeout. Periksa koneksi internet Anda.")
                    is java.net.ConnectException -> 
                        throw Exception("Gagal terhubung ke server. Pastikan backend XAMPP sudah berjalan.")
                    else -> throw e
                }
            }
        }
    }
    
    /**
     * Cek apakah email sudah terdaftar
     * Note: Ini perlu endpoint baru di API atau cek saat register
     */
    suspend fun isEmailRegistered(email: String): Boolean {
        // Untuk sementara return false, bisa ditambahkan endpoint khusus
        // atau akan dicek di server saat register
        return false
    }
}
