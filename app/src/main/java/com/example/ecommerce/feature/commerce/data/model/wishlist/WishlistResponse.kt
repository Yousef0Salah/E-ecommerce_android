package com.example.ecommerce.feature.commerce.data.model.wishlist

import com.example.ecommerce.feature.commerce.data.model.products.ProductModel
import com.google.gson.annotations.SerializedName

data class WishlistResponse(

    @SerializedName("status")
    val status: String? = null,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("count")
    val count: Int? = null,

    @SerializedName("data")
    val data: List<ProductModel>? = null
)