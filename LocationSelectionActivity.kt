package com.foodie.express.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.foodie.express.adapters.CityAdapter
import com.foodie.express.adapters.StoreAdapter
import com.foodie.express.databinding.ActivityLocationSelectionBinding
import com.foodie.express.models.Store
import com.foodie.express.utils.DataRepository
import com.foodie.express.utils.PreferencesManager

class LocationSelectionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLocationSelectionBinding
    private lateinit var preferencesManager: PreferencesManager
    private lateinit var cityAdapter: CityAdapter
    private lateinit var storeAdapter: StoreAdapter
    private val citiesData = DataRepository.getCitiesWithStores()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLocationSelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferencesManager = PreferencesManager(this)

        setupToolbar()
        setupRecyclerViews()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun setupRecyclerViews() {
        // Setup Cities RecyclerView
        cityAdapter = CityAdapter(citiesData.keys.toList()) { selectedCity ->
            showStoresForCity(selectedCity)
        }
        binding.rvCities.apply {
            layoutManager = LinearLayoutManager(this@LocationSelectionActivity)
            adapter = cityAdapter
        }

        // Setup Stores RecyclerView
        storeAdapter = StoreAdapter(emptyList()) { selectedStore ->
            navigateToFoodMenu(selectedStore)
        }
        binding.rvStores.apply {
            layoutManager = LinearLayoutManager(this@LocationSelectionActivity)
            adapter = storeAdapter
        }
    }

    private fun showStoresForCity(cityName: String) {
        val stores = citiesData[cityName] ?: emptyList()
        storeAdapter.updateStores(stores)

        binding.tvSelectStore.visibility = View.VISIBLE
        binding.rvStores.visibility = View.VISIBLE
    }

    private fun navigateToFoodMenu(store: Store) {
        // Update user location in preferences
        val user = preferencesManager.getUser()
        if (user != null) {
            val updatedUser = user.copy(selectedLocation = store.city)
            preferencesManager.saveUser(updatedUser)
        }

        // Navigate to Food Menu
        val intent = Intent(this, FoodMenuActivity::class.java)
        intent.putExtra("store_id", store.id)
        intent.putExtra("store_name", store.name)
        intent.putExtra("store_city", store.city)
        startActivity(intent)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}