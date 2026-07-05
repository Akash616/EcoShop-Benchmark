package io.akash.ecoshopcmp.network

import io.akash.ecoshopcmp.model.Product
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.Serializable

@Serializable
data class CheckoutRequest(
    val name: String,
    val address: String,
    val phone: String
)

object ApiClient {

    private val client = HttpClient {

        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                }
            )
        }
    }

    suspend fun getProducts(): List<Product> {

        return client
            .get("https://fakestoreapi.com/products")
            .body()
    }

    suspend fun submitOrder(
        name: String,
        address: String,
        phone: String
    ): Boolean {

        val response = client.post(
            "https://jsonplaceholder.typicode.com/posts"
        ) {

            contentType(ContentType.Application.Json)

            setBody(
                CheckoutRequest(
                    name = name,
                    address = address,
                    phone = phone
                )
            )
        }

        return response.status.value == 201
    }

}