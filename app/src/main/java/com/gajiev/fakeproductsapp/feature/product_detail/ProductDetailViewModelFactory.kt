package com.gajiev.fakeproductsapp.feature.product_detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.gajiev.fakeproductsapp.domain.GetProductsUseCase

class ProductDetailViewModelFactory(
    private val getProductsUseCase: GetProductsUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductDetailViewModel(getProductsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}