package com.zulfadar.sisteminformasiakademik.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.zulfadar.sisteminformasiakademik.entity.SiswaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SiswaDao {
    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insert(siswa: SiswaEntity)

    @Update
    suspend fun update(siswa: SiswaEntity)

    @Delete
    suspend fun delete(siswa: SiswaEntity)

    @Query("SELECT * FROM siswa ORDER BY nama ASC")
    fun getAll(): Flow<List<SiswaEntity>>
}