package com.example.tms27_28.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tms27_28.data.api.RetrofitProvider
import com.example.tms27_28.data.mapper.ProductMapper
import com.example.tms27_28.data.mapper.RatingMapper
import com.example.tms27_28.data.repository.ProductRepositoryImpl

class ProductDetailsViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        val api = RetrofitProvider.api
        val ratingMapper = RatingMapper()
        val productMapper = ProductMapper(ratingMapper)

        val repository = ProductRepositoryImpl(
            api = api,
            productMapper = productMapper
        )

        return ProductDetailsViewModel(repository) as T
    }
}