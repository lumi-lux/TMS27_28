package com.example.tms27_28.presentation.catalog

import com.example.tms27_28.domain.model.Product

sealed class CatalogUiState {

    object Loading : CatalogUiState()

    data class Success(
        val products: List<Product>
    ) : CatalogUiState()

    data class Error(
        val message: String
    ) : CatalogUiState()
}
