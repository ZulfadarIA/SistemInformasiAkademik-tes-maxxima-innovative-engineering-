package com.zulfadar.sisteminformasiakademik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.zulfadar.sisteminformasiakademik.db.AppDatabase
import com.zulfadar.sisteminformasiakademik.repository.AkademikRepository
import com.zulfadar.sisteminformasiakademik.ui.AkademikViewModel
import com.zulfadar.sisteminformasiakademik.ui.AkademikViewModelFactory
import com.zulfadar.sisteminformasiakademik.ui.theme.SistemInformasiAkademikTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = AppDatabase.getInstance(applicationContext)
        val repo = AkademikRepository(db)
        val vmFactory = AkademikViewModelFactory(repo)
        val vm = ViewModelProvider(this, vmFactory).get(AkademikViewModel::class.java)
        setContent {
            SistemInformasiAkademikTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier.fillMaxSize().padding(innerPadding)
                    ) {
                        AppRoot(vm)
                    }
                }
            }
        }
    }
}

