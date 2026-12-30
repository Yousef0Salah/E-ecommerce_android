package com.example.ecommerce.feature.commerce.data.repo_impl

import com.example.ecommerce.feature.commerce.data.api.CommerceService
import com.example.ecommerce.feature.commerce.data.datasource_impl.CommerceDataSourceImpl
import com.example.ecommerce.feature.commerce.domain.entity.CategoryEntity
import com.example.ecommerce.feature.commerce.domain.repo.CommerceRepo
import javax.inject.Inject

class CommerceRepoImpl @Inject constructor(val apiDataSource: CommerceDataSourceImpl) :
    CommerceRepo {
    override suspend fun fetchCategories(): List<CategoryEntity> {
        val response = apiDataSource.fetchCategories()
        val categoriesModelList = response.data ?: emptyList()
        val categoriesEntityList = categoriesModelList.filterNotNull().map {
            it.toEntity()

        }
        return categoriesEntityList
    }

    override suspend fun fetchBrands(): List<CategoryEntity> {
        val response = apiDataSource.fetchBrands()
        val brandsModelList = response.data ?: emptyList()
        val brandsEntityList = brandsModelList.filterNotNull().map {
            it.toEntity()
        }
        return brandsEntityList
    }
}