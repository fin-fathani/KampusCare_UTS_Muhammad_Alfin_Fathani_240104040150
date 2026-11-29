package id.ac.uinantasari.kampuscare.data

import android.content.Context
import kotlinx.coroutines.flow.Flow

class CatatanRepository(context: Context) {
    private val dao = AppDatabase.get(context).catatanDao()
    private val preferences = context.applicationContext.getSharedPreferences("kampuscare_prefs", Context.MODE_PRIVATE)

    fun observeCatatan(terbaru: Boolean): Flow<List<Catatan>> =
        if (terbaru) dao.observeTerbaru() else dao.observeTerlama()
    fun observeJumlah() = dao.observeJumlah()
    fun urutanTerbaru(): Boolean = preferences.getBoolean("urutan_terbaru", true)
    fun simpanUrutan(terbaru: Boolean) { preferences.edit().putBoolean("urutan_terbaru", terbaru).apply() }
    suspend fun getById(id: Long): Catatan? = dao.getById(id)

    // Semua validasi dijaga di lapisan Repository, bukan hanya di XML.
    fun validasi(judul: String, kategori: String, lokasi: String, deskripsi: String): String? {
        if (judul.trim().length !in 5..100) return "Judul wajib 5–100 karakter."
        if (kategori !in listOf("Penerangan", "Kebersihan", "Perabot", "Jaringan", "Lainnya")) return "Pilih kategori yang valid."
        if (lokasi.trim().length !in 3..80) return "Lokasi wajib 3–80 karakter."
        if (deskripsi.trim().length !in 20..500) return "Deskripsi wajib 20–500 karakter."
        return null
    }

    suspend fun simpan(id: Long?, judul: String, kategori: String, lokasi: String, deskripsi: String): Long {
        val error = validasi(judul, kategori, lokasi, deskripsi)
        if (error != null) throw IllegalArgumentException(error)
        val j = judul.trim(); val l = lokasi.trim(); val d = deskripsi.trim()
        return if (id == null) {
            dao.insert(Catatan(judul = j, kategori = kategori, lokasi = l, deskripsi = d))
        } else {
            val lama = dao.getById(id) ?: throw NoSuchElementException("Catatan tidak ditemukan.")
            val hasil = dao.update(lama.copy(judul = j, kategori = kategori, lokasi = l, deskripsi = d))
            if (hasil == 0) throw NoSuchElementException("Catatan tidak ditemukan.")
            id // id dan waktuDibuat tetap
        }
    }
    suspend fun hapus(id: Long): Boolean {
        val lama = dao.getById(id) ?: return false
        return dao.delete(lama) > 0
    }
}
