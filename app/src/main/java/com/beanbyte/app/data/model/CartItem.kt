package com.beanbyte.app.data.model

import com.beanbyte.app.data.model.Menu

/**
 * Model untuk item di keranjang belanja
 * Menyimpan menu dan jumlah yang dipesan
 */
data class CartItem(
    val menu: Menu,
    var jumlah: Int = 1
) {
    val subtotal: Int
        get() = menu.harga * jumlah
}
