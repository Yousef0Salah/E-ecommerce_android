package com.example.ecommerce.feature.commerce.domain.usecase

import com.example.ecommerce.feature.commerce.domain.repo.WishlistRepo
import javax.inject.Inject
import kotlin.String

const val token: String =
    "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZiMmE2YWFmNDMyNDI0MDAxMmRiZmFhZSIsIm5hbWUiOiJZb3VzZWYgTWFhcm91ZiIsInJvbGUiOiJ1c2VyIiwiaWF0IjoxNzk4NjQwNTg3LCJleHAiOjE4MDY0MTY1ODd9.hG_ZT8WNOBaQteO_Zt8hp77gSj8EXQ8Lp45JJkVLBdY"

class WishlistUseCase @Inject constructor(val wishlistRepo: WishlistRepo) {

    suspend fun call() =
        wishlistRepo.fetchWishlist(token)


}

class AddToWishlistUseCase @Inject constructor(
    private val wishlistRepo: WishlistRepo
) {
    suspend fun call(productId: String) {
        wishlistRepo.addToWishlist(token = token, id = productId)
    }
}

class RemoveFromWishlistUseCase @Inject constructor(
    private val wishlistRepo: WishlistRepo
) {
    suspend fun call(productId: String) {
        wishlistRepo.deleteFromWishlist(token = token, id = productId)
    }
}