package com.beanbyte.app.data.repository

import com.beanbyte.app.data.model.DetailPesanan
import com.beanbyte.app.data.model.Pesanan
import com.beanbyte.app.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository untuk operasi data pesanan
 * API-ONLY: Semua data dari XAMPP MySQL via API
 */
class PesananRepository {
    
    private val apiService = RetrofitClient.apiService
    
    /**
     * Get all pesanan (admin) dari API
     */
    suspend fun getAllPesanan(): List<Pesanan> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getAllPesanan()
                if (response.isSuccessful) {
                    response.body() ?: emptyList()
                } else {
                    emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }
    }
    
    /**
     * Get pesanan by user dari API
     */
    suspend fun getPesananByUser(idUser: String): List<Pesanan> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPesananByUser(idUser)
                if (response.isSuccessful) {
                    response.body() ?: emptyList()
                } else {
                    emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }
    }
    
    /**
     * Create pesanan baru via API
     */
    suspend fun createPesanan(pesanan: Pesanan, items: List<DetailPesanan>): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                // Note: API endpoint perlu menerima pesanan dengan items
                val response = apiService.createPesanan(pesanan)
                response.isSuccessful && response.body()?.success == true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }
    
    /**
     * Update status pesanan (admin) via API
     */
    suspend fun updatePesananStatus(idPesanan: String, status: String): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.updatePesananStatus(idPesanan, status)
                response.isSuccessful && response.body()?.success == true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }
}
