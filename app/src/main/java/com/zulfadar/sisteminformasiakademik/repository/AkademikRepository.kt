package com.zulfadar.sisteminformasiakademik.repository

import com.zulfadar.sisteminformasiakademik.db.AppDatabase
import com.zulfadar.sisteminformasiakademik.entity.MataPelajaranEntity
import com.zulfadar.sisteminformasiakademik.entity.PesertaEntity
import com.zulfadar.sisteminformasiakademik.entity.SiswaEntity
import com.zulfadar.sisteminformasiakademik.entity.UjianEntity

class AkademikRepository(
    private val db: AppDatabase
) {
    fun getSiswa() = db.siswaDao().getAll()
    suspend fun insertSiswa(s: SiswaEntity) = db.siswaDao().insert(s)
    suspend fun updateSiswa(s: SiswaEntity) = db.siswaDao().update(s)

    fun getMatpel() = db.matpelDao().getAll()
    suspend fun insertMatpel(m: MataPelajaranEntity) = db.matpelDao().insert(m)

    fun getUjian() = db.ujianDao().getAllWithMatpel()
    suspend fun insertUjian(u: UjianEntity) = db.ujianDao().insert(u)
    fun getUjianByTanggal(tanggal: Long) = db.ujianDao().getByTanggal(tanggal)

    suspend fun tambahPeserta(p: PesertaEntity) = db.pesertaDao().insert(p)
    fun countLulus() = db.pesertaDao().countLulus()
    fun getYangGagal() = db.pesertaDao().getYangGagal()
    fun countPesertaByUjian(idUjian: Int) = db.pesertaDao().countPesertaByUjian(idUjian)
}