package com.example.ecommerce.feature.commerce.presentation.screens.taps.home_tab.composes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ecommerce.feature.commerce.domain.entity.CategoryEntity
import com.example.ecommerce.feature.commerce.presentation.screens.taps.home_tab.CategoryItem

@Composable
fun CategorySection(categories: List<CategoryEntity>) {
    Spacer(Modifier.height(16.dp))

    LazyHorizontalGrid(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp),
        rows = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            count = categories.size,
            itemContent = {
                CategoryItem(categories[it])
            }, key = { it }
        )
    }
}