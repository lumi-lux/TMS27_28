package com.example.tms27_28.data.model

data class CartDto(
    val id: Int? = null,
    val userId: Int,
    val date: String,
    val products: List<CartProductDto>
)
