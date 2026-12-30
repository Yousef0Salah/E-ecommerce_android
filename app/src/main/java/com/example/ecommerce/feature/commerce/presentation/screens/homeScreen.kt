package com.example.ecommerce.feature.commerce.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ecommerce.R
import com.example.ecommerce.core.resources.primary
import com.example.ecommerce.feature.commerce.presentation.screens.taps.CategoriesTap
import com.example.ecommerce.feature.commerce.presentation.screens.taps.home_tab.HomeTap
import com.example.ecommerce.feature.commerce.presentation.screens.taps.ProfileTap
import com.example.ecommerce.feature.commerce.presentation.screens.taps.wishlist_tap.WishlistTap

data class Tap(val index: Int, val icon: Int)

val taps = listOf(
    Tap(0, R.drawable.home),
    Tap(1, R.drawable.categories),
    Tap(2, R.drawable.wishlist),
    Tap(3, R.drawable.profile)

)

@Composable
fun HomeScreen() {
    var selectedIndex by remember {
        mutableIntStateOf(0)
    }
    Scaffold(
        bottomBar = {
            NavigationBar(

                containerColor = primary

            ) {
                taps.map { tap ->
                    NavigationBarItem(
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = primary,
                            unselectedIconColor = Color.White,
                            indicatorColor = Color.White
                        ),
                        onClick = {
                            selectedIndex = tap.index
                        },
                        selected = selectedIndex == tap.index,
                        icon = {
                            Icon(painter = painterResource(tap.icon), null)
                        },
                    )
                }


            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            when (selectedIndex) {
                0 -> HomeTap()
                1 -> CategoriesTap()
                2 -> WishlistTap()
                3 -> ProfileTap()

            }

        }
    }
}