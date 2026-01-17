package com.beanbyte.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.beanbyte.app.data.model.Menu
import com.beanbyte.app.data.model.CartItem
import com.beanbyte.app.data.repository.MenuRepository
import kotlinx.coroutines.launch

/**
 * ViewModel untuk menu kopi
 * API-ONLY: Menggunakan XAMPP MySQL
 */
class MenuViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = MenuRepository()
    
    val allMenu: LiveData<List<Menu>> = repository.allMenu
    val allKategori: LiveData<List<String>> = repository.allKategori
    
    private val _selectedMenu = MutableLiveData<Menu?>()
    val selectedMenu: LiveData<Menu?> = _selectedMenu
    
    // Keranjang belanja (in-memory)
    private val _cartItems = MutableLiveData<MutableList<CartItem>>(mutableListOf())
    val cartItems: LiveData<MutableList<CartItem>> = _cartItems
    
    private val _cartTotal = MutableLiveData<Int>(0)
    val cartTotal: LiveData<Int> = _cartTotal
    
    init {
        // Load menu dari API
        loadAllMenu()
    }
    
    private fun loadAllMenu() {
        viewModelScope.launch {
            repository.getAllMenu()
        }
    }
    
    /**
     * Dapatkan menu berdasarkan ID
     */
    fun getMenuById(idMenu: String) {
        viewModelScope.launch {
            val menu = repository.getMenuById(idMenu)
            _selectedMenu.value = menu
        }
    }
    
    
    /**
     * Filter menu berdasarkan kategori
     */
    fun getMenuByKategori(kategori: String) {
        viewModelScope.launch {
            val menus = repository.getMenuByKategori(kategori)
            // Update allMenu LiveData if needed
        }
    }
    
    /**
     * Cari menu berdasarkan query
     */
    fun searchMenu(query: String) {
        viewModelScope.launch {
            val menus = repository.searchMenu(query)
            // Update allMenu LiveData if needed
        }
    }
    
    /**
     * Tambah item ke keranjang
     */
    fun addToCart(menu: Menu, jumlah: Int = 1) {
        val currentCart = _cartItems.value ?: mutableListOf()
        
        // Cek apakah menu sudah ada di keranjang
        val existingItem = currentCart.find { it.menu.idMenu == menu.idMenu }
        
        if (existingItem != null) {
            // Update jumlah
            existingItem.jumlah += jumlah
        } else {
            // Tambah item baru
            currentCart.add(CartItem(menu, jumlah))
        }
        
        _cartItems.value = currentCart
        updateCartTotal()
    }
    
    /**
     * Update jumlah item di keranjang
     */
    fun updateCartItemQuantity(menuId: String, jumlah: Int) {
        val currentCart = _cartItems.value ?: return
        val item = currentCart.find { it.menu.idMenu == menuId }
        
        if (item != null) {
            if (jumlah > 0) {
                item.jumlah = jumlah
            } else {
                currentCart.remove(item)
            }
            _cartItems.value = currentCart
            updateCartTotal()
        }
    }
    
    /**
     * Hapus item dari keranjang
     */
    fun removeFromCart(menuId: String) {
        val currentCart = _cartItems.value ?: return
        currentCart.removeAll { it.menu.idMenu == menuId }
        _cartItems.value = currentCart
        updateCartTotal()
    }
    
    /**
     * Kosongkan keranjang
     */
    fun clearCart() {
        _cartItems.value = mutableListOf()
        _cartTotal.value = 0
    }
    
    /**
     * Hitung total harga keranjang
     */
    private fun updateCartTotal() {
        val total = _cartItems.value?.sumOf { it.subtotal } ?: 0
        _cartTotal.value = total
    }
    
    /**
     * Dapatkan jumlah item di keranjang
     */
    fun getCartItemCount(): Int {
        return _cartItems.value?.size ?: 0
    }
    
    // Admin functions
    
    /**
     * Tambah menu baru (admin)
     */
    fun insertMenu(menu: Menu, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                repository.insertMenu(menu)
                onResult(true)
            } catch (e: Exception) {
                onResult(false)
            }
        }
    }
    
    /**
     * Update menu (admin)
     */
    fun updateMenu(menu: Menu, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                repository.updateMenu(menu)
                onResult(true)
            } catch (e: Exception) {
                onResult(false)
            }
        }
    }
    
    /**
     * Hapus menu (admin)
     */
    fun deleteMenu(menu: Menu, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                repository.deleteMenu(menu)
                onResult(true)
            } catch (e: Exception) {
                onResult(false)
            }
        }
    }
}
