package com.example.ecommerce.feature.commerce.data.datasource_impl

import com.example.ecommerce.feature.commerce.data.api.CommerceService
import com.example.ecommerce.feature.commerce.data.datasource.CommerceDataSource
import com.example.ecommerce.feature.commerce.data.model.categories.CategoryResponse
import javax.inject.Inject

class CommerceDataSourceImpl @Inject constructor(val commerceService: CommerceService) :
    CommerceDataSource {
    override suspend fun fetchCategories(): CategoryResponse {
        return commerceService.getCategories()
    }

    override suspend fun fetchBrands(): CategoryResponse {
        return commerceService.getBrands()
    }
}