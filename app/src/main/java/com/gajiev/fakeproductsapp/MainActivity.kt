package com.gajiev.fakeproductsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gajiev.fakeproductsapp.core.database.DatabaseFactory
import com.gajiev.fakeproductsapp.core.network.RetrofitFactory
import com.gajiev.fakeproductsapp.data.ProductRepositoryImpl
import com.gajiev.fakeproductsapp.domain.AddToFavoritesUseCase
import com.gajiev.fakeproductsapp.domain.GetFavoritesUseCase
import com.gajiev.fakeproductsapp.domain.GetProductsUseCase
import com.gajiev.fakeproductsapp.domain.RemoveFromFavoritesUseCase
import com.gajiev.fakeproductsapp.feature.favorites.FavoritesScreen
import com.gajiev.fakeproductsapp.feature.favorites.FavoritesViewModel
import com.gajiev.fakeproductsapp.feature.favorites.FavoritesViewModelFactory
import com.gajiev.fakeproductsapp.feature.product_detail.ProductDetailScreen
import com.gajiev.fakeproductsapp.feature.product_detail.ProductDetailViewModel
import com.gajiev.fakeproductsapp.feature.product_detail.ProductDetailViewModelFactory
import com.gajiev.fakeproductsapp.feature.product_list.ProductListScreen
import com.gajiev.fakeproductsapp.feature.product_list.ProductListViewModel
import com.gajiev.fakeproductsapp.feature.product_list.ProductListViewModelFactory
import com.gajiev.fakeproductsapp.navigation.BottomNavigationBar
import com.gajiev.fakeproductsapp.navigation.Screen
import com.gajiev.fakeproductsapp.ui.theme.FakeProductsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Инициализация базы данных
        val database = DatabaseFactory.create(this)

        // Инициализация API
        val api = RetrofitFactory.createProductApi()

        // Репозиторий
        val repository = ProductRepositoryImpl(
            api = api,
            dao = database.productDao()
        )

        // Use Cases
        val getProductsUseCase = GetProductsUseCase(repository)
        val getFavoritesUseCase = GetFavoritesUseCase(repository)
        val addToFavoritesUseCase = AddToFavoritesUseCase(repository)
        val removeFromFavoritesUseCase = RemoveFromFavoritesUseCase(repository)

        setContent {
            FakeProductsAppTheme {
                val navController = rememberNavController()
                val productListViewModel: ProductListViewModel = viewModel(
                    factory = ProductListViewModelFactory(
                        getProductsUseCase,
                        addToFavoritesUseCase
                    )
                )
                val favoritesViewModel: FavoritesViewModel = viewModel(
                    factory = FavoritesViewModelFactory(
                        getFavoritesUseCase,
                        removeFromFavoritesUseCase
                    )
                )
                Scaffold(
                    bottomBar = {
                        BottomNavigationBar(navController = navController)
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Products.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Products.route) {
                            val state by productListViewModel.state.collectAsState()
                            ProductListScreen(
                                state = state,
                                onAddToFavorites = { product ->
                                    productListViewModel.addToFavorites(product)
                                },
                                onProductClick = { productId ->
                                    navController.navigate(Screen.Detail.passId(productId))
                                }
                            )
                        }
                        composable(Screen.Favorites.route) {
                            val state by favoritesViewModel.state.collectAsState()
                            FavoritesScreen(
                                state = state,
                                onRemoveFromFavorites = { product ->
                                    favoritesViewModel.removeFromFavorites(product)
                                }
                            )
                        }

                        // Экран 3: Детали товара
                        composable(
                            route = Screen.Detail.route,
                            arguments = listOf(
                                navArgument("productId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val productId = backStackEntry.arguments?.getInt("productId")
                                ?: return@composable

                            // Получаем текущее состояние списка товаров
                            val productsState by productListViewModel.state.collectAsState()
                            val product = productsState.products.find { it.id == productId }

                            if (product != null) {
                                // Создаём ViewModel для детального экрана
                                val detailViewModel: ProductDetailViewModel = viewModel(
                                    factory = ProductDetailViewModelFactory(getProductsUseCase)
                                )
                                ProductDetailScreen(
                                    viewModel = detailViewModel,
                                    productId = productId
                                )
                            } else {
                                Text("Товар не найден")
                            }
                        }
                    }
                }
            }
        }
    }
}