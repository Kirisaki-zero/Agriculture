// File: data/local/AppDatabase.kt
// (Pastikan package-nya sesuai, misal: com.example.agricultureai.data.local)

package com.example.agricultureai.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.agricultureai.data.local.dao.QualityDao

/**
 * Kelas Database utama untuk aplikasi.
 * Ini adalah "pemegang" database dan penghubung utama ke data lokal.
 *
 * @param entities Daftar semua kelas @Entity yang kita miliki.
 * @param version Versi database. NAIKKAN angka ini jika kamu mengubah skema/tabel.
 * @param exportSchema Sebaiknya false untuk proyek awal.
 */
@Database(
    entities = [BatchQualityEntity::class], // 1. Daftarkan Entity kita di sini
    version = 1,                            // 2. Tentukan Versi DB
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // 3. Buat fungsi abstract agar Room tahu tentang DAO kita
    abstract fun qualityDao(): QualityDao

    // 'companion object' adalah cara kita membuat database ini
    // hanya ada SATU (Singleton) di seluruh aplikasi.
    companion object {

        // @Volatile memastikan variabel ini selalu update
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Fungsi untuk mengambil instance database
        fun getInstance(context: Context): AppDatabase {
            // 'synchronized' memastikan hanya 1 thread
            // yang bisa membuat database pada satu waktu
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "agri_ai_database.db" // Nama file database
                )
                    .fallbackToDestructiveMigration() // Opsi jika ganti versi
                    .build()

                INSTANCE = instance
                return instance
            }
        }
    }
}