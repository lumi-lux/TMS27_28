package com.example.tms27_28.data.repository

import com.example.tms27_28.data.api.FakeStoreApi
import com.example.tms27_28.data.mapper.CartMapper
import com.example.tms27_28.domain.model.Cart
import com.example.tms27_28.domain.repository.CartRepository

class CartRepositoryImpl(
    private val api: FakeStoreApi,
    private val cartMapper: CartMapper
) : CartRepository {

    override suspend fun addToCart(cart: Cart) {
        val dto = cartMapper.mapToDto(cart)
        api.addToCart(dto)
    }

    override suspend fun deleteCart(cartId: Int) {
        api.deleteCart(cartId)
    }
}
