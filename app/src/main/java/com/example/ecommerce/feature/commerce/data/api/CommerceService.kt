package com.example.ecommerce.feature.commerce.data.api

import com.example.ecommerce.feature.commerce.data.model.categories.CategoryModel
import com.example.ecommerce.feature.commerce.data.model.categories.CategoryResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface CommerceService {


    @GET("/api/v1/categories")
    suspend fun getCategories(): CategoryResponse

    @GET("/api/v1/categories/{id}")
    suspend fun getSpecificCategories(@Path("id") brand: String): CategoryResponse

    @GET("/api/v1/brands")
    suspend fun getBrands(): CategoryResponse

    @GET("/api/v1/brands/{id}")
    suspend fun getSpecificBrand(@Path("id") brand: String): CategoryResponse


}