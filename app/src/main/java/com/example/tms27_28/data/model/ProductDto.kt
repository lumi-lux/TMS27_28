package com.example.tms27_28.data.model

import com.squareup.moshi.JsonClass


data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: RatingDto
)
