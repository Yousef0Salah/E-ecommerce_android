package com.example.ecommerce.feature.commerce.data.datasource_impl

import com.example.ecommerce.feature.commerce.data.api.WishlistService
import com.example.ecommerce.feature.commerce.data.datasource.WishlistDataSource
import com.example.ecommerce.feature.commerce.data.model.wishlist.WishlistActionResponse
import com.example.ecommerce.feature.commerce.data.model.wishlist.WishlistResponse
import javax.inject.Inject

class WishlistDataSourceImpl @Inject constructor(val wishlistService: WishlistService) :
    WishlistDataSource {
    override suspend fun getWishlist(token: String): WishlistResponse {
        return wishlistService.getWishlist(token)
    }

    override suspend fun addToWishlist(token: String, id: String): WishlistActionResponse {
        return wishlistService.addToWishlist(token, id)
    }

    override suspend fun removeFromWishlist(token: String, id: String): WishlistActionResponse {
        return wishlistService.deleteFromWishlist(token, id)
    }
}