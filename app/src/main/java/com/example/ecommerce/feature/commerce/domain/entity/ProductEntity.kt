package com.example.ecommerce.feature.commerce.domain.entity

data class ProductEntity(
    val id: String?,
    val title: String?,
    val image: String?,
    val price: Int?,
    val priceAfterDiscount: Int?,
)
