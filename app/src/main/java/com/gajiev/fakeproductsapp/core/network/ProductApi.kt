package com.gajiev.fakeproductsapp.core.network

import com.gajiev.fakeproductsapp.core.network.ProductDto
import retrofit2.http.GET

interface ProductApi {

    @GET("products")
    suspend fun getProducts(): List<ProductDto>
}