package com.example.tms27_28.presentation.details

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tms27_28.domain.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductDetailsViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableLiveData<ProductDetailsUiState>()
    val uiState: LiveData<ProductDetailsUiState> = _uiState

    fun loadProduct(productId: Int) {
        _uiState.value = ProductDetailsUiState.Loading

        viewModelScope.launch {
            try {
                val product = repository.getProductById(productId)
                _uiState.value = ProductDetailsUiState.Success(product)
            } catch (e: Exception) {
                _uiState.value = ProductDetailsUiState.Error(
                    e.message ?: "Ошибка загрузки товара"
                )
            }
        }
    }
}