package com.flash.shakil_job1_rest.ui.detail

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.flash.shakil_job1_rest.R
import com.flash.shakil_job1_rest.databinding.ActivityDetailedBinding

class DetailedActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailedBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // Get data from Intent
        val productId = intent.getIntExtra("product_id", 0)
        val productTitle = intent.getStringExtra("product_title") ?: "No Title"
        val productPrice = intent.getDoubleExtra("product_price", 0.0)
        val productDescription = intent.getStringExtra("product_description") ?: "No Description"
        val productCategory = intent.getStringExtra("product_category") ?: "Uncategorized"
        val productImage = intent.getStringExtra("product_image") ?: ""

        // Set data to views
        binding.productTitle.text = productTitle
        binding.productPrice.text = "$${productPrice}"
        binding.productDescription.text = productDescription

        // Load image with Glide
        Glide.with(this)
            .load(productImage)
            .into(binding.productImage)

        // Set toolbar back button
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = productCategory

        // Handle back button click
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

    }
}