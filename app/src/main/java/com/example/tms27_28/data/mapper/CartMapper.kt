package com.example.tms27_28.data.mapper

import com.example.tms27_28.data.model.CartDto
import com.example.tms27_28.data.model.CartProductDto
import com.example.tms27_28.domain.model.Cart
import com.example.tms27_28.domain.model.CartProduct

class CartMapper {

    fun mapToDto(cart: Cart): CartDto {
        return CartDto(
            id = cart.id,
            userId = cart.userId,
            date = cart.date,
            products = cart.products.map {
                CartProductDto(
                    productId = it.productId,
                    quantity = it.quantity
                )
            }
        )
    }

    fun mapFromDto(dto: CartDto): Cart {
        return Cart(
            id = dto.id,
            userId = dto.userId,
            date = dto.date,
            products = dto.products.map {
                CartProduct(
                    productId = it.productId,
                    quantity = it.quantity
                )
            }
        )
    }
}
