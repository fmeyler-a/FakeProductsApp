package com.gajiev.fakeproductsapp.domain

import java.math.BigDecimal

data class Product(
    val id: Int,
    val title: String,
    val price: BigDecimal,
    val image: String,
    val description: String,
    val category: String,
    val isFavorite: Boolean = false
)