package com.gajiev.fakeproductsapp.data

import com.gajiev.fakeproductsapp.core.network.ProductDto
import com.gajiev.fakeproductsapp.domain.Product

object ProductMapper {

    fun dtoToDomain(dto: ProductDto): Product {
        return Product(
            id = dto.id,
            title = dto.title,
            price = dto.price.toBigDecimal(),
            image = dto.image,
            description = dto.description,
            category = dto.category,
            isFavorite = false
        )
    }

    fun entityToDomain(entity: ProductEntity): Product {
        return Product(
            id = entity.id,
            title = entity.title,
            price = entity.price.toBigDecimal(),
            image = entity.image,
            description = entity.description,
            category = entity.category,
            isFavorite = entity.isFavorite
        )
    }

    fun domainToEntity(product: Product): ProductEntity {
        return ProductEntity(
            id = product.id,
            title = product.title,
            price = product.price.toString(),
            image = product.image,
            description = product.description,
            category = product.category,
            isFavorite = product.isFavorite
        )
    }
}