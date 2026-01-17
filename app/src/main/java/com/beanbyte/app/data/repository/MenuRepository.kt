package com.beanbyte.app.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.beanbyte.app.data.model.Menu
import com.beanbyte.app.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository untuk operasi data menu
 * API-ONLY: Semua data dari XAMPP MySQL via API
 */
class MenuRepository {
    
    private val apiService = RetrofitClient.apiService
    
    // MutableLiveData untuk observasi
    private val _allMenu = MutableLiveData<List<Menu>>()
    val allMenu: LiveData<List<Menu>> = _allMenu
    
    private val _allKategori = MutableLiveData<List<String>>()
    val allKategori: LiveData<List<String>> = _allKategori
    
    /**
     * Get all menu dari API
     */
    suspend fun getAllMenu(): List<Menu> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getAllMenu()
                if (response.isSuccessful) {
                    val menuList = response.body() ?: emptyList()
                    _allMenu.postValue(menuList)
                    
                    // Extract unique categories
                    val categories = menuList.map { it.kategori }.distinct()
                    _allKategori.postValue(categories)
                    
                    return@withContext menuList
                }
                emptyList()
            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }
    }
    
    /**
     * Get menu by ID dari API
     */
    suspend fun getMenuById(idMenu: String): Menu? {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getMenuById(idMenu)
                if (response.isSuccessful) {
                    response.body()
                } else {
                    null
                }
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
    }
    
    /**
     * Get menu by kategori dari API
     */
    suspend fun getMenuByKategori(kategori: String): List<Menu> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getMenuByCategory(kategori)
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
     * Search menu dari API
     */
    suspend fun searchMenu(query: String): List<Menu> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.searchMenu(query)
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
     * Insert menu (admin) via API
     */
    suspend fun insertMenu(menu: Menu): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.createMenu(menu)
                response.isSuccessful && response.body()?.success == true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }
    
    /**
     * Update menu (admin) via API
     */
    suspend fun updateMenu(menu: Menu): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.updateMenu(menu)
                response.isSuccessful && response.body()?.success == true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }
    
    /**
     * Delete menu (admin) via API
     */
    suspend fun deleteMenu(menu: Menu): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.deleteMenu(menu.idMenu)
                response.isSuccessful && response.body()?.success == true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }
}
