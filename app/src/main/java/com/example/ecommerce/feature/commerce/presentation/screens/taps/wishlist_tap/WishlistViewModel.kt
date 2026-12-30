package com.example.ecommerce.feature.commerce.presentation.screens.taps.wishlist_tap

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerce.feature.commerce.domain.entity.ProductEntity
import com.example.ecommerce.feature.commerce.domain.usecase.AddToWishlistUseCase
import com.example.ecommerce.feature.commerce.domain.usecase.RemoveFromWishlistUseCase
import com.example.ecommerce.feature.commerce.domain.usecase.WishlistUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WishlistView(
    var isLoading: Boolean = false,
    var wishlist: List<ProductEntity>? = emptyList(),
    var errorMessage: String = ""
)

@HiltViewModel
class WishlistViewModel @Inject constructor(
    private val wishlistUseCase: WishlistUseCase,
    private val removeFromWishlistUseCase: RemoveFromWishlistUseCase,
    private val addToWishlistUseCase: AddToWishlistUseCase

) : ViewModel() {

    private val _state = MutableStateFlow<WishlistView>(WishlistView())
    val state = _state.asStateFlow()

    fun getWishlist() {
        viewModelScope.launch {
            _state.emit(
                _state.value.copy(
                    isLoading = true
                )
            )

            try {
                val wishlist = wishlistUseCase.call()
                _state.emit(
                    _state.value.copy(
                        isLoading = false,
                        wishlist = wishlist
                    )
                )
            } catch (e: Throwable) {
                _state.emit(
                    _state.value.copy(
                        isLoading = false,
                        errorMessage = e.toString() ?: "Error something"
                    )
                )
            }
        }
    }

    fun removeFromWishlist(id: String) {
        viewModelScope.launch {
            _state.emit(_state.value.copy(isLoading = true))
            try {
                val removeFromWishlist = removeFromWishlistUseCase.call(id)
                getWishlist()
                _state.emit(
                    _state.value.copy(
                        isLoading = false,
                        errorMessage = ""
                    )
                )
            } catch (
                e: Throwable
            ) {
                _state.emit(
                    _state.value.copy(
                        isLoading = false,
                        errorMessage = e.toString() ?: "Error Delete"
                    )
                )
            }
        }
    }


    init {
        getWishlist()
    }
}