package com.example.ecommerce.feature.commerce.domain.repo

import com.example.ecommerce.feature.commerce.domain.entity.CategoryEntity

interface CommerceRepo {
    suspend fun fetchCategories(): List<CategoryEntity>
    suspend fun fetchBrands(): List<CategoryEntity>
}