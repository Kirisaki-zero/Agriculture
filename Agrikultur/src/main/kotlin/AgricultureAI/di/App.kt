// File: di/App.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.di)

package com.example.agricultureai.di

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Ini adalah kelas Application utama.
 * Anotasi @HiltAndroidApp memberi tahu Hilt
 * untuk memulai proses 'penyuntikan dependensi' (dependency injection).
 */
@HiltAndroidApp
class App : Application() {
    // Tidak perlu kode apa-apa di sini,
    // Hilt akan mengurus sisanya.
}