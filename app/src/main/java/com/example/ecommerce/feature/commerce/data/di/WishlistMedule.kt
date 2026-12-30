package com.example.ecommerce.feature.commerce.data.di

import com.example.ecommerce.feature.commerce.data.datasource.WishlistDataSource
import com.example.ecommerce.feature.commerce.data.datasource_impl.WishlistDataSourceImpl
import com.example.ecommerce.feature.commerce.data.repo_impl.WishlistRepoImpl
import com.example.ecommerce.feature.commerce.domain.repo.WishlistRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
abstract class WishlistModule {

    @Binds
    abstract fun bindWishlistRepo(
        wishlistRepo: WishlistRepoImpl
    ): WishlistRepo

    @Binds
    abstract fun bindWishlistDataSource(
        wishlistDataSource: WishlistDataSourceImpl
    ): WishlistDataSource
}
