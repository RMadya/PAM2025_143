package com.beanbyte.app.ui.view.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.beanbyte.app.R
import com.beanbyte.app.databinding.ActivityLoginBinding
import com.beanbyte.app.ui.view.menu.MenuListActivity
import com.beanbyte.app.ui.view.admin.AdminDashboardActivity
import com.beanbyte.app.ui.viewmodel.AuthViewModel
import com.beanbyte.app.ui.viewmodel.LoginResult

/**
 * Activity untuk login pengguna
 */
class LoginActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityLoginBinding
    private val viewModel: AuthViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        try {
            binding = ActivityLoginBinding.inflate(layoutInflater)
            setContentView(binding.root)
            
            // Cek apakah sudah login dengan error handling
            try {
                if (viewModel.isLoggedIn()) {
                    navigateToMain()
                    return
                }
            } catch (e: Exception) {
                // Jika ada error saat cek session, lanjutkan ke login screen
                android.util.Log.e("LoginActivity", "Error checking login status: ${e.message}", e)
            }
            
            setupListeners()
            observeViewModel()
        } catch (e: Exception) {
            android.util.Log.e("LoginActivity", "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Terjadi kesalahan saat memuat aplikasi", Toast.LENGTH_LONG).show()
            finish()
        }
    }
    
    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()
            viewModel.login(email, password)
        }
        
        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
    
    private fun observeViewModel() {
        viewModel.loginResult.observe(this) { result ->
            when (result) {
                is LoginResult.Success -> {
                    Toast.makeText(this, getString(R.string.berhasil_login), Toast.LENGTH_SHORT).show()
                    navigateToMain()
                }
                is LoginResult.Error -> {
                    Toast.makeText(this, result.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    
    private fun navigateToMain() {
        try {
            val intent = if (viewModel.getUserRole() == "admin") {
                Intent(this, AdminDashboardActivity::class.java)
            } else {
                Intent(this, MenuListActivity::class.java)
            }
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            android.util.Log.e("LoginActivity", "Error navigating: ${e.message}", e)
            Toast.makeText(this, "Terjadi kesalahan saat membuka halaman utama", Toast.LENGTH_SHORT).show()
        }
    }
}
