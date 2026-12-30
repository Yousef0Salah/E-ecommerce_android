package com.example.ecommerce.core.network

import com.example.ecommerce.feature.commerce.data.api.CommerceService
import com.example.ecommerce.feature.commerce.data.api.WishlistService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    fun provideClinte(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val clinte = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
        return clinte
    }

    @Provides
    fun provideRetrofit(clinte: OkHttpClient): Retrofit {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://ecommerce.routemisr.com")
            .addConverterFactory(GsonConverterFactory.create())
            .client(clinte)

            .build()

        return retrofit
    }

    @Provides
    fun provideCommerceService(retrofit: Retrofit): CommerceService {
        val commerceService = retrofit.create<CommerceService>()
        return commerceService

    }

    @Provides
    fun provideWishlistService(retrofit: Retrofit): WishlistService {
        val wishlistService = retrofit.create<WishlistService>()
        return wishlistService

    }
}