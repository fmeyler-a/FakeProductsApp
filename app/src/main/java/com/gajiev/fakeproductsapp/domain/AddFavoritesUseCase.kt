package com.gajiev.fakeproductsapp.domain

class AddToFavoritesUseCase(
    private val repository: ProductRepository
) {

    suspend operator fun invoke(
        product: Product
    ) {
        repository.addToFavorites(product)
    }
}