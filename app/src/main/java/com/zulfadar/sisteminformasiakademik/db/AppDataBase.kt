package com.zulfadar.sisteminformasiakademik.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.zulfadar.sisteminformasiakademik.dao.MataPelajaranDao
import com.zulfadar.sisteminformasiakademik.dao.PesertaDao
import com.zulfadar.sisteminformasiakademik.dao.SiswaDao
import com.zulfadar.sisteminformasiakademik.dao.UjianDao
import com.zulfadar.sisteminformasiakademik.entity.MataPelajaranEntity
import com.zulfadar.sisteminformasiakademik.entity.PesertaEntity
import com.zulfadar.sisteminformasiakademik.entity.SiswaEntity
import com.zulfadar.sisteminformasiakademik.entity.UjianEntity

@Database(
    entities = [
        SiswaEntity::class,
        MataPelajaranEntity::class,
        UjianEntity::class,
        PesertaEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun siswaDao(): SiswaDao
    abstract fun matpelDao(): MataPelajaranDao
    abstract fun ujianDao(): UjianDao
    abstract fun pesertaDao(): PesertaDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context,
                    AppDatabase::class.java,
                    "db_akademik"
                ).build().also { INSTANCE = it }
            }
    }
}