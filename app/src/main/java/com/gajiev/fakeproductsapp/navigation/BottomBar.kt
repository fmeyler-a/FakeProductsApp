package com.gajiev.fakeproductsapp.navigation

import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.gajiev.fakeproductsapp.R

@Composable
fun BottomNavigationBar(
    navController: NavController
) {
    val items = listOf(
        Screen.Products to "Товары",
        Screen.Favorites to "Избранное"
    )

    val currentRoute by navController.currentBackStackEntryAsState()
    val currentDestination = currentRoute?.destination?.route

    BottomAppBar {
        items.forEach { (screen, title) ->
            NavigationBarItem(
                selected = currentDestination == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(Screen.Products.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    // Можно добавить иконки, но для простоты пока текст
                    Text(title)
                }
            )
        }
    }
}
