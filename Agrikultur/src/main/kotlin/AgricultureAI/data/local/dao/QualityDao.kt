// File: data/local/dao/QualityDao.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.data.local.dao)

package com.example.agricultureai.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.agricultureai.data.local.BatchQualityEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) untuk tabel BatchQuality.
 * Berisi semua metode untuk mengakses database.
 */
@Dao
interface QualityDao {

    /**
     * Memasukkan daftar batch.
     * Jika ada data dengan 'batchId' yang sama, data lama akan DIGANTI.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllBatches(batches: List<BatchQualityEntity>)

    /**
     * Mengambil semua data batch dari tabel,
     * diurutkan berdasarkan ID-nya.
     * Menggunakan 'Flow' agar UI otomatis update saat data berubah.
     */
    @Query("SELECT * FROM quality_batches ORDER BY batchId DESC")
    fun getAllBatches(): Flow<List<BatchQualityEntity>>

    /**
     * Mengambil satu batch berdasarkan ID-nya.
     */
    @Query("SELECT * FROM quality_batches WHERE batchId = :id")
    suspend fun getBatchById(id: String): BatchQualityEntity?

    /**
     * Menghapus semua data dari tabel.
     */
    @Query("DELETE FROM quality_batches")
    suspend fun clearAllBatches()
}