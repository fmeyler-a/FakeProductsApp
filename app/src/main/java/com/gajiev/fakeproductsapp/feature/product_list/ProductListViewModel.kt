package com.gajiev.fakeproductsapp.feature.product_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gajiev.fakeproductsapp.domain.AddToFavoritesUseCase
import com.gajiev.fakeproductsapp.domain.GetProductsUseCase
import com.gajiev.fakeproductsapp.domain.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductListViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProductListState())
    val state: StateFlow<ProductListState> = _state

    init {
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val products = getProductsUseCase()
                _state.value = _state.value.copy(
                    products = products,
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Ошибка загрузки"
                )
            }
        }
    }

    fun addToFavorites(product: Product) {
        viewModelScope.launch {
            addToFavoritesUseCase(product)
        }
    }
}