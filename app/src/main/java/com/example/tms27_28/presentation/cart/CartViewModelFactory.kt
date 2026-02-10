package com.example.tms27_28.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tms27_28.data.api.RetrofitProvider
import com.example.tms27_28.data.mapper.CartMapper
import com.example.tms27_28.data.repository.CartRepositoryImpl

class CartViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        val api = RetrofitProvider.api
        val cartMapper = CartMapper()
        val repository = CartRepositoryImpl(api, cartMapper)

        return CartViewModel(repository) as T
    }
}