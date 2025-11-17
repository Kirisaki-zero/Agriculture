// File: data/remote/dto/BatchQualityDto.kt
package com.example.agricultureai.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object (DTO) untuk Kualitas Batch.
 * Nama variabel di sini HARUS cocok dengan nama field di JSON
 * yang dikirim oleh backend Python.
 *
 * Contoh JSON:
 * {
 * "batch_id": "042",
 * "grade": "A",
 * "damage_percentage": 3.0,
 * "estimated_shelf_life_days": 6,
 * "ripeness_index": 0.85
 * }
 */
data class BatchQualityDto(

    @SerializedName("batch_id")
    val batchId: String,

    @SerializedName("grade")
    val grade: String,

    @SerializedName("damage_percentage")
    val damagePercentage: Double,

    @SerializedName("estimated_shelf_life_days")
    val estimatedShelfLifeDays: Int,

    @SerializedName("ripeness_index")
    val ripenessIndex: Double
)