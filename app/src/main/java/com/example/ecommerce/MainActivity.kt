package com.example.ecommerce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.example.ecommerce.core.network.NetworkModule
import com.example.ecommerce.core.resources.EcommerceTheme
import com.example.ecommerce.feature.commerce.data.api.WishlistService
import com.example.ecommerce.feature.commerce.data.datasource.WishlistDataSource
import com.example.ecommerce.feature.commerce.data.datasource_impl.CommerceDataSourceImpl
import com.example.ecommerce.feature.commerce.data.datasource_impl.WishlistDataSourceImpl
import com.example.ecommerce.feature.commerce.data.repo_impl.CommerceRepoImpl
import com.example.ecommerce.feature.commerce.data.repo_impl.WishlistRepoImpl
import com.example.ecommerce.feature.commerce.domain.usecase.CategoriesUseCase
import com.example.ecommerce.feature.commerce.domain.usecase.WishlistUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcommerceTheme {
                MyApp()
            }

        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EcommerceTheme {
        Greeting("Android")
    }
}