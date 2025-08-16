package com.foodie.express.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.foodie.express.databinding.ActivityOrderConfirmationBinding

class OrderConfirmationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderConfirmationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayOrderDetails()
        setupClickListeners()
    }

    private fun displayOrderDetails() {
        val totalAmount = intent.getDoubleExtra("total_amount", 0.0)
        val deliveryAddress = intent.getStringExtra("delivery_address") ?: ""

        binding.tvOrderTotal.text = "₹${totalAmount.toInt()}"
        binding.tvDeliveryAddress.text = deliveryAddress
    }

    private fun setupClickListeners() {
        binding.btnContinueShopping.setOnClickListener {
            // Navigate back to location selection or main screen
            val intent = Intent(this, LocationSelectionActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    override fun onBackPressed() {
        // Prevent going back to cart after order is placed
        val intent = Intent(this, LocationSelectionActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}