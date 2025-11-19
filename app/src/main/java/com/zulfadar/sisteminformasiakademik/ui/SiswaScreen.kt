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
import com.zulfadar.sisteminformasiakademik.ui.AkademikViewModel

@Composable
fun SiswaScreen(vm: AkademikViewModel) {
    val list by vm.siswa.collectAsState()
    var showAdd by remember { mutableStateOf(false) }


    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text("Data Siswa", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
            Button(onClick = { showAdd = true }) { Text("Tambah") }
        }


        Spacer(Modifier.height(12.dp))


        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(list) { s ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text("${s.nis} - ${s.nama}")
                        Text(s.alamat, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }


    if (showAdd) {
        AddSiswaDialog(onDismiss = { showAdd = false }) { nis, nama, alamat ->
            vm.tambahSiswa(nis, nama, alamat)
            showAdd = false
        }
    }
}


@Composable
fun AddSiswaDialog(onDismiss: () -> Unit, onSave: (String, String, String) -> Unit) {
    var nis by remember { mutableStateOf(TextFieldValue()) }
    var nama by remember { mutableStateOf(TextFieldValue()) }
    var alamat by remember { mutableStateOf(TextFieldValue()) }


    AlertDialog(onDismissRequest = onDismiss, title = { Text("Tambah Siswa") }, text = {
        Column {
            OutlinedTextField(value = nis, onValueChange = { nis = it }, label = { Text("NIS") })
            OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama") })
            OutlinedTextField(value = alamat, onValueChange = { alamat = it }, label = { Text("Alamat") })
        }
    }, confirmButton = {
        TextButton(onClick = {
            if (nis.text.isNotBlank() && nama.text.isNotBlank()) onSave(nis.text.trim(), nama.text.trim(), alamat.text.trim())
        }) { Text("Simpan") }
    }, dismissButton = {
        TextButton(onClick = onDismiss) { Text("Batal") }
    })
}