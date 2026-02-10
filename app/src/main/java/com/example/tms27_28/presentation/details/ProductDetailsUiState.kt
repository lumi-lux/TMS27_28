package com.example.tms27_28.presentation.details

import com.example.tms27_28.domain.model.Product

sealed class ProductDetailsUiState {

    object Loading : ProductDetailsUiState()

    data class Success(
        val product: Product
    ) : ProductDetailsUiState()

    data class Error(
        val message: String
    ) : ProductDetailsUiState()
}
