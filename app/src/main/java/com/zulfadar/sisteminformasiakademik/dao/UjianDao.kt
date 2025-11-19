package com.zulfadar.sisteminformasiakademik.dao

import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Embedded
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.zulfadar.sisteminformasiakademik.entity.UjianEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UjianDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(u: UjianEntity)

    @Query("SELECT u.*, m.namaMatpel as namaMatpel FROM ujian u JOIN mata_pelajaran m ON u.idMatpel = m.idMatpel ORDER BY u.tanggal DESC")
    fun getAllWithMatpel(): Flow<List<UjianWithMatpel>>

    @Query("SELECT * FROM ujian WHERE tanggal = :tanggal")
    fun getByTanggal(tanggal: Long): Flow<List<UjianEntity>>
}

data class UjianWithMatpel(
    @Embedded val ujian: UjianEntity,
    @ColumnInfo(name = "namaMatpel") val namaMatpel: String
) {
    val idUjian get() = ujian.idUjian
    val namaUjian get() = ujian.namaUjian
    val tanggal get() = ujian.tanggal
}


data class GagalDetail(
    val nama: String,
    val namaMatpel: String,
    val nilai: Int
)
