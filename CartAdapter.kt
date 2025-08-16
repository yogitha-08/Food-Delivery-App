package com.foodie.express.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.foodie.express.databinding.ItemCartBinding
import com.foodie.express.models.CartItem

class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onQuantityChange: (Int, Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(private val binding: ItemCartBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(cartItem: CartItem, position: Int, onQuantityChange: (Int, Int) -> Unit) {
            binding.tvFoodName.text = cartItem.foodItem.name
            binding.tvFoodPrice.text = "₹${cartItem.foodItem.price.toInt()}"
            binding.tvQuantity.text = cartItem.quantity.toString()
            binding.ivFoodImage.setImageResource(cartItem.foodItem.imageResource)

            binding.btnDecrease.setOnClickListener {
                val newQuantity = cartItem.quantity - 1
                onQuantityChange(position, newQuantity)
            }

            binding.btnIncrease.setOnClickListener {
                val newQuantity = cartItem.quantity + 1
                onQuantityChange(position, newQuantity)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(cartItems[position], position, onQuantityChange)
    }

    override fun getItemCount() = cartItems.size
}