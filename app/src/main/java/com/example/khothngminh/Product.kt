package com.example.khothngminh.model

data class Product(
    val id: Int,
    val name: String,
    val sku: Int,
    var quantity: Int,
    val price: Double
)

