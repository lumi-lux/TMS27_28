package com.example.tms27_28.presentation.productlist

import com.example.tms27_28.domain.model.Product

sealed class ProductListUiState {

    object Idle : ProductListUiState()

    object Loading : ProductListUiState()

    data class Success(
        val products: List<Product>
    ) : ProductListUiState()

    data class Error(
        val message: String
    ) : ProductListUiState()
}
