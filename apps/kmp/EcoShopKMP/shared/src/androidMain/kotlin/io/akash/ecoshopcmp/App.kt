package io.akash.ecoshopcmp

import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import io.akash.ecoshopcmp.ui.CheckoutScreen
import io.akash.ecoshopcmp.ui.LoginScreen
import io.akash.ecoshopcmp.ui.ProductListScreen

@Composable
actual fun App() {

    var currentScreen by remember {
        mutableStateOf("login")
    }

    MaterialTheme {

        Surface(
            color = Color.White,
            modifier = Modifier.safeDrawingPadding()
        ) {

            when(currentScreen) {

                "login" -> {

                    LoginScreen(
                        onLoginClick = {
                            currentScreen = "products"
                        }
                    )
                }

                "products" -> {

                    ProductListScreen(
                        onProductClick = {
                            currentScreen = "checkout"
                        }
                    )
                }

                "checkout" -> {

                    CheckoutScreen(
                        onSubmitSuccess = {
                            currentScreen = "login"
                        }
                    )
                }
            }
        }
    }
}