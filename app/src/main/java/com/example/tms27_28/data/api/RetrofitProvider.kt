package com.example.tms27_28.data.api

import com.squareup.moshi.Moshi
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitProvider {

    private val moshi = Moshi.Builder().build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://fakestoreapi.com/")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val api: FakeStoreApi = retrofit.create(FakeStoreApi::class.java)
}
