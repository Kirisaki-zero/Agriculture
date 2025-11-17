// File: domain/repository/MainRepository.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.domain.repository)

package com.example.agricultureai.domain.repository

import com.example.agricultureai.domain.model.BatchQuality
import com.example.agricultureai.domain.model.DistributionRoute
import com.example.agricultureai.domain.model.StorageRecommendation
import com.example.agricultureai.utils.Resource

/**
 * Ini adalah 'Kontrak' (Interface) untuk Repository.
 * ViewModel (UI layer) dan UseCase (Domain layer) HANYA akan tahu
 * tentang 'interface' ini, tidak pernah tahu implementasinya.
 *
 * Perhatikan, semua fungsi me-return Model dari 'domain' (bukan DTO)
 * dan dibungkus dengan 'Resource' kita.
 */
interface MainRepository {

    suspend fun getBatchQuality(id: String): Resource<BatchQuality>

    suspend fun getOptimalRoutes(): Resource<List<DistributionRoute>>

    suspend fun getStorageRecommendation(type: String): Resource<StorageRecommendation>

    // Nanti kita bisa tambahkan fungsi yang mengambil dari DB:
    // fun getCachedBatches(): Flow<List<BatchQuality>>
}