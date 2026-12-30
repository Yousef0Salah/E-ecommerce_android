package com.example.ecommerce.feature.commerce.data.datasource

import com.example.ecommerce.feature.commerce.data.model.wishlist.WishlistActionResponse
import com.example.ecommerce.feature.commerce.data.model.wishlist.WishlistResponse

interface WishlistDataSource {
    suspend fun getWishlist(token: String): WishlistResponse

    suspend fun addToWishlist(token: String, id: String): WishlistActionResponse

    suspend fun removeFromWishlist(token: String, id: String): WishlistActionResponse

}