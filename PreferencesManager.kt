package com.foodie.express.utils

import android.content.Context
import android.content.SharedPreferences
import com.foodie.express.models.User
import com.foodie.express.models.CartItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = 
        context.getSharedPreferences("foodie_express_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val KEY_USER_DATA = "user_data"
        private const val KEY_CART_ITEMS = "cart_items"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }

    fun saveUser(user: User) {
        prefs.edit().apply {
            putString(KEY_USER_DATA, gson.toJson(user))
            putBoolean(KEY_IS_LOGGED_IN, true)
            apply()
        }
    }

    fun getUser(): User? {
        val userJson = prefs.getString(KEY_USER_DATA, null)
        return if (userJson != null) {
            gson.fromJson(userJson, User::class.java)
        } else null
    }

    fun saveCartItems(cartItems: List<CartItem>) {
        prefs.edit().apply {
            putString(KEY_CART_ITEMS, gson.toJson(cartItems))
            apply()
        }
    }

    fun getCartItems(): List<CartItem> {
        val cartJson = prefs.getString(KEY_CART_ITEMS, null)
        return if (cartJson != null) {
            val type = object : TypeToken<List<CartItem>>() {}.type
            gson.fromJson(cartJson, type) ?: emptyList()
        } else emptyList()
    }

    fun clearCart() {
        prefs.edit().remove(KEY_CART_ITEMS).apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun logout() {
        prefs.edit().clear().apply()
    }
}