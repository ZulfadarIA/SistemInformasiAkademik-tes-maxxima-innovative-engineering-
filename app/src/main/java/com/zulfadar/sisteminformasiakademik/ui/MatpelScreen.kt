package com.zulfadar.sisteminformasiakademik.ui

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

@Composable
fun MatpelScreen(viewModel: AkademikViewModel) {
    val list by viewModel.matpel.collectAsState()
    var showAdd by remember { mutableStateOf(false) }


    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text("Mata Pelajaran", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
            Button(onClick = { showAdd = true }) { Text("Tambah") }
        }


        Spacer(Modifier.height(12.dp))
        LazyColumn { items(list) { m -> Card(Modifier.fillMaxWidth().padding(4.dp)) { Text(m.namaMatpel, Modifier.padding(12.dp)) } } }
    }


    if (showAdd) {
        AddMatpelDialog(onDismiss = { showAdd = false }) { nama ->
            viewModel.tambahMatpel(nama)
            showAdd = false
        }
    }
}


@Composable
fun AddMatpelDialog(onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var nama by remember { mutableStateOf(TextFieldValue()) }
    AlertDialog(onDismissRequest = onDismiss, title = { Text("Tambah Matpel") }, text = {
        OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Matpel") })
    }, confirmButton = {
        TextButton(onClick = { if (nama.text.isNotBlank()) onSave(nama.text.trim()) }) { Text("Simpan") }
    }, dismissButton = { TextButton(onClick = onDismiss) { Text("Batal") } })
}