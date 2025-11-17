// File: data/local/BatchQualityEntity.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.data.local)

package com.example.agricultureai.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Ini adalah Entity atau definisi Tabel untuk database Room.
 * Ini akan menyimpan data kualitas batch secara lokal.
 *
 * @param tableName nama tabel di database SQLite.
 */
@Entity(tableName = "quality_batches")
data class BatchQualityEntity(

    // @PrimaryKey menandakan ini adalah ID unik untuk setiap baris
    @PrimaryKey
    val batchId: String,

    val grade: String,
    val damagePercentage: Double,
    val estimatedShelfLifeDays: Int,
    val ripenessIndex: Double

    // Nanti kita bisa tambahkan kolom lain, misal:
    // val lastCheckedTimestamp: Long
)