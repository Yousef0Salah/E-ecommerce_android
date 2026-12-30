package com.example.ecommerce.feature.commerce.presentation.screens.taps.home_tab

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerce.core.network.NetworkModule
import com.example.ecommerce.feature.commerce.data.datasource_impl.CommerceDataSourceImpl
import com.example.ecommerce.feature.commerce.data.repo_impl.CommerceRepoImpl
import com.example.ecommerce.feature.commerce.domain.entity.CategoryEntity
import com.example.ecommerce.feature.commerce.domain.usecase.BrandsUseCase
import com.example.ecommerce.feature.commerce.domain.usecase.CategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeView(
    var isCategoriesLoading: Boolean = false,
    var categoriesList: List<CategoryEntity> = emptyList(),
    var categoryErrorMessage: String? = null,
    var isBrandsLoading: Boolean = false,
    var brandsList: List<CategoryEntity> = emptyList(),
    var brandsErrorMessage: String? = null,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    val getCategoriesUseCase: CategoriesUseCase,
    val getBrandsUseCase: BrandsUseCase
) : ViewModel() {
    private var _state: MutableStateFlow<HomeView> = MutableStateFlow(HomeView())
    var state: StateFlow<HomeView> = _state


    fun loadCategories() {
        _state.value = _state.value.copy(isCategoriesLoading = true)
        viewModelScope.launch {
            try {
                val categoriesList = getCategoriesUseCase.call()
                _state.emit(
                    _state.value.copy(
                        isCategoriesLoading = false,
                        categoriesList = categoriesList
                    )
                )
            } catch (e: Throwable) {
                _state.emit(
                    _state.value.copy(
                        isCategoriesLoading = false,
                        categoryErrorMessage = e.toString() ?: "Error something"
                    )
                )
            }
        }
    }

    fun loadBrands() {
        _state.value = _state.value.copy(isBrandsLoading = true)
        viewModelScope.launch {
            try {
                val brandsList = getBrandsUseCase.call()
                _state.emit(
                    _state.value.copy(
                        isBrandsLoading = false,
                        brandsList = brandsList
                    )
                )
            } catch (e: Throwable) {
                _state.emit(
                    _state.value.copy(
                        isBrandsLoading = false,
                        categoryErrorMessage = e.toString() ?: "Error something"
                    )
                )
            }
        }
    }

    init {

        loadCategories()
        loadBrands()

    }

}