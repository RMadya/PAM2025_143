package com.beanbyte.app.data.model

/**
 * Data class untuk Pengguna (User)
 * Digunakan untuk komunikasi dengan API XAMPP
 */
data class Pengguna(
    val idUser: String = "",
    val email: String,
    val nama: String,
    val nomorHp: String? = null,
    val password: String,
    val role: String = "user"
)

/**
 * Data class untuk Menu (Coffee Item)
 */
data class Menu(
    val idMenu: String = "",
    val namaMenu: String,
    val kategori: String,
    val harga: Double,
    val deskripsi: String? = null,
    val gambarUrl: String? = null,
    val stok: Int = 0,
    val tersedia: Boolean = true
)

/**
 * Data class untuk Pesanan (Order)
 */
data class Pesanan(
    val idPesanan: String = "",
    val idUser: String,
    val tanggalPesanan: String,
    val totalHarga: Double,
    val status: String = "pending", // pending, processing, ready, completed, cancelled
    val catatan: String? = null,
    val detailPesanan: List<DetailPesanan>? = null
)

/**
 * Data class untuk Detail Pesanan (Order Item)
 */
data class DetailPesanan(
    val idDetailPesanan: String = "",
    val idPesanan: String = "",
    val idMenu: String,
    val namaMenu: String,
    val jumlah: Int,
    val harga: Double,
    val subtotal: Double
)

// ========== API Request/Response Models ==========

/**
 * Request model untuk login
 */
data class LoginRequest(
    val email: String,
    val password: String
)

/**
 * Response model untuk login
 */
data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: UserData? = null
)

/**
 * User data dari API response
 */
data class UserData(
    val idUser: String,
    val email: String,
    val nama: String,
    val nomorHp: String?,
    val role: String
)
