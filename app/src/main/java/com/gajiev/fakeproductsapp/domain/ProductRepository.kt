package com.gajiev.fakeproductsapp.domain

import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    suspend fun getProducts(): List<Product>

    fun getFavorites(): Flow<List<Product>>

    suspend fun addToFavorites(product: Product)

    suspend fun removeFromFavorites(product: Product)
}