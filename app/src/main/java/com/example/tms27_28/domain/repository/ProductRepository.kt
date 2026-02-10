package com.example.tms27_28.domain.repository

import com.example.tms27_28.domain.model.Product

interface ProductRepository {

    suspend fun getProducts(): List<Product>

    suspend fun getProductById(id: Int): Product
}
