package com.example.tms27_28.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tms27_28.domain.model.Cart
import com.example.tms27_28.domain.model.CartProduct
import com.example.tms27_28.domain.repository.CartRepository
import kotlinx.coroutines.launch

class CartViewModel(
    private val repository: CartRepository
) : ViewModel() {

    fun addProductToCart(productId: Int) {

        val cart = Cart(
            userId = 1,
            date = "2024-01-01",
            products = listOf(
                CartProduct(
                    productId = productId,
                    quantity = 1
                )
            )
        )

        viewModelScope.launch {
            repository.addToCart(cart)
        }
    }
}
