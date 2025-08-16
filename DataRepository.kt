package com.foodie.express.utils

import com.foodie.express.models.Store
import com.foodie.express.models.FoodItem
import com.foodie.express.R

object DataRepository {

    fun getCitiesWithStores(): Map<String, List<Store>> {
        return mapOf(
            "Chennai" to listOf(
                Store(1, "South Spice Corner", "Chennai", "Traditional South Indian"),
                Store(2, "Marina Food Hub", "Chennai", "Coastal Delicacies"),
                Store(3, "Chennai Express Kitchen", "Chennai", "Fast Food"),
                Store(4, "Dosa Palace", "Chennai", "Authentic Dosas"),
                Store(5, "Chettinad Kitchen", "Chennai", "Spicy Chettinad Cuisine")
            ),
            "Bangalore" to listOf(
                Store(6, "Garden City Bites", "Bangalore", "Multi-cuisine"),
                Store(7, "Techie's Tiffin", "Bangalore", "Quick Meals"),
                Store(8, "Bangalore Biriyani House", "Bangalore", "Biriyani Varieties"),
                Store(9, "Silicon Valley Snacks", "Bangalore", "Continental Food"),
                Store(10, "Mysore Delights", "Bangalore", "Karnataka Specials")
            ),
            "Delhi" to listOf(
                Store(11, "Capital Kitchen", "Delhi", "North Indian"),
                Store(12, "Delhi Street Food", "Delhi", "Chaat & Snacks"),
                Store(13, "Mughlai Darbar", "Delhi", "Mughlai Cuisine"),
                Store(14, "Connaught Cafe", "Delhi", "Continental"),
                Store(15, "Chandni Chowk Corner", "Delhi", "Traditional Delhi Food")
            ),
            "Mumbai" to listOf(
                Store(16, "Bollywood Bites", "Mumbai", "Mumbai Street Food"),
                Store(17, "Marine Drive Meals", "Mumbai", "Coastal Food"),
                Store(18, "Local Train Tiffin", "Mumbai", "Quick Snacks"),
                Store(19, "Gateway Grills", "Mumbai", "Grilled Items"),
                Store(20, "Vada Pav Junction", "Mumbai", "Mumbai Specials")
            ),
            "Kolkata" to listOf(
                Store(21, "City of Joy Kitchen", "Kolkata", "Bengali Cuisine"),
                Store(22, "Park Street Pantry", "Kolkata", "Continental & Chinese"),
                Store(23, "Howrah Bridge Bites", "Kolkata", "Street Food"),
                Store(24, "Rosogolla Corner", "Kolkata", "Bengali Sweets & Snacks"),
                Store(25, "Fish & Rice Paradise", "Kolkata", "Bengali Fish Curry")
            )
        )
    }

    fun getFoodItemsForStore(storeId: Int): List<FoodItem> {
        val basePrices = mapOf(
            "Pizza" to 299.0,
            "Burger" to 149.0,
            "French Fries" to 99.0,
            "Coke" to 45.0,
            "Momos" to 120.0,
            "Sandwich" to 89.0
        )

        val foodIcons = mapOf(
            "Pizza" to R.drawable.ic_pizza,
            "Burger" to R.drawable.ic_burger,
            "French Fries" to R.drawable.ic_fries,
            "Coke" to R.drawable.ic_coke,
            "Momos" to R.drawable.ic_momos,
            "Sandwich" to R.drawable.ic_sandwich
        )

        // Create price variations for different stores (±20%)
        val priceMultiplier = when (storeId % 5) {
            0 -> 0.8  // 20% discount
            1 -> 0.9  // 10% discount
            2 -> 1.0  // Base price
            3 -> 1.1  // 10% premium
            4 -> 1.2  // 20% premium
            else -> 1.0
        }

        return basePrices.mapIndexed { index, (name, basePrice) ->
            FoodItem(
                id = storeId * 10 + index,
                name = name,
                price = basePrice * priceMultiplier,
                imageResource = foodIcons[name] ?: R.drawable.ic_pizza,
                storeId = storeId,
                description = "Delicious $name prepared fresh"
            )
        }
    }

    fun getValidOTPs(): List<String> {
        return listOf("123456", "111111", "000000", "654321", "999999", "888888")
    }
}