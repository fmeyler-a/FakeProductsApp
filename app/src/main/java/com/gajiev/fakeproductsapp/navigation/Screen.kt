package com.gajiev.fakeproductsapp.navigation

sealed class Screen(val route: String) {
    object Products : Screen("products")
    object Favorites : Screen("favorites")
    object Detail : Screen("detail/{productId}") {
        fun passId(productId: Int): String = "detail/$productId"
    }
}