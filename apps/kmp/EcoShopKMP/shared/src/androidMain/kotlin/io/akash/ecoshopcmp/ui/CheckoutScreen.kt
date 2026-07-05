package io.akash.ecoshopcmp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.akash.ecoshopcmp.network.ApiClient
import kotlinx.coroutines.launch

@Composable
fun CheckoutScreen(
    onSubmitSuccess: () -> Unit
) {

    var name by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    var loading by remember {
        mutableStateOf(false)
    }

    var message by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Checkout",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = "Full Name input field"
                }
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Address") },
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = "Address input field"
                }
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone") },
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = "Phone input field"
                }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                loading = true

                kotlinx.coroutines.MainScope().launch {

                    val success =
                        ApiClient.submitOrder(
                            name = name,
                            address = address,
                            phone = phone
                        )

                    loading = false

                    message =
                        if (success)
                            "Order Submitted"
                        else
                            "Submission Failed"

                    if (success) {
                        onSubmitSuccess()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = "Submit button"
                }
        ) {

            Text(
                if (loading)
                    "Submitting..."
                else
                    "SUBMIT"
            )
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(message)

    }
}