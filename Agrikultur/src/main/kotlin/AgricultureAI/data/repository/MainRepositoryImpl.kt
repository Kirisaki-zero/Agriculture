// File: data/repository/MainRepositoryImpl.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.data.repository)

package com.example.agricultureai.data.repository

import com.example.agricultureai.data.local.dao.QualityDao
import com.example.agricultureai.data.remote.ApiService
import com.example.agricultureai.data.remote.dto.toDomain
import com.example.agricultureai.domain.model.BatchQuality
import com.example.agricultureai.domain.model.DistributionRoute
import com.example.agricultureai.domain.model.StorageRecommendation
import com.example.agricultureai.domain.repository.MainRepository
import com.example.agricultureai.utils.Resource
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Ini adalah 'Implementasi' dari Kontrak MainRepository.
 * Kelas ini yang "kotor", dia tahu tentang ApiService (Retrofit)
 * dan DAO (Room).
 *
 * @Inject constructor: Hilt akan 'menyuntikkan' ApiService dan QualityDao
 * yang sudah kita buat di AppModule.
 */
class MainRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val dao: QualityDao
) : MainRepository { // <-- Meng-implementasi interface kita

    override suspend fun getBatchQuality(id: String): Resource<BatchQuality> {
        return try {
            val response = api.getBatchQuality(id)
            if (response.isSuccessful) {
                val dto = response.body()
                if (dto != null) {
                    // Sukses! Ubah DTO ke Domain Model lalu kirim
                    Resource.Success(dto.toDomain())
                } else {
                    Resource.Error("Respon sukses tapi data kosong.")
                }
            } else {
                Resource.Error("Gagal mengambil data: ${response.message()}")
            }
        } catch (e: HttpException) {
            Resource.Error("Error HTTP: ${e.localizedMessage ?: "Kesalahan Jaringan"}")
        } catch (e: IOException) {
            Resource.Error("Error Koneksi: Cek koneksi internet Anda.")
        }
    }

    override suspend fun getOptimalRoutes(): Resource<List<DistributionRoute>> {
        return try {
            val response = api.getOptimalRoutes()
            if (response.isSuccessful) {
                val dtoList = response.body()
                if (dtoList != null) {
                    // Ubah 'List<RouteDto>' menjadi 'List<DistributionRoute>'
                    val domainList = dtoList.map { it.toDomain() }
                    Resource.Success(domainList)
                } else {
                    Resource.Error("Respon sukses tapi data kosong.")
                }
            } else {
                Resource.Error("Gagal mengambil data: ${response.message()}")
            }
        } catch (e: HttpException) {
            Resource.Error("Error HTTP: ${e.localizedMessage ?: "Kesalahan Jaringan"}")
        } catch (e: IOException) {
            Resource.Error("Error Koneksi: Cek koneksi internet Anda.")
        }
    }

    override suspend fun getStorageRecommendation(type: String): Resource<StorageRecommendation> {
        return try {
            val response = api.getStorageRecommendation(type)
            if (response.isSuccessful) {
                val dto = response.body()
                if (dto != null) {
                    Resource.Success(dto.toDomain())
                } else {
                    Resource.Error("Respon sukses tapi data kosong.")
                }
            } else {
                Resource.Error("Gagal mengambil data: ${response.message()}")
            }
        } catch (e: HttpException) {
            Resource.Error("Error HTTP: ${e.localizedMessage ?: "Kesalahan Jaringan"}")
        } catch (e: IOException) {
            Resource.Error("Error Koneksi: Cek koneksi internet Anda.")
        }
    }
}