package io.akash.ecoshopcmp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.akash.ecoshopcmp.model.Product
import io.akash.ecoshopcmp.network.ApiClient
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

@Composable
fun ProductListScreen(
    onProductClick: () -> Unit
) {

    var products by remember {
        mutableStateOf<List<Product>>(emptyList())
    }

    var loading by remember {
        mutableStateOf(true)
    }

    LaunchedEffect(Unit) {

        try {

            products = ApiClient.getProducts()

        } finally {

            loading = false
        }
    }

    if (loading) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            CircularProgressIndicator()
        }

        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .semantics {
                contentDescription = "Product list"
            }
            .padding(12.dp)
    ) {

        items(products) { product ->

            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .semantics {
                        contentDescription = "Product Card"
                    },
                onClick = onProductClick
            ) {

                Row(
                    modifier = Modifier.padding(12.dp)
                ) {

                    AsyncImage(
                        model = product.image,
                        contentDescription =
                            "Product image for ${product.title}",
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(
                        modifier = Modifier.width(12.dp)
                    )

                    Column {

                        Text(
                            text = product.title,
                            maxLines = 2
                        )

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        Text(
                            text = "$${product.price}"
                        )
                    }
                }
            }
        }
    }
}