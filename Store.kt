package com.foodie.express.models

data class Store(
    val id: Int,
    val name: String,
    val city: String,
    val specialty: String,
    val foodItems: List<FoodItem> = emptyList()
)