package com.example.ecommerce.feature.commerce.data.datasource

import com.example.ecommerce.feature.commerce.data.model.categories.CategoryResponse

interface CommerceDataSource {
    suspend fun fetchCategories(): CategoryResponse
    suspend fun fetchBrands(): CategoryResponse

}