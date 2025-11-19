package com.zulfadar.sisteminformasiakademik.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.zulfadar.sisteminformasiakademik.entity.PesertaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PesertaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(p: PesertaEntity)

    @Query("SELECT COUNT(*) FROM peserta WHERE status = 'LULUS'")
    fun countLulus(): Flow<Int>

    @Query("SELECT s.nama as nama, m.namaMatpel as namaMatpel, p.nilai as nilai FROM peserta p JOIN siswa s ON p.nis = s.nis JOIN ujian u ON p.idUjian = u.idUjian JOIN mata_pelajaran m ON u.idMatpel = m.idMatpel WHERE p.status = 'GAGAL'")
    fun getYangGagal(): Flow<List<GagalDetail>>

    @Query("SELECT COUNT(*) FROM peserta WHERE idUjian = :idUjian")
    fun countPesertaByUjian(idUjian: Int): Flow<Int>
}

//data class SiswaGagal(
//    val nama: String,
//    val nis: String,
//    val namaMapel: String,
//    val nilai: Int
//)