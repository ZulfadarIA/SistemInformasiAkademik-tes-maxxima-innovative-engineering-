package com.zulfadar.sisteminformasiakademik

import DashboardScreen
import SiswaScreen
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zulfadar.sisteminformasiakademik.ui.AkademikViewModel
import com.zulfadar.sisteminformasiakademik.ui.LaporanScreen
import com.zulfadar.sisteminformasiakademik.ui.MatpelScreen
import com.zulfadar.sisteminformasiakademik.ui.PesertaScreen
import com.zulfadar.sisteminformasiakademik.ui.UjianScreen

@Composable
fun AppRoot(vm: AkademikViewModel) {
    var screen by remember { mutableStateOf("dashboard") }


    Surface(Modifier.fillMaxSize()) {
        when (screen) {
            "dashboard" -> DashboardScreen { screen = it }
            "siswa" -> SiswaScreen(vm = vm)
            "matpel" -> MatpelScreen(vm = vm)
            "ujian" -> UjianScreen(vm = vm)
            "peserta" -> PesertaScreen(vm = vm)
            "laporan" -> LaporanScreen(vm = vm)
            else -> DashboardScreen { screen = it }
        }
//bottom navigation
        Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
            Row(
                Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                TextButton(onClick = { screen = "dashboard" }) { Text("Home") }
                TextButton(onClick = { screen = "siswa" }) { Text("Siswa") }
                TextButton(onClick = { screen = "ujian" }) { Text("Ujian") }
                TextButton(onClick = { screen = "laporan" }) { Text("Laporan") }
            }
        }
    }
}