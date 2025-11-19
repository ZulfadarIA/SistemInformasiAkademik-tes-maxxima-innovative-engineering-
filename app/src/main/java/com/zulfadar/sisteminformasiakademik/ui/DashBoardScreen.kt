import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(onNavigate: (String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Dashboard", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = { onNavigate("siswa") },
            Modifier.fillMaxWidth()
        ) {
            Text("Data Siswa")
        }
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { onNavigate("matpel") },
            Modifier.fillMaxWidth()
        ) {
            Text("Mata Pelajaran")
        }
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { onNavigate("ujian") },
            Modifier.fillMaxWidth()
        ) {
            Text("Ujian")
        }
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { onNavigate("peserta") }
            , Modifier.fillMaxWidth()
        ) {
            Text("Peserta Ujian")
        }
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { onNavigate("laporan") },
            Modifier.fillMaxWidth()
        ) {
            Text("Laporan")
        }
    }
}