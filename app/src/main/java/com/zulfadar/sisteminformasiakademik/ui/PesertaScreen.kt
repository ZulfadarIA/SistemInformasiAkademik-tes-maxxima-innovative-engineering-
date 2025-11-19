package com.zulfadar.sisteminformasiakademik.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.zulfadar.sisteminformasiakademik.dao.UjianWithMatpel
import com.zulfadar.sisteminformasiakademik.entity.SiswaEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@Composable
fun PesertaScreen(vm: AkademikViewModel) {
    val siswa by vm.siswa.collectAsState()
    val ujian by vm.ujian.collectAsState()
    var showAdd by remember { mutableStateOf(false) }


    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text("Peserta Ujian", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
            Button(onClick = { showAdd = true }) { Text("Tambah") }
        }


        Spacer(Modifier.height(12.dp))
// Show simple info: list ujian and count peserta
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(ujian) { u ->
                val jumlahState = vm.jumlahPesertaOfUjian(u.idUjian).collectAsState()
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text("${u.namaUjian} — ${u.namaMatpel}")
                        Text("Tanggal: ${SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(
                            Date(u.tanggal)
                        )}")
                        Text("Jumlah Peserta: ${jumlahState.value}")
                    }
                }
            }
        }
    }


    if (showAdd) {
        AddPesertaDialog(siswa = siswa, ujian = ujian, onDismiss = { showAdd = false }) { nis, idUjian, nilai ->
            vm.tambahPeserta(nis, idUjian, nilai)
            showAdd = false
        }
    }
}

@Composable
fun AddPesertaDialog(siswa: List<SiswaEntity>, ujian: List<UjianWithMatpel>, onDismiss: () -> Unit, onSave: (String, Int, Int) -> Unit) {
    var selectedSiswaIdx by remember { mutableStateOf(if (siswa.isNotEmpty()) 0 else -1) }
    var selectedUjianIdx by remember { mutableStateOf(if (ujian.isNotEmpty()) 0 else -1) }
    var nilaiStr by remember { mutableStateOf(TextFieldValue("")) }


    AlertDialog(onDismissRequest = onDismiss, title = { Text("Tambah Peserta") }, text = {
        Column {
            if (siswa.isEmpty()) Text("Belum ada siswa. Tambahkan siswa terlebih dahulu.")
            else {
                Text("Pilih Siswa: ${siswa[selectedSiswaIdx].nama}")
                siswa.forEachIndexed { idx, s -> Text(s.nama, Modifier.clickable { selectedSiswaIdx = idx }.padding(6.dp)) }
            }


            Spacer(Modifier.height(8.dp))
            if (ujian.isEmpty()) Text("Belum ada ujian. Tambahkan ujian terlebih dahulu.")
            else {
                Text("Pilih Ujian: ${ujian[selectedUjianIdx].namaUjian}")
                ujian.forEachIndexed { idx, u -> Text("${u.namaUjian} — ${u.namaMatpel}", Modifier.clickable { selectedUjianIdx = idx }.padding(6.dp)) }
            }


            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = nilaiStr, onValueChange = { nilaiStr = it }, label = { Text("Nilai (0-100)") })
        }
    }, confirmButton = {
        TextButton(onClick = {
            val nis = if (selectedSiswaIdx>=0) siswa[selectedSiswaIdx].nis else ""
            val idUjian = if (selectedUjianIdx>=0) ujian[selectedUjianIdx].idUjian else -1
            val nilai = nilaiStr.text.toIntOrNull() ?: -1
            if (nis.isNotBlank() && idUjian>=0 && nilai in 0..100) onSave(nis, idUjian, nilai)
        }) { Text("Simpan") }
    }, dismissButton = { TextButton(onClick = onDismiss) { Text("Batal") } })
}