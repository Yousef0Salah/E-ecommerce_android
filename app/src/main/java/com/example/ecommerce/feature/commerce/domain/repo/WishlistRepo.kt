package com.example.ecommerce.feature.commerce.domain.repo

import com.example.ecommerce.feature.commerce.domain.entity.ProductEntity

interface WishlistRepo {
    suspend fun fetchWishlist(token: String): List<ProductEntity>
    suspend fun deleteFromWishlist(token: String, id: String): String
    suspend fun addToWishlist(token: String, id: String): String
}