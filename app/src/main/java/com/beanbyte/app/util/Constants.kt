package com.beanbyte.app.util

/**
 * Constants untuk aplikasi BeanByte
 * Menyimpan konstanta yang digunakan di seluruh aplikasi
 */
object Constants {
    
    // Database
    const val DATABASE_NAME = "beanbyte_database"
    
    // User Roles
    const val ROLE_USER = "user"
    const val ROLE_ADMIN = "admin"
    
    // Order Status
    const val STATUS_MENUNGGU = "Menunggu"
    const val STATUS_DIPROSES = "Diproses"
    const val STATUS_SIAP_DIAMBIL = "Siap Diambil"
    const val STATUS_SELESAI = "Selesai"
    
    // Pickup Methods
    const val METODE_DINE_IN = "Dine in"
    const val METODE_TAKE_AWAY = "Take Away"
    
    // Menu Categories
    const val KATEGORI_ESPRESSO = "Espresso"
    const val KATEGORI_COLD_BREW = "Cold Brew"
    const val KATEGORI_MANUAL_BREW = "Manual Brew"
    
    // Intent Extras
    const val EXTRA_MENU_ID = "extra_menu_id"
    const val EXTRA_PESANAN_ID = "extra_pesanan_id"
    
    // Request Codes
    const val REQUEST_CODE_LOGIN = 1001
    const val REQUEST_CODE_CHECKOUT = 1002
}
