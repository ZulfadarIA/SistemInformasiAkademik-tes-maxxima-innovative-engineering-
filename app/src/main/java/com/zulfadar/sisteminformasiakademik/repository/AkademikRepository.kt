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
    suspend fun insertSiswa(data: SiswaEntity) = db.siswaDao().insert(data)

    fun getMatpel() = db.matpelDao().getAll()
    suspend fun insertMatpel(data: MataPelajaranEntity) = db.matpelDao().insert(data)

    fun getUjian() = db.ujianDao().getAllWithMatpel()
    suspend fun insertUjian(data: UjianEntity) = db.ujianDao().insert(data)

    suspend fun tambahPeserta(data: PesertaEntity) = db.pesertaDao().insert(data)
    fun countLulus() = db.pesertaDao().countLulus()
    fun getGagal() = db.pesertaDao().getYangGagal()
}