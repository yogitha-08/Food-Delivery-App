package com.foodie.express.models

data class FoodItem(
    val id: Int,
    val name: String,
    val price: Double,
    val imageResource: Int,
    val storeId: Int,
    val description: String = ""
)