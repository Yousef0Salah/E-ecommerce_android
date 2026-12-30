package com.example.ecommerce.feature.commerce.domain.usecase

import com.example.ecommerce.feature.commerce.domain.repo.CommerceRepo
import javax.inject.Inject

class CategoriesUseCase @Inject constructor(val commerceRepo: CommerceRepo) {
    suspend fun call() = commerceRepo.fetchCategories()
}