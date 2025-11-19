package com.zulfadar.sisteminformasiakademik.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.zulfadar.sisteminformasiakademik.repository.AkademikRepository

class AkademikViewModelFactory(
    private val repo: AkademikRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AkademikViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AkademikViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown VM class")
    }
}