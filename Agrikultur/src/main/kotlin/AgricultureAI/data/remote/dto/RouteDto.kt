// File: data/remote/dto/RouteDto.kt
package com.example.agricultureai.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO untuk data Optimasi Rute.
 *
 * Contoh JSON:
 * {
 * "batch_id": "Batch A",
 * "destination": "Surabaya",
 * "eta_hours": 10,
 * "predicted_quality_on_arrival": 87.0
 * }
 */
data class RouteDto(

    @SerializedName("batch_id")
    val batchId: String,

    @SerializedName("destination")
    val destination: String,

    @SerializedName("eta_hours")
    val etaHours: Int,

    @SerializedName("predicted_quality_on_arrival")
    val predictedQualityOnArrival: Double
)