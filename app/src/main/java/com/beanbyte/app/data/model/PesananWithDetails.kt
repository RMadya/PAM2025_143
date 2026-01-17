package com.beanbyte.app.data.model

import com.beanbyte.app.data.model.DetailPesanan
import com.beanbyte.app.data.model.Menu
import com.beanbyte.app.data.model.Pesanan

/**
 * Model untuk pesanan lengkap dengan detail item
 * Menggabungkan data pesanan dengan detail menu yang dipesan
 */
data class PesananWithDetails(
    val pesanan: Pesanan,
    val items: List<DetailPesananWithMenu>
)

/**
 * Model untuk detail pesanan dengan informasi menu
 */
data class DetailPesananWithMenu(
    val detail: DetailPesanan,
    val menu: Menu
)
