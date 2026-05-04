package com.flash.shakil_job1_rest.data.repo

import com.flash.shakil_job1_rest.data.api.ApiClient
import com.flash.shakil_job1_rest.data.api.ApiService
import com.flash.shakil_job1_rest.data.model.Product

class ProductRepository {

    private val api: ApiService = ApiClient.api

    suspend fun getProducts(): List<Product> {
        return api.getProducts()
    }
}