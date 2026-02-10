package com.example.tms27_28.data.repository

import com.example.tms27_28.data.api.FakeStoreApi
import com.example.tms27_28.data.mapper.ProductMapper
import com.example.tms27_28.domain.model.Product
import com.example.tms27_28.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: FakeStoreApi,
    private val productMapper: ProductMapper
) : ProductRepository {

    override suspend fun getProducts(): List<Product> {
        return api.getProducts()
            .map { dto ->
                productMapper.map(dto)
            }
    }

    override suspend fun getProductById(id: Int): Product {
        val dto = api.getProductById(id)
        return productMapper.map(dto)
    }
}
