package io.akash.ecoshopcmp.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val image: String,
    val description: String
)