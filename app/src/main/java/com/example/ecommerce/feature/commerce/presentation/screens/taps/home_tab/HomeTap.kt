package com.example.ecommerce.feature.commerce.presentation.screens.taps.home_tab

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.ecommerce.R
import com.example.ecommerce.core.reusable_component.DefaultAppBar
import com.example.ecommerce.feature.commerce.domain.entity.CategoryEntity
import com.example.ecommerce.feature.commerce.presentation.screens.taps.home_tab.composes.BrandsSection
import com.example.ecommerce.feature.commerce.presentation.screens.taps.home_tab.composes.CategorySection
import dagger.hilt.android.lifecycle.HiltViewModel

@Composable
fun HomeTap(homeViewModel: HomeViewModel = hiltViewModel()) {
    val scrollState = rememberScrollState()
    val state = homeViewModel.state.collectAsState()
    Scaffold() { innerPadding ->
        Column(

            modifier = Modifier
//                .padding(it)
                .fillMaxSize()
                .verticalScroll(state = scrollState)
        ) {
            DefaultAppBar()
            Image(
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth(),
                painter = painterResource(R.drawable.ad1), contentDescription = null
            )
            Column(
//                modifier = Modifier.height(600.dp)
            ) {
                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Categories",
                        fontWeight = FontWeight.W500,
                        fontSize = 18.sp

                    )
                    Text(
                        "view all", fontWeight = FontWeight.W400,
                        fontSize = 12.sp
                    )
                }
                if (state.value.isCategoriesLoading) {

                    CircularProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .wrapContentSize(Alignment.Center)

                    )


                } else if (!state.value.categoryErrorMessage.isNullOrEmpty()) {
                    Text(state.value.categoryErrorMessage ?: "")
                } else {
                    CategorySection(state.value.categoriesList)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Brands",
                        fontWeight = FontWeight.W500,
                        fontSize = 18.sp

                    )
                    Text(
                        "view all", fontWeight = FontWeight.W400,
                        fontSize = 12.sp
                    )
                }
                if (state.value.isBrandsLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .wrapContentSize(Alignment.Center)
                    )
                } else if (!state.value.brandsErrorMessage.isNullOrEmpty()) {
                    Text(state.value.brandsErrorMessage ?: "")
                } else {
                    BrandsSection(state.value.brandsList)
                }

            }

        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun CategoryItem(category: CategoryEntity) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {
        GlideImage(


            model = category.image,
            modifier = Modifier
                .size(100.dp, 100.dp)
                .clip(shape = CircleShape),
            contentScale = ContentScale.Crop,

            contentDescription = null
        )
        Spacer(Modifier.height(8.dp))
        Text(
            category.name ?: "", fontWeight = FontWeight.W400,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )
    }
}