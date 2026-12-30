package com.example.ecommerce.feature.commerce.data.api

import com.example.ecommerce.feature.commerce.data.model.wishlist.WishlistActionResponse
import com.example.ecommerce.feature.commerce.data.model.wishlist.WishlistResponse
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

interface WishlistService {

    @GET("/api/v1/wishlist")
    suspend fun getWishlist(@Header("token") token: String): WishlistResponse

    @POST("/api/v1/wishlist/{id}")
    suspend fun addToWishlist(
        @Header("token") token: String,
        @Path("id") id: String
    ): WishlistActionResponse

    @DELETE("/api/v1/wishlist/{id}")
    suspend fun deleteFromWishlist(
        @Header("token") token: String,
        @Path("id") id: String
    ): WishlistActionResponse
}