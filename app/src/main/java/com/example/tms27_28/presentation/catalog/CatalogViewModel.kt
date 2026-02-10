package com.example.tms27_28.presentation.catalog

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tms27_28.domain.repository.ProductRepository
import kotlinx.coroutines.launch

class CatalogViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableLiveData<CatalogUiState>()
    val uiState: LiveData<CatalogUiState> = _uiState

    fun loadProducts() {
        _uiState.value = CatalogUiState.Loading

        viewModelScope.launch {
            try {
                val products = repository.getProducts()
                println("CATALOG SIZE = ${products.size}")
                _uiState.value = CatalogUiState.Success(products)
            } catch (e: Exception) {
                e.printStackTrace()
                _uiState.value = CatalogUiState.Error(
                    e.message ?: "Ошибка загрузки"
                )
            }
        }
    }
}
