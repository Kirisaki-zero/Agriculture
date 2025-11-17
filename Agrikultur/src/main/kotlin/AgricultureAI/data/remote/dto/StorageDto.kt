// File: data/remote/dto/StorageDto.kt
package com.example.agricultureai.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO untuk data Rekomendasi Penyimpanan.
 *
 * Contoh JSON:
 * {
 * "commodity_type": "Tomat",
 * "optimal_temperature": "4°C - 6°C",
 * "optimal_humidity": "85% - 90%",
 * "notes": "Pindahkan ke cold storage segera"
 * }
 */
data class StorageDto(

    @SerializedName("commodity_type")
    val commodityType: String,

    @SerializedName("optimal_temperature")
    val optimalTemperature: String,

    @SerializedName("optimal_humidity")
    val optimalHumidity: String,

    @SerializedName("notes")
    val notes: String
)