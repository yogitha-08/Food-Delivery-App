package com.foodie.express.models

data class Order(
    val cartItems: List<CartItem>,
    val subtotal: Double,
    val deliveryCharge: Double = 40.0,
    val serviceTax: Double,
    val totalAmount: Double,
    val deliveryAddress: String,
    val timestamp: Long = System.currentTimeMillis()
)