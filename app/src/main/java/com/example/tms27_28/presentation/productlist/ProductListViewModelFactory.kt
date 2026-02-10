package com.example.tms27_28.presentation.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tms27_28.data.api.RetrofitProvider
import com.example.tms27_28.data.mapper.ProductMapper
import com.example.tms27_28.data.mapper.RatingMapper
import com.example.tms27_28.data.repository.ProductRepositoryImpl

class ProductListViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        val ratingMapper = RatingMapper()
        val productMapper = ProductMapper(ratingMapper)

        val repository = ProductRepositoryImpl(
            api = RetrofitProvider.api,
            productMapper = productMapper
        )

        return ProductListViewModel(repository) as T
    }
}
