package com.foodie.express.models

data class CartItem(
    val foodItem: FoodItem,
    var quantity: Int,
    val totalPrice: Double
) {
    fun calculateTotal(): Double = foodItem.price * quantity
}