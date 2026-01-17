package com.beanbyte.app.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.beanbyte.app.data.model.Pengguna
import com.beanbyte.app.data.repository.AuthRepository
import com.beanbyte.app.util.SessionManager
import kotlinx.coroutines.launch

/**
 * ViewModel untuk autentikasi (login & register)
 * API-ONLY: Menggunakan XAMPP MySQL
 */
class AuthViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = AuthRepository()
    private val sessionManager: SessionManager = SessionManager(application)
    
    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _loginResult
    
    private val _registerResult = MutableLiveData<RegisterResult>()
    val registerResult: LiveData<RegisterResult> = _registerResult
    
    /**
     * Login pengguna
     */
    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                // Validasi input
                if (email.isBlank() || password.isBlank()) {
                    _loginResult.value = LoginResult.Error("Email dan password tidak boleh kosong")
                    return@launch
                }
                
                val pengguna = repository.login(email, password)
                if (pengguna != null) {
                    // Simpan sesi dengan error handling
                    try {
                        sessionManager.createLoginSession(
                            pengguna.idUser,
                            pengguna.email,
                            pengguna.nama,
                            pengguna.role
                        )
                        _loginResult.value = LoginResult.Success(pengguna)
                    } catch (e: Exception) {
                        Log.e("AuthViewModel", "Error saving session: ${e.message}", e)
                        _loginResult.value = LoginResult.Error("Gagal menyimpan sesi login")
                    }
                } else {
                    _loginResult.value = LoginResult.Error("Email atau password salah")
                }
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Login error: ${e.message}", e)
                _loginResult.value = LoginResult.Error(e.message ?: "Terjadi kesalahan saat login")
            }
        }
    }
    
    /**
     * Registrasi pengguna baru
     */
    fun register(email: String, nama: String, nomorHp: String, password: String, confirmPassword: String) {
        viewModelScope.launch {
            try {
                // Validasi input
                if (email.isBlank() || nama.isBlank() || password.isBlank()) {
                    _registerResult.value = RegisterResult.Error("Semua field harus diisi")
                    return@launch
                }
                
                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    _registerResult.value = RegisterResult.Error("Format email tidak valid")
                    return@launch
                }
                
                if (password.length < 6) {
                    _registerResult.value = RegisterResult.Error("Password minimal 6 karakter")
                    return@launch
                }
                
                if (password != confirmPassword) {
                    _registerResult.value = RegisterResult.Error("Password tidak sama")
                    return@launch
                }
                
                // Cek apakah email sudah terdaftar
                if (repository.isEmailRegistered(email)) {
                    _registerResult.value = RegisterResult.Error("Email sudah terdaftar")
                    return@launch
                }
                
                // Buat pengguna baru
                val pengguna = Pengguna(
                    email = email,
                    nama = nama,
                    nomorHp = nomorHp.ifBlank { null },
                    password = password,
                    role = "user"
                )
                
                val success = repository.register(pengguna)
                if (success) {
                    _registerResult.value = RegisterResult.Success
                } else {
                    _registerResult.value = RegisterResult.Error("Gagal mendaftar")
                }
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Register error: ${e.message}", e)
                _registerResult.value = RegisterResult.Error(e.message ?: "Terjadi kesalahan saat mendaftar")
            }
        }
    }
    
    /**
     * Logout pengguna
     */
    fun logout() {
        sessionManager.logout()
    }
    
    /**
     * Cek apakah pengguna sudah login
     */
    fun isLoggedIn(): Boolean {
        return sessionManager.isLoggedIn()
    }
    
    /**
     * Dapatkan role pengguna
     */
    fun getUserRole(): String? {
        return sessionManager.getUserRole()
    }
}

/**
 * Sealed class untuk hasil login
 */
sealed class LoginResult {
    data class Success(val pengguna: Pengguna) : LoginResult()
    data class Error(val message: String) : LoginResult()
}

/**
 * Sealed class untuk hasil registrasi
 */
sealed class RegisterResult {
    object Success : RegisterResult()
    data class Error(val message: String) : RegisterResult()
}
