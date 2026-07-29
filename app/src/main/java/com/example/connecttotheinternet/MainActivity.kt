package com.example.connecttotheinternet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.connecttotheinternet.ui.theme.ConnectToTheInternetTheme // Sesuaikan dengan nama theme project Anda

class MainActivity : ComponentActivity() {

    // Menginisialisasi ViewModel menggunakan delegasi viewModels()
    private val viewModel: ProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ConnectToTheInternetTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Membaca state dari ViewModel
                    val state = viewModel.apiState
                    ProductAppScreen(apiState = state)
                }
            }
        }
    }
}

@Composable
fun ProductAppScreen(apiState: ApiState) {
    when (apiState) {
        is ApiState.Loading -> {
            // Tampilan loading (Placeholder saat memuat)
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is ApiState.Success -> {
            // Tampilan sukses jika data berhasil diambil
            ProductList(products = apiState.products)
        }
        is ApiState.Error -> {
            // Tampilan jika terjadi kesalahan koneksi terputus
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Gagal mengambil data dari FakeStoreAPI!.")
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ProductList(products: List<Product>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(products) { product ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                // ISI KONTEN CARD DI DALAM KURUNG KURAWAL INI
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    GlideImage(
                        model = product.imgSrcUrl,
                        contentDescription = "Product Image",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "ID Produk: ${product.id}",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}