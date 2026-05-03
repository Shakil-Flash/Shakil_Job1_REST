package com.flash.shakil_job1_rest.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.flash.shakil_job1_rest.data.model.Product
import com.flash.shakil_job1_rest.data.repo.ProductRepository
import com.flash.shakil_job1_rest.utils.Resource
import kotlinx.coroutines.launch

class ProductViewModel(
    private val repo: ProductRepository
): ViewModel() {

    private val _products = MutableLiveData<Resource<List<Product>>>()
    val products: LiveData<Resource<List<Product>>> = _products

    fun loadProducts() {
        viewModelScope.launch {
            _products.value = Resource.Loading()
            try {
                val data = repo.getProducts()
                _products.value = Resource.Success(data)
            } catch ( e: Exception) {
                //Error handle
                _products.value = Resource.Error(e.message ?: "Error")
            }
        }
    }
}