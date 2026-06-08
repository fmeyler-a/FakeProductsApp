package com.gajiev.fakeproductsapp.feature.product_detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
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


@Composable
fun ProductDetailScreen(
    viewModel: ProductDetailViewModel,
    productId: Int
) {
    LaunchedEffect(productId) {
        viewModel.loadProduct(productId)
    }

    val state = viewModel.state

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when {
            state.value.isLoading -> {
                CircularProgressIndicator()
            }

            state.value.error != null -> {
                Text(
                    text = "Ошибка: ${state.value.error}",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp)
                )
            }

            state.value.product != null -> {
                ProductDetailContent(product = state.value.product!!)
            }
        }
    }
}

@Composable
fun ProductDetailContent(product: Product) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Card(
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = rememberAsyncImagePainter(model = product.image),
                contentDescription = product.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .size(300.dp)
            )
        }

        Text(
            text = product.title,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text("Цена: ${formatPrice(product.price)}", style = MaterialTheme.typography.titleLarge)

        Text(
            text = "Категория: ${product.category}",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 8.dp)
        )

        Text(
            text = product.description,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}