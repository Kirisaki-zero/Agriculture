// File: utils/Resource.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.utils)

package com.example.agricultureai.utils

/**
 * Kelas 'pembungkus' generik untuk data yang datang dari repository.
 * Ini membantu kita menangani status Loading, Success, dan Error di UI.
 *
 * Tipe 'sealed' berarti kita membatasi kelas ini hanya bisa
 * di-inherit oleh kelas-kelas yang ada di DALAM file ini.
 */
sealed class Resource<T>(
    val data: T? = null,      // Data (jika sukses)
    val message: String? = null // Pesan (jika error)
) {
    /**
     * Data berhasil didapatkan.
     */
    class Success<T>(data: T) : Resource<T>(data)

    /**
     * Terjadi error saat mengambil data.
     * @param message Pesan errornya.
     * @param data Data (opsional, misal data lama dari cache).
     */
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)

    /**
     * Data sedang dalam proses diambil (misal: loading spinner).
     * @param data Data (opsional, misal data lama dari cache).
     */
    class Loading<T>(data: T? = null) : Resource<T>(data)
}