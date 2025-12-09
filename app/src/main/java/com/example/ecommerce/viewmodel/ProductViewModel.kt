package com.example.ecommerce.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerce.ApiClient.ProductRepository
import com.example.ecommerce.model.ProductModel
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val repo = ProductRepository()
    var products by mutableStateOf<List<ProductModel>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadProducts(){
        viewModelScope.launch{
            isLoading = true
            val result = repo.getProducts()
            result.onSuccess {
                products = it
                errorMessage = null

            }.onFailure {
                errorMessage = it.message
            }
            isLoading = false


        }
    }
}