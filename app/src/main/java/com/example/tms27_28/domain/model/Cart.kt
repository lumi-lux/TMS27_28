package com.example.tms27_28.domain.model

data class Cart(
    val id: Int? = null,
    val userId: Int,
    val date: String,
    val products: List<CartProduct>
)
