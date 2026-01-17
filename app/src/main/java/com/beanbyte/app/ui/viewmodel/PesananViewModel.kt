package com.beanbyte.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.beanbyte.app.data.model.DetailPesanan
import com.beanbyte.app.data.model.Pesanan
import com.beanbyte.app.data.model.CartItem
import com.beanbyte.app.data.repository.PesananRepository
import com.beanbyte.app.util.Constants
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

/**
 * ViewModel untuk pesanan
 * API-ONLY: Menggunakan XAMPP MySQL
 */
class PesananViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = PesananRepository()
    
    private val _createOrderResult = MutableLiveData<OrderResult>()
    val createOrderResult: LiveData<OrderResult> = _createOrderResult
    
    private val _pesananList = MutableLiveData<List<Pesanan>>()
    val pesananList: LiveData<List<Pesanan>> = _pesananList
    
    
    /**
     * Dapatkan semua pesanan (admin)
     */
    fun getAllPesanan() {
        viewModelScope.launch {
            try {
                val result = repository.getAllPesanan()
                _pesananList.value = result
            } catch (e: Exception) {
                _pesananList.value = emptyList()
            }
        }
    }
    
    /**
     * Dapatkan pesanan berdasarkan user
     */
    fun getPesananByUser(idUser: String) {
        viewModelScope.launch {
            try {
                val result = repository.getPesananByUser(idUser)
                _pesananList.value = result
            } catch (e: Exception) {
                _pesananList.value = emptyList()
            }
        }
    }
    
    /**
     * Buat pesanan baru
     */
    fun createPesanan(
        idUser: String,
        cartItems: List<CartItem>,
        catatan: String? = null
    ) {
        viewModelScope.launch {
            try {
                if (cartItems.isEmpty()) {
                    _createOrderResult.value = OrderResult.Error("Keranjang kosong")
                    return@launch
                }
                
                // Hitung total harga
                val totalHarga = cartItems.sumOf { it.subtotal }
                
                // Format tanggal
                val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                val tanggalPesanan = dateFormat.format(Date())
                
                // Buat detail pesanan
                val detailList = cartItems.map { cartItem ->
                    DetailPesanan(
                        idMenu = cartItem.menu.idMenu,
                        namaMenu = cartItem.menu.namaMenu,
                        jumlah = cartItem.jumlah,
                        harga = cartItem.menu.harga,
                        subtotal = cartItem.subtotal
                    )
                }
                
                // Buat pesanan
                val pesanan = Pesanan(
                    idUser = idUser,
                    tanggalPesanan = tanggalPesanan,
                    totalHarga = totalHarga,
                    status = Constants.STATUS_MENUNGGU,
                    catatan = catatan,
                    detailPesanan = detailList
                )
                
                // Simpan via API
                val success = repository.createPesanan(pesanan, detailList)
                if (success) {
                    _createOrderResult.value = OrderResult.Success(pesanan.idPesanan)
                } else {
                    _createOrderResult.value = OrderResult.Error("Gagal membuat pesanan")
                }
            } catch (e: Exception) {
                _createOrderResult.value = OrderResult.Error("Gagal membuat pesanan: ${e.message}")
            }
        }
    }
    
    /**
     * Update status pesanan (admin)
     */
    fun updateStatus(idPesanan: String, status: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                val success = repository.updatePesananStatus(idPesanan, status)
                onResult(success)
            } catch (e: Exception) {
                onResult(false)
            }
        }
    }
}

/**
 * Sealed class untuk hasil pembuatan pesanan
 */
sealed class OrderResult {
    data class Success(val idPesanan: String) : OrderResult()
    data class Error(val message: String) : OrderResult()
}
