package com.zulfadar.sisteminformasiakademik.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "peserta",
    foreignKeys = [
        ForeignKey(
            entity = SiswaEntity::class,
            parentColumns = ["nis"],
            childColumns = ["nis"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = UjianEntity::class,
            parentColumns = ["idUjian"],
            childColumns = ["idUjian"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class PesertaEntity(
    @PrimaryKey(autoGenerate = true) val idPeserta: Int = 0,
    val nis: String,
    val idUjian: Int,
    val nilai: Int,
    val status: String // "LULUS" atau "GAGAL"
)
