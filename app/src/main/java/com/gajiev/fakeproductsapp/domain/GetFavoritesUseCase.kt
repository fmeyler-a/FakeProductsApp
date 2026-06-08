package com.gajiev.fakeproductsapp.domain

class GetFavoritesUseCase(
    private val repository: ProductRepository
) {

    operator fun invoke() =
        repository.getFavorites()
}