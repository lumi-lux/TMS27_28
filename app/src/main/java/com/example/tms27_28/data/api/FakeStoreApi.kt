package com.example.tms27_28.data.api

import com.example.tms27_28.data.model.CartDto
import com.example.tms27_28.data.model.ProductDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface FakeStoreApi {

    @GET("products")
    suspend fun getProducts(): List<ProductDto>

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Int
    ): ProductDto

    @POST("carts")
    suspend fun addToCart(
        @Body cart: CartDto
    ): CartDto

    @DELETE("carts/{id}")
    suspend fun deleteCart(
        @Path("id") cartId: Int
    )
}
