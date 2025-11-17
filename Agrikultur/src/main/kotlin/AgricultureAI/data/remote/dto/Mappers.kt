// File: data/remote/dto/Mappers.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.data.remote.dto)

package com.example.agricultureai.data.remote.dto

import com.example.agricultureai.domain.model.BatchQuality
import com.example.agricultureai.domain.model.DistributionRoute
import com.example.agricultureai.domain.model.StorageRecommendation

/*
 * File ini berisi 'extension functions' untuk mengubah
 * DTO (Data Transfer Object) dari API
 * menjadi Domain Model (yang akan dipakai oleh UI).
 */

fun BatchQualityDto.toDomain(): BatchQuality {
    return BatchQuality(
        batchId = this.batchId,
        grade = this.grade,
        damagePercentage = this.damagePercentage,
        estimatedShelfLifeDays = this.estimatedShelfLifeDays,
        ripenessIndex = this.ripenessIndex
    )
}

fun RouteDto.toDomain(): DistributionRoute {
    return DistributionRoute(
        batchId = this.batchId,
        destination = this.destination,
        etaHours = this.etaHours,
        predictedQualityOnArrival = this.predictedQualityOnArrival
    )
}

fun StorageDto.toDomain(): StorageRecommendation {
    return StorageRecommendation(
        commodityType = this.commodityType,
        optimalTemperature = this.optimalTemperature,
        optimalHumidity = this.optimalHumidity,
        notes = this.notes
    )
}