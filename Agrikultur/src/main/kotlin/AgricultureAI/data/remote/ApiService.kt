// File: data/remote/ApiService.kt

package com.example.agricultureai.data.remote // Pastikan package-nya sesuai

import com.example.agricultureai.data.remote.dto.BatchQualityDto
import com.example.agricultureai.data.remote.dto.DistributionRouteDto
import com.example.agricultureai.data.remote.dto.StorageRecommendationDto
import com.example.agricultureai.utils.Constants.API_VERSION
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Interface ini berisi semua panggilan API (endpoints) ke backend Python kita.
 * Retrofit akan "mengimplementasikan" ini untuk kita.
 */
interface ApiService {

    // Output 1: Prediksi Kualitas
    @GET("${API_VERSION}quality/{batchId}")
    suspend fun getBatchQuality(
        @Path("batchId") batchId: String
    ): Response<BatchQualityDto> // Gunakan DTO dari backend

    // Output 4: Optimasi Rute (ambil semua rute)
    @GET("${API_VERSION}routes/optimal")
    suspend fun getOptimalRoutes(): Response<List<DistributionRouteDto>>

    // Output 3: Rekomendasi Penyimpanan
    @GET("${API_VERSION}storage/{commodityType}")
    suspend fun getStorageRecommendation(
        @Path("commodityType") type: String
    ): Response<StorageRecommendationDto>

    // Nanti kita akan tambahkan fungsi @POST
    // @POST("${API_VERSION}upload/image")
    // suspend fun uploadHarvestImage(
    //    @Part image: MultipartBody.Part
    // ): Response<BatchQualityDto> // Misal server lgsg balas prediksi
}