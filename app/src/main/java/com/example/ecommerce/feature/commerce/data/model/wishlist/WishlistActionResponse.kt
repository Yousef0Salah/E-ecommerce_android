package com.example.ecommerce.feature.commerce.data.model.wishlist

import com.google.gson.annotations.SerializedName

data class WishlistActionResponse(

    @SerializedName("status")
    val status: String? = null,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: List<String>? = null
)