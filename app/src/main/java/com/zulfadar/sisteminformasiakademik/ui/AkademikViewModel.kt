package com.zulfadar.sisteminformasiakademik.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zulfadar.sisteminformasiakademik.dao.GagalDetail
import com.zulfadar.sisteminformasiakademik.entity.MataPelajaranEntity
import com.zulfadar.sisteminformasiakademik.entity.PesertaEntity
import com.zulfadar.sisteminformasiakademik.entity.SiswaEntity
import com.zulfadar.sisteminformasiakademik.entity.UjianEntity
import com.zulfadar.sisteminformasiakademik.repository.AkademikRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AkademikViewModel(
    private val repo: AkademikRepository
) : ViewModel() {
    val siswa = repo.getSiswa().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val matpel = repo.getMatpel().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val ujian = repo.getUjian().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())


    val jumlahLulus = repo.countLulus().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
    val gagal = repo.getYangGagal().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList<GagalDetail>())


    fun tambahSiswa(nis: String, nama: String, alamat: String) = viewModelScope.launch {
        repo.insertSiswa(SiswaEntity(nis = nis, nama = nama, alamat = alamat))
    }


    fun tambahMatpel(nama: String) = viewModelScope.launch {
        repo.insertMatpel(MataPelajaranEntity(namaMatpel = nama))
    }


    fun tambahUjian(nama: String, idMatpel: Int, tanggal: Long) = viewModelScope.launch {
        repo.insertUjian(UjianEntity(namaUjian = nama, idMatpel = idMatpel, tanggal = tanggal))
    }


    fun tambahPeserta(nis: String, idUjian: Int, nilai: Int) = viewModelScope.launch {
        val status = if (nilai >= 75) "LULUS" else "GAGAL"
        repo.tambahPeserta(PesertaEntity(nis = nis, idUjian = idUjian, nilai = nilai, status = status))
    }


    fun jumlahPesertaOfUjian(idUjian: Int): StateFlow<Int> {
        return repo.countPesertaByUjian(idUjian).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
    }
}