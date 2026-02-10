package com.example.tms27_28.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tms27_28.data.api.RetrofitProvider
import com.example.tms27_28.data.mapper.ProductMapper
import com.example.tms27_28.data.mapper.RatingMapper
import com.example.tms27_28.data.repository.ProductRepositoryImpl

class CatalogViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        // 1️⃣ API
        val api = RetrofitProvider.api

        // 2️⃣ Mappers
        val ratingMapper = RatingMapper()
        val productMapper = ProductMapper(ratingMapper)

        // 3️⃣ Repository
        val repository = ProductRepositoryImpl(
            api = api,
            productMapper = productMapper
        )

        // 4️⃣ ViewModel
        return CatalogViewModel(repository) as T
    }
}
