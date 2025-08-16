package com.foodie.express.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.foodie.express.databinding.ItemFoodBinding
import com.foodie.express.models.FoodItem

class FoodItemAdapter(
    private val foodItems: List<FoodItem>,
    private val onAddToCart: (FoodItem) -> Unit
) : RecyclerView.Adapter<FoodItemAdapter.FoodItemViewHolder>() {

    class FoodItemViewHolder(private val binding: ItemFoodBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(foodItem: FoodItem, onAddToCart: (FoodItem) -> Unit) {
            binding.tvFoodName.text = foodItem.name
            binding.tvFoodDescription.text = foodItem.description
            binding.tvFoodPrice.text = "₹${foodItem.price.toInt()}"
            binding.ivFoodImage.setImageResource(foodItem.imageResource)

            binding.btnAddToCart.setOnClickListener {
                onAddToCart(foodItem)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodItemViewHolder {
        val binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodItemViewHolder, position: Int) {
        holder.bind(foodItems[position], onAddToCart)
    }

    override fun getItemCount() = foodItems.size
}