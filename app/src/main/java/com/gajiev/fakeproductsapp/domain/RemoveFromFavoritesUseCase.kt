package com.gajiev.fakeproductsapp.domain

class RemoveFromFavoritesUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(product: Product) {
        repository.removeFromFavorites(product)
    }
}