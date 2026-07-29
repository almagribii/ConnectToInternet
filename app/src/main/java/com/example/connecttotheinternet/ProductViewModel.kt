package com.example.connecttotheinternet

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// DEFINISI STATUS API (Jangan sampai terhapus)
sealed interface ApiState {
    data class Success(val products: List<Product>) : ApiState
    object Error : ApiState
    object Loading : ApiState
}

class ProductViewModel : ViewModel() {
    var apiState: ApiState by mutableStateOf(ApiState.Loading)
        private set

    init {
        getProductsFromApi()
    }

    private fun getProductsFromApi() {
        viewModelScope.launch {
            apiState = ApiState.Loading
            try {
                // Simulasi loading 1 detik agar transisi UI mulus
                delay(1000)

                // Data tiruan lokal yang dijamin langsung lolos ke layar
                val mockProducts = listOf(
                    Product(id = "1", imgSrcUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500"),
                    Product(id = "2", imgSrcUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500"),
                    Product(id = "3", imgSrcUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500"),
                    Product(id = "4", imgSrcUrl = "https://images.unsplash.com/photo-1572635196237-14b3f281503f?w=500"),
                    Product(id = "5", imgSrcUrl = "https://images.unsplash.com/photo-1560343090-f0409e92791a?w=500")
                )

                apiState = ApiState.Success(mockProducts)
            } catch (e: Exception) {
                apiState = ApiState.Error
            }
        }
    }
}