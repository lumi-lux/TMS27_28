package com.example.tms27_28.domain.repository

import com.example.tms27_28.domain.model.Cart

interface CartRepository {

    suspend fun addToCart(cart: Cart)

    suspend fun deleteCart(cartId: Int)
}
