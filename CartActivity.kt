package com.foodie.express.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.foodie.express.R
import com.foodie.express.adapters.CartAdapter
import com.foodie.express.databinding.ActivityCartBinding
import com.foodie.express.models.CartItem
import com.foodie.express.models.Order
import com.foodie.express.utils.PreferencesManager

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var preferencesManager: PreferencesManager
    private lateinit var cartAdapter: CartAdapter
    private var cartItems = mutableListOf<CartItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferencesManager = PreferencesManager(this)

        setupToolbar()
        loadCartItems()
        setupRecyclerView()
        setupClickListeners()
        calculateBill()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun loadCartItems() {
        cartItems = preferencesManager.getCartItems().toMutableList()
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(cartItems) { position, newQuantity ->
            updateCartItem(position, newQuantity)
        }

        binding.rvCartItems.apply {
            layoutManager = LinearLayoutManager(this@CartActivity)
            adapter = cartAdapter
        }
    }

    private fun setupClickListeners() {
        binding.btnConfirmOrder.setOnClickListener {
            val address = binding.etAddress.text.toString().trim()

            if (address.isEmpty()) {
                Toast.makeText(this, getString(R.string.address_required), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (cartItems.isEmpty()) {
                Toast.makeText(this, getString(R.string.cart_empty_message), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            proceedToOrder(address)
        }
    }

    private fun updateCartItem(position: Int, newQuantity: Int) {
        if (newQuantity <= 0) {
            cartItems.removeAt(position)
            cartAdapter.notifyItemRemoved(position)
        } else {
            cartItems[position].quantity = newQuantity
            cartAdapter.notifyItemChanged(position)
        }

        preferencesManager.saveCartItems(cartItems)
        calculateBill()

        if (cartItems.isEmpty()) {
            finish() // Go back if cart becomes empty
        }
    }

    private fun calculateBill() {
        val subtotal = cartItems.sumOf { it.foodItem.price * it.quantity }
        val deliveryCharge = 40.0
        val serviceTax = subtotal * 0.05 // 5% service tax
        val totalAmount = subtotal + deliveryCharge + serviceTax

        binding.tvSubtotal.text = "₹${subtotal.toInt()}"
        binding.tvDeliveryCharge.text = "₹${deliveryCharge.toInt()}"
        binding.tvServiceTax.text = "₹${serviceTax.toInt()}"
        binding.tvTotalAmount.text = "₹${totalAmount.toInt()}"
    }

    private fun proceedToOrder(address: String) {
        val subtotal = cartItems.sumOf { it.foodItem.price * it.quantity }
        val deliveryCharge = 40.0
        val serviceTax = subtotal * 0.05
        val totalAmount = subtotal + deliveryCharge + serviceTax

        val order = Order(
            cartItems = cartItems.toList(),
            subtotal = subtotal,
            deliveryCharge = deliveryCharge,
            serviceTax = serviceTax,
            totalAmount = totalAmount,
            deliveryAddress = address
        )

        // Update user address
        val user = preferencesManager.getUser()
        if (user != null) {
            val updatedUser = user.copy(address = address)
            preferencesManager.saveUser(updatedUser)
        }

        // Navigate to Order Confirmation
        val intent = Intent(this, OrderConfirmationActivity::class.java)
        intent.putExtra("total_amount", totalAmount)
        intent.putExtra("delivery_address", address)
        startActivity(intent)

        // Clear cart
        preferencesManager.clearCart()
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}