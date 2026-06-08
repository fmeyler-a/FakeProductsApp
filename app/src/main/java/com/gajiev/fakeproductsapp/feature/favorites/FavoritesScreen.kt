package com.gajiev.fakeproductsapp.feature.favorites

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.gajiev.fakeproductsapp.domain.Product
import java.math.BigDecimal
import java.text.DecimalFormat

fun formatPrice(price: BigDecimal): String {
    val df = DecimalFormat("#.##")
    return "${df.format(price)} $"
}

data class FavoritesState(val favorites: List<Product> = emptyList())

@Composable
fun FavoritesScreen(state: FavoritesState, onRemoveFromFavorites: (Product) -> Unit) {
    if (state.favorites.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize()) { Text("Нет избранных товаров") }
        return
    }
    LazyColumn(
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(state.favorites) { product ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(product.image),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(product.title, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = formatPrice(product.price),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Button(
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                            onClick = { onRemoveFromFavorites(product) }) { Text("Удалить") }
                    }
                }
            }
        }
    }
}