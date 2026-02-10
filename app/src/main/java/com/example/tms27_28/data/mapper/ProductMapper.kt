package com.example.tms27_28.data.mapper

import com.example.tms27_28.data.model.ProductDto
import com.example.tms27_28.domain.model.Product

class ProductMapper(
    private val ratingMapper: RatingMapper
) {
    fun map(dto: ProductDto): Product =
        Product(
            id = dto.id,
            title = dto.title,
            price = dto.price,
            description = dto.description,
            category = dto.category,
            imageUrl = dto.image,
            rating = ratingMapper.map(dto.rating)
        )
}
