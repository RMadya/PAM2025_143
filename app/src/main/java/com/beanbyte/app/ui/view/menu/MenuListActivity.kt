package com.beanbyte.app.ui.view.menu

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.GridLayoutManager
import com.beanbyte.app.R
import com.beanbyte.app.databinding.ActivityMenuListBinding
import com.beanbyte.app.ui.view.cart.CartActivity
import com.beanbyte.app.ui.view.history.OrderHistoryActivity
import com.beanbyte.app.ui.view.profile.ProfileActivity
import com.beanbyte.app.ui.viewmodel.MenuViewModel
import com.google.android.material.chip.Chip

/**
 * Activity untuk menampilkan daftar menu kopi
 */
class MenuListActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMenuListBinding
    private val viewModel: MenuViewModel by viewModels()
    private lateinit var menuAdapter: MenuAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.menu_kopi)
        
        setupRecyclerView()
        setupSearch()
        setupCategoryChips()
        observeViewModel()
        setupFab()
    }
    
    private fun setupRecyclerView() {
        menuAdapter = MenuAdapter { menu ->
            val intent = Intent(this, MenuDetailActivity::class.java)
            intent.putExtra("MENU_ID", menu.idMenu)
            startActivity(intent)
        }
        
        binding.rvMenu.apply {
            layoutManager = GridLayoutManager(this@MenuListActivity, 2)
            adapter = menuAdapter
        }
    }
    
    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }
            
            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrBlank()) {
                    viewModel.allMenu.observe(this@MenuListActivity) { menus ->
                        menuAdapter.submitList(menus)
                    }
                } else {
                    viewModel.searchMenu(newText).observe(this@MenuListActivity) { menus ->
                        menuAdapter.submitList(menus)
                    }
                }
                return true
            }
        })
    }
    
    private fun setupCategoryChips() {
        val categories = listOf("Semua", "Espresso", "Cold Brew", "Manual Brew")
        
        categories.forEach { category ->
            val chip = Chip(this).apply {
                text = category
                isCheckable = true
                setOnClickListener {
                    filterByCategory(category)
                }
            }
            binding.chipGroup.addView(chip)
        }
        
        // Select "Semua" by default
        (binding.chipGroup.getChildAt(0) as Chip).isChecked = true
    }
    
    private fun filterByCategory(category: String) {
        if (category == "Semua") {
            viewModel.allMenu.observe(this) { menus ->
                menuAdapter.submitList(menus)
            }
        } else {
            viewModel.getMenuByKategori(category).observe(this) { menus ->
                menuAdapter.submitList(menus)
            }
        }
    }
    
    private fun observeViewModel() {
        viewModel.allMenu.observe(this) { menus ->
            menuAdapter.submitList(menus)
        }
    }
    
    private fun setupFab() {
        binding.fabCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }
    
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_history -> {
                startActivity(Intent(this, OrderHistoryActivity::class.java))
                true
            }
            R.id.action_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
