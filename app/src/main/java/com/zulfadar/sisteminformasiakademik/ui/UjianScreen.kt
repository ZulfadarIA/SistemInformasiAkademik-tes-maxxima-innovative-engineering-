package com.zulfadar.sisteminformasiakademik.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.zulfadar.sisteminformasiakademik.entity.MataPelajaranEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun UjianScreen(vm: AkademikViewModel) {
    val list by vm.ujian.collectAsState()
    val matpel by vm.matpel.collectAsState()
    var showAdd by remember { mutableStateOf(false) }


    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text("Ujian", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
            Button(onClick = { showAdd = true }) { Text("Tambah") }
        }


        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(list) { u ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text("${u.namaUjian} — ${u.namaMatpel}")
                        val date = Date(u.tanggal)
                        Text(SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date), style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }


    if (showAdd) {
        AddUjianDialog(matpel = matpel, onDismiss = { showAdd = false }) { nama, idMatpel, tanggal ->
            vm.tambahUjian(nama, idMatpel, tanggal)
            showAdd = false
        }
    }
}


@Composable
fun AddUjianDialog(matpel: List<MataPelajaranEntity>, onDismiss: () -> Unit, onSave: (String, Int, Long) -> Unit) {
    var nama by remember { mutableStateOf(TextFieldValue()) }
    var selectedMatpelIdx by remember { mutableStateOf( if(matpel.isNotEmpty()) 0 else -1) }
    val context = LocalContext.current
    var tanggalMillis by remember { mutableStateOf(System.currentTimeMillis()) }


    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())


    AlertDialog(
        onDismissRequest = onDismiss, title = { Text("Tambah Ujian") }, text = {
        Column {
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama Ujian") })


            Spacer(Modifier.height(8.dp))
            if (matpel.isEmpty()) Text("Belum ada mata pelajaran. Tambahkan terlebih dahulu.")
            else {
// simple dropdown
                Box {
                    Text(
                        "Pilih Mata Pelajaran: ${if (selectedMatpelIdx >= 0) matpel[selectedMatpelIdx].namaMatpel else "-"}",
                        Modifier
                            .fillMaxWidth()
                            .clickable { /* no-op, we use simple row below */ }
                            .padding(8.dp))
                    Column {
                        matpel.forEachIndexed { idx, m ->
                            Text(
                                m.namaMatpel, Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedMatpelIdx = idx }
                                    .padding(8.dp))
                        }
                    }
                }
            }


            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Tanggal: ${sdf.format(Date(tanggalMillis))}")
                Spacer(Modifier.width(8.dp))
            }
        }
    },
        confirmButton = {
            TextButton(onClick = {
                if (selectedMatpelIdx != -1) {
                    onSave(nama.text, matpel[selectedMatpelIdx].idMatpel, tanggalMillis)
                }
            }) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        },
    )
}