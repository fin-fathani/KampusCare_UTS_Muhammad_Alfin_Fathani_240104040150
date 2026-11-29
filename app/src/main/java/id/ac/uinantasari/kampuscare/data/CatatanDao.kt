package id.ac.uinantasari.kampuscare.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CatatanDao {
    @Query("SELECT * FROM catatan ORDER BY waktuDibuat DESC, id DESC")
    fun observeTerbaru(): Flow<List<Catatan>>
    @Query("SELECT * FROM catatan ORDER BY waktuDibuat ASC, id ASC")
    fun observeTerlama(): Flow<List<Catatan>>
    @Query("SELECT COUNT(*) FROM catatan")
    fun observeJumlah(): Flow<Int>
    @Query("SELECT * FROM catatan WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): Catatan?
    @Insert suspend fun insert(catatan: Catatan): Long
    @Update suspend fun update(catatan: Catatan): Int
    @Delete suspend fun delete(catatan: Catatan): Int
}
