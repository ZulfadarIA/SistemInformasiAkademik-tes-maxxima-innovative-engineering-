package com.zulfadar.sisteminformasiakademik.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LaporanScreen(vm: AkademikViewModel) {
    val jumlahLulus by vm.jumlahLulus.collectAsState()
    val gagal by vm.gagal.collectAsState()


    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Laporan", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))


        Card(Modifier.fillMaxWidth().padding(4.dp)) { Column(Modifier.padding(12.dp)) { Text("Jumlah Siswa Lulus: $jumlahLulus") } }


        Spacer(Modifier.height(12.dp))
        Text("Daftar Gagal:")
        LazyColumn { items(gagal) { g -> Card(Modifier.fillMaxWidth().padding(4.dp)) { Column(Modifier.padding(8.dp)) { Text(g.nama); Text("Matpel: ${g.namaMatpel} — Nilai: ${g.nilai}") } } } }
    }
}