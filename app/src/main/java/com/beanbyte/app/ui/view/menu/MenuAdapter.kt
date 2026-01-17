package com.beanbyte.app.ui.view.menu

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.beanbyte.app.data.model.Menu
import com.beanbyte.app.databinding.ItemMenuBinding
import com.beanbyte.app.util.toRupiah

/**
 * Adapter untuk RecyclerView menu kopi
 */
class MenuAdapter(
    private val onItemClick: (Menu) -> Unit
) : ListAdapter<Menu, MenuAdapter.MenuViewHolder>(MenuDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding = ItemMenuBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MenuViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class MenuViewHolder(
        private val binding: ItemMenuBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(menu: Menu) {
            binding.apply {
                tvNamaMenu.text = menu.nama
                tvHarga.text = menu.harga.toRupiah()
                tvKategori.text = menu.kategori
                
                // TODO: Load image with Glide
                // Glide.with(itemView.context)
                //     .load(menu.gambar)
                //     .into(ivMenu)
                
                root.setOnClickListener {
                    onItemClick(menu)
                }
            }
        }
    }
    
    class MenuDiffCallback : DiffUtil.ItemCallback<Menu>() {
        override fun areItemsTheSame(oldItem: Menu, newItem: Menu): Boolean {
            return oldItem.idMenu == newItem.idMenu
        }
        
        override fun areContentsTheSame(oldItem: Menu, newItem: Menu): Boolean {
            return oldItem == newItem
        }
    }
}
