// File: di/AppModule.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.di)

package com.example.agricultureai.di

import android.app.Application
import com.example.agricultureai.data.local.AppDatabase
import com.example.agricultureai.data.local.dao.QualityDao
import com.example.agricultureai.data.remote.ApiService
import com.example.agricultureai.data.repository.MainRepositoryImpl
import com.example.agricultureai.domain.repository.MainRepository
import com.example.agricultureai.utils.Constants.BASE_URL
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) // Ini berarti 'resep' ini hidup
// selama aplikasi hidup (Singleton)
object AppModule {

    // --- BAGIAN JARINGAN (NETWORK) ---

    @Provides
    @Singleton
    fun provideGson(): Gson {
        return GsonBuilder().create()
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        // Ini adalah 'logging interceptor'
        // Sangat berguna untuk melihat request API di Logcat (saat debug)
        val logging = HttpLoggingInterceptor()
        logging.setLevel(HttpLoggingInterceptor.Level.BODY)

        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient, gson: Gson): Retrofit {
        // INI ADALAH LOGIKA DARI 'RetrofitInstance.kt' KITA
        // Hilt akan otomatis mengambil 'okHttpClient' dan 'gson'
        // dari fungsi @Provides di atas.
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        // Hilt mengambil 'retrofit' dari fungsi di atas
        // lalu membuatkan implementasi ApiService untuk kita
        return retrofit.create(ApiService::class.java)
    }

    // --- BAGIAN DATABASE (LOKAL) ---

    @Provides
    @Singleton
    fun provideAppDatabase(app: Application): AppDatabase {
        // Hilt akan otomatis memberikan 'Application' context
        return AppDatabase.getInstance(app)
    }

    @Provides
    @Singleton
    fun provideQualityDao(db: AppDatabase): QualityDao {
        // Hilt akan mengambil 'db' (database) dari fungsi di atas
        return db.qualityDao()
    }

    // --- BAGIAN REPOSITORY (JEMBATAN DATA) ---

    @Provides
    @Singleton
    fun provideMainRepository(
        api: ApiService,
        dao: QualityDao
    ): MainRepository {
        // Hilt akan mengambil 'api' dan 'dao'
        // Ini adalah tempat kita akan menyatukan data
        // dari API (remote) dan DAO (lokal)

        // Perhatikan: kita return 'MainRepositoryImpl'
        // Ini adalah implementasi dari interface 'MainRepository'
        return MainRepositoryImpl(api, dao)
    }
}