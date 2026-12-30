package com.example.ecommerce.feature.commerce.data.repo_impl

import com.example.ecommerce.feature.commerce.data.datasource.WishlistDataSource
import com.example.ecommerce.feature.commerce.domain.entity.ProductEntity
import com.example.ecommerce.feature.commerce.domain.repo.WishlistRepo
import javax.inject.Inject

class WishlistRepoImpl @Inject constructor(val apiDataSource: WishlistDataSource) : WishlistRepo {
    override suspend fun fetchWishlist(token: String): List<ProductEntity> {
        val response =
            apiDataSource.getWishlist(token)
        val wishlistModelList = response.data ?: emptyList()
        val wishlistEntityList = wishlistModelList.filterNotNull().map {
            it.toEntity()
        }
        return wishlistEntityList
    }

    override suspend fun addToWishlist(token: String, id: String): String {
        val response = apiDataSource.addToWishlist(token, id)
        return response.message ?: ""
    }

    override suspend fun deleteFromWishlist(token: String, id: String): String {
        val response = apiDataSource.removeFromWishlist(token, id)
        return response.message ?: ""
    }
}