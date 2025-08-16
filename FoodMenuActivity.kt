package com.foodie.express.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.foodie.express.R
import com.foodie.express.adapters.FoodItemAdapter
import com.foodie.express.databinding.ActivityFoodMenuBinding
import com.foodie.express.models.CartItem
import com.foodie.express.models.FoodItem
import com.foodie.express.utils.DataRepository
import com.foodie.express.utils.PreferencesManager

class FoodMenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodMenuBinding
    private lateinit var preferencesManager: PreferencesManager
    private lateinit var foodItemAdapter: FoodItemAdapter
    private var cartItems = mutableListOf<CartItem>()
    private var storeId: Int = 0
    private var storeName: String = ""
    private var storeCity: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFoodMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferencesManager = PreferencesManager(this)

        getIntentData()
        setupToolbar()
        setupRecyclerView()
        setupClickListeners()
        loadCartItems()
        updateCartDisplay()
    }

    private fun getIntentData() {
        storeId = intent.getIntExtra("store_id", 0)
        storeName = intent.getStringExtra("store_name") ?: ""
        storeCity = intent.getStringExtra("store_city") ?: ""
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            title = getString(R.string.menu)
        }

        binding.tvStoreName.text = storeName
        binding.tvStoreLocation.text = storeCity
    }

    private fun setupRecyclerView() {
        val foodItems = DataRepository.getFoodItemsForStore(storeId)

        foodItemAdapter = FoodItemAdapter(foodItems) { foodItem ->
            addToCart(foodItem)
        }

        binding.rvFoodItems.apply {
            layoutManager = LinearLayoutManager(this@FoodMenuActivity)
            adapter = foodItemAdapter
        }
    }

    private fun setupClickListeners() {
        binding.btnViewCart.setOnClickListener {
            if (cartItems.isNotEmpty()) {
                val intent = Intent(this, CartActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun loadCartItems() {
        cartItems = preferencesManager.getCartItems().toMutableList()
    }

    private fun addToCart(foodItem: FoodItem) {
        val existingItem = cartItems.find { it.foodItem.id == foodItem.id }

        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(foodItem, 1, foodItem.price))
        }

        preferencesManager.saveCartItems(cartItems)
        updateCartDisplay()
        Toast.makeText(this, getString(R.string.added_to_cart), Toast.LENGTH_SHORT).show()
    }

    private fun updateCartDisplay() {
        val totalItems = cartItems.sumOf { it.quantity }
        binding.tvCartItemCount.text = if (totalItems > 0) {
            "$totalItems ${getString(R.string.items_in_cart)}"
        } else {
            getString(R.string.cart_empty)
        }

        binding.btnViewCart.isEnabled = totalItems > 0
    }

    override fun onResume() {
        super.onResume()
        loadCartItems()
        updateCartDisplay()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}