package com.flash.shakil_job1_rest.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.flash.shakil_job1_rest.databinding.ActivityHomeBinding
import com.flash.shakil_job1_rest.ui.detail.DetailedActivity
import com.flash.shakil_job1_rest.utils.Resource
import com.flash.shakil_job1_rest.viewmodel.ProductViewModel

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var adapter: ProductAdapter
    private lateinit var viewModel: ProductViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        binding.recyclerView.layoutManager = GridLayoutManager(this,3)

        adapter = ProductAdapter(emptyList()) { product ->
            val intent = Intent(this, DetailedActivity::class.java)
            startActivity(intent)

        }
        binding.recyclerView.adapter = adapter

        // Observe products
        viewModel.products.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    // Show loading progress bar
                }
                is Resource.Success -> {
                    resource.data?.let { products ->
                        // Update adapter with new products
                        adapter = ProductAdapter(products) { product ->
                            // Handle click
                        }
                        binding.recyclerView.adapter = adapter
                    }
                }
                is Resource.Error -> {
                    // Show error message
                }
            }
        }

        viewModel.loadProducts()

    }
}