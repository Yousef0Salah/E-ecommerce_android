package com.example.ecommerce.feature.commerce.data.model.products

import com.google.gson.annotations.SerializedName

data class ProductsResponse(

    @field:SerializedName("metadata")
    val metadata: Metadata? = null,

    @field:SerializedName("data")
    val data: List<ProductModel?>? = null,

    @field:SerializedName("results")
    val results: Int? = null
)