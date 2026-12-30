package com.example.ecommerce.feature.commerce.data.di

import com.example.ecommerce.feature.commerce.data.datasource.CommerceDataSource
import com.example.ecommerce.feature.commerce.data.datasource_impl.CommerceDataSourceImpl
import com.example.ecommerce.feature.commerce.data.repo_impl.CommerceRepoImpl
import com.example.ecommerce.feature.commerce.domain.repo.CommerceRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
abstract class CommerceModule {

    @Binds
    abstract fun bindCommerceRepo(
        commerceRepo: CommerceRepoImpl
    ): CommerceRepo

    @Binds
    abstract fun bindDatasource(
        commerceDataSource: CommerceDataSourceImpl
    ): CommerceDataSource
}
