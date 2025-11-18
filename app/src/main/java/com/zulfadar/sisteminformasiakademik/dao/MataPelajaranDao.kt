package com.zulfadar.sisteminformasiakademik.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.zulfadar.sisteminformasiakademik.entity.MataPelajaranEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MataPelajaranDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(matpel: MataPelajaranEntity)

    @Update
    suspend fun update(matpel: MataPelajaranEntity)

    @Delete
    suspend fun delete(matpel: MataPelajaranEntity)

    @Query("SELECT * FROM mata_pelajaran ORDER BY namaMatpel ASC")
    fun getAll(): Flow<List<MataPelajaranEntity>>
}