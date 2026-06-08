package com.gajiev.fakeproductsapp.feature.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gajiev.fakeproductsapp.domain.GetFavoritesUseCase
import com.gajiev.fakeproductsapp.domain.RemoveFromFavoritesUseCase
import com.gajiev.fakeproductsapp.domain.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FavoritesState())
    val state: StateFlow<FavoritesState> = _state

    init {
        loadFavorites()
    }

    fun loadFavorites() {
        viewModelScope.launch {
            getFavoritesUseCase().collect { favorites ->
                _state.value = _state.value.copy(favorites = favorites)
            }
        }
    }

    fun removeFromFavorites(product: Product) {
        viewModelScope.launch {
            removeFromFavoritesUseCase(product)
        }
    }
}