package com.example.ecommerce.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateSetOf
import androidx.lifecycle.ViewModel
import com.example.ecommerce.model.ProductModel


class CartViewModel : ViewModel() {

    private val _cartItems = mutableStateSetOf<ProductModel>()
    val cartItems: MutableSet<ProductModel> = _cartItems

    fun addToCart(product: ProductModel) {
        _cartItems.add(product)
    }
    fun removeFromCart(product: ProductModel){
        _cartItems.remove(product)
    }
}