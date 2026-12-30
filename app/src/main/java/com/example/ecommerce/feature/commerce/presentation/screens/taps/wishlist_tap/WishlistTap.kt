package com.example.ecommerce.feature.commerce.presentation.screens.taps.wishlist_tap

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

import com.example.ecommerce.core.reusable_component.DefaultAppBar
import com.example.ecommerce.feature.commerce.domain.entity.ProductEntity
import com.example.ecommerce.feature.commerce.presentation.screens.taps.wishlist_tap.composes.WishlistCard

@Composable
fun WishlistTap(wishlistViewModel: WishlistViewModel = hiltViewModel()) {
    val state = wishlistViewModel.state.collectAsState()
    Scaffold {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
        ) {


            DefaultAppBar()

            if (state.value.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(600.dp)
                        .wrapContentSize(Alignment.Center)
                )
            } else if (state.value.errorMessage.isNotEmpty()) {
                Text(state.value.errorMessage)
            } else {
                val wishlist: List<ProductEntity> = state.value.wishlist ?: emptyList()
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(wishlist.size)

                    { index ->

                        WishlistCard(
                            product = wishlist[index],
                            onRemoveClick = {
                                wishlistViewModel.removeFromWishlist(
                                    wishlist[index].id.toString()
                                )
                            })
                    }

                }
            }

        }
    }
}
