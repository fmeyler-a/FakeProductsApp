package com.gajiev.fakeproductsapp.core.network

import com.gajiev.fakeproductsapp.core.network.ProductApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitFactory {

    private val retrofit =
        Retrofit.Builder()
            .baseUrl(NetworkConstants.BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()

    fun createProductApi(): ProductApi {
        return retrofit.create(
            ProductApi::class.java
        )
    }
}