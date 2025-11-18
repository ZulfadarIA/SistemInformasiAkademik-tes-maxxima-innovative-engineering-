package com.zulfadar.sisteminformasiakademik.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.zulfadar.sisteminformasiakademik.entity.UjianEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UjianDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(ujian: UjianEntity)

    @Query("""
        SELECT u.*, m.namaMatpel
        FROM ujian u
        INNER JOIN mata_pelajaran m ON u.idMatpel = m.idMatpel
        ORDER BY tanggal DESC
    """)
    fun getAllWithMatpel(): Flow<List<UjianEntity>>
}
