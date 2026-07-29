# Connect to the Internet - Jetpack Compose Product List App

Aplikasi Android modern yang dibangun menggunakan **Jetpack Compose** untuk menampilkan daftar produk secara dinamis. Proyek ini mendemonstrasikan implementasi *State Management* (Layanan API asynchronous berbasis Coroutines) dan memuat gambar secara efisien menggunakan pustaka **Glide**.

## 🚀 Fitur Utama
- **Modern UI Layout:** Menggunakan Jetpack Compose (`LazyColumn`, `Card`, `Column`, `Spacer`) dengan desain kartu yang responsif, elevasi bayangan, dan padding yang rapi.
- **State Management:** Memanfaatkan arsitektur `ViewModel` dan `sealed interface ApiState` untuk menangani status layar secara *real-time* (`Loading`, `Success`, `Error`).
- **Simulated Network Request:** Menggunakan Coroutines `delay()` untuk mensimulasikan pemuatan data (*fetching request*) guna menjamin transisi UI yang interaktif dan mulus.
- **Asynchronous Image Loading:** Integrasi penuh pustaka resmi `@OptIn(ExperimentalGlideComposeApi::class) GlideImage` untuk memuat gambar beresolusi tinggi langsung dari URL internet secara aman dengan manajemen cache bawaan.

## 🛠️ Arsitektur & Teknologi
- **Bahasa Pemrograman:** Kotlin 🚀
- **UI Framework:** Jetpack Compose (Material Design 3)
- **State Architecture:** Android Architecture Components (ViewModel & State Hoisting)
- **Image Loader:** Glide Compose Integration
- **Asynchronous Processing:** Kotlin Coroutines & Flow

## 📁 Struktur Kode Utama

### 1. Model Data (`Product.kt`)
Representasi objek produk yang digunakan di dalam aplikasi:
```kotlin
package com.example.connecttotheinternet

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Product(
    @Json(name = "id") val id: String,
    @Json(name = "image") val imgSrcUrl: String
)
# ConnectToInternet
