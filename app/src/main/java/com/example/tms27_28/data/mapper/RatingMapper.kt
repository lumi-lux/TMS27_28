package com.example.tms27_28.data.mapper

import com.example.tms27_28.data.model.RatingDto
import com.example.tms27_28.domain.model.Rating

class RatingMapper {

    fun map(dto: RatingDto): Rating {
        return Rating(
            rate = dto.rate,
            count = dto.count
        )
    }
}
