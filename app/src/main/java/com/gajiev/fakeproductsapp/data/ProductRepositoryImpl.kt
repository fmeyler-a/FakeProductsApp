package com.gajiev.fakeproductsapp.data

import com.gajiev.fakeproductsapp.core.network.ProductApi
import com.gajiev.fakeproductsapp.core.network.ProductDao
import com.gajiev.fakeproductsapp.core.network.ProductDto
import com.gajiev.fakeproductsapp.domain.Product
import com.gajiev.fakeproductsapp.domain.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.math.BigDecimal

class ProductRepositoryImpl(
    private val api: ProductApi,
    private val dao: ProductDao
) : ProductRepository {

    override suspend fun getProducts(): List<Product> {
        val products = api.getProducts()
        return products.map { it.toDomain() }
    }

    override fun getFavorites(): Flow<List<Product>> {
        return dao.getFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addToFavorites(product: Product) {
        dao.insert(product.toEntity())
    }

    override suspend fun removeFromFavorites(product: Product) {
        dao.delete(product.toEntity())
    }
}

// Функции расширения (должны быть в том же файле, после класса)

private fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        price = BigDecimal(price),
        image = image,
        description = description,
        category = category,
        isFavorite = false
    )
}

private fun ProductEntity.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        price = BigDecimal(price),
        image = image,
        description = description,
        category = category,
        isFavorite = isFavorite
    )
}

private fun Product.toEntity(): ProductEntity {
    return ProductEntity(
        id = id,
        title = title,
        price = price.toString(),
        image = image,
        description = description,
        category = category,
        isFavorite = isFavorite
    )
}