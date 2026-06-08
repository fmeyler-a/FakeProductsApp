package com.gajiev.fakeproductsapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val price: String,
    val image: String,
    val description: String,
    val category: String,
    val isFavorite: Boolean
)