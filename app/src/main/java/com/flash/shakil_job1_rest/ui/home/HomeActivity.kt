package com.flash.shakil_job1_rest.ui.home

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.flash.shakil_job1_rest.data.model.Product
import com.flash.shakil_job1_rest.databinding.ActivityHomeBinding
import com.flash.shakil_job1_rest.ui.detail.DetailedActivity
import com.flash.shakil_job1_rest.utils.Resource
import com.flash.shakil_job1_rest.viewmodel.ProductViewModel
import com.google.android.material.snackbar.Snackbar

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var adapter: ProductAdapter
    private lateinit var viewModel: ProductViewModel
    private var allProducts = listOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        setupRecyclerView()
        setupSwipeToRefresh()
        observeProducts()


        viewModel.loadProducts()

    }

    private fun setupRecyclerView() {
        binding.recyclerView.layoutManager = GridLayoutManager(this,3)

        adapter = ProductAdapter(emptyList()) { product ->
            val intent = Intent(this, DetailedActivity::class.java).apply {
                putExtra("product_id", product.id)
                putExtra("product_title", product.title)
                putExtra("product_price", product.price)
                putExtra("product_description", product.description)
                putExtra("product_category", product.category)
                putExtra("product_image", product.image)
            }
            startActivity(intent)

        }
        binding.recyclerView.adapter = adapter
    }

    private fun setupSwipeToRefresh() {
        // Set color scheme for the refresh indicator
        binding.swipeRefreshLayout.setColorSchemeResources(
            android.R.color.holo_blue_bright,
            android.R.color.holo_green_light,
            android.R.color.holo_orange_light,
            android.R.color.holo_red_light
        )

        binding.swipeRefreshLayout.setOnRefreshListener {
            shuffle()
        }
    }

    private fun shuffle() {
        val shuffleProducts = allProducts.shuffled()

        adapter.updateProducts(shuffleProducts)
        binding.swipeRefreshLayout.isRefreshing = false
        // Optional: Show a brief message
        Snackbar.make(binding.root, "Products shuffled! 🎲", Snackbar.LENGTH_SHORT).show()
    }

    private fun observeProducts() {
        viewModel.products.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    if (!binding.swipeRefreshLayout.isRefreshing) {
                        binding.progressBar.visibility = android.view.View.VISIBLE
                    }
                    binding.errorText.visibility = android.view.View.GONE
                }

                is Resource.Success -> {
                    binding.progressBar.visibility = android.view.View.GONE
                    binding.swipeRefreshLayout.isRefreshing = false

                    resource.data?.let { products ->
                        // Store all products
                        allProducts = products
                        // Show products (optionally shuffled initially)
                        adapter.updateProducts(products)
                    }
                }

                is Resource.Error -> {
                    binding.progressBar.visibility = android.view.View.GONE
                    binding.swipeRefreshLayout.isRefreshing = false
                    showError(resource.message ?: "An error occurred")
                }
            }
        }
    }

    private fun refreshData() {
        viewModel.loadProducts()

        Handler(Looper.getMainLooper()).postDelayed({
            if (binding.swipeRefreshLayout.isRefreshing) {
                binding.swipeRefreshLayout.isRefreshing = false
                showError("Connection timeout")
            }
        },500)
    }

    private fun showError(message: String) {
        binding.errorText.text = message
        binding.errorText.visibility = android.view.View.VISIBLE

        // Show snackbar as well
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()

        // Hide error after 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            binding.errorText.visibility = android.view.View.GONE
        }, 3000)
    }
}