package com.example.ecommerce.ApiClient

import com.example.ecommerce.model.ProductModel

class ProductRepository {

    suspend fun getProducts(): Result<List<ProductModel>> {
        return try {
            val response = ApiClient.api.getProducts()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
