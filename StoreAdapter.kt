package com.foodie.express.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.foodie.express.databinding.ItemStoreBinding
import com.foodie.express.models.Store

class StoreAdapter(
    private var stores: List<Store>,
    private val onStoreClick: (Store) -> Unit
) : RecyclerView.Adapter<StoreAdapter.StoreViewHolder>() {

    class StoreViewHolder(private val binding: ItemStoreBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(store: Store, onStoreClick: (Store) -> Unit) {
            binding.tvStoreName.text = store.name
            binding.tvStoreSpecialty.text = store.specialty

            binding.root.setOnClickListener {
                onStoreClick(store)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoreViewHolder {
        val binding = ItemStoreBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoreViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StoreViewHolder, position: Int) {
        holder.bind(stores[position], onStoreClick)
    }

    override fun getItemCount() = stores.size

    fun updateStores(newStores: List<Store>) {
        stores = newStores
        notifyDataSetChanged()
    }
}