package id.ac.uinantasari.kampuscare.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import id.ac.uinantasari.kampuscare.data.Catatan
import id.ac.uinantasari.kampuscare.data.CatatanRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed interface StatusUi {
    data object Memuat : StatusUi
    data object Kosong : StatusUi
    data class Berhasil(val data: List<Catatan>) : StatusUi
    data class Gagal(val pesan: String) : StatusUi
}

class CatatanViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = CatatanRepository(application)
    private val terbaru = MutableStateFlow(repo.urutanTerbaru())
    val jumlah = repo.observeJumlah().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
    val status: StateFlow<StatusUi> = terbaru.flatMapLatest { repo.observeCatatan(it) }
        .map<List<Catatan>, StatusUi> { if (it.isEmpty()) StatusUi.Kosong else StatusUi.Berhasil(it) }
        .catch { emit(StatusUi.Gagal(it.message ?: "Tidak dapat memuat data")) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StatusUi.Memuat)
    val pilihanTerbaru: StateFlow<Boolean> = terbaru.asStateFlow()
    fun ubahUrutan(isTerbaru: Boolean) { repo.simpanUrutan(isTerbaru); terbaru.value = isTerbaru }
    fun ambil(id: Long, callback: (Catatan?) -> Unit) = viewModelScope.launch {
        callback(runCatching { repo.getById(id) }.getOrNull())
    }
    fun hapus(id: Long, callback: (Boolean) -> Unit) = viewModelScope.launch {
        callback(runCatching { repo.hapus(id) }.getOrDefault(false))
    }
    fun simpan(id: Long?, judul: String, kategori: String, lokasi: String, deskripsi: String, callback: (Result<Long>) -> Unit) = viewModelScope.launch {
        callback(runCatching { repo.simpan(id, judul, kategori, lokasi, deskripsi) })
    }
    fun pesanValidasi(judul: String, kategori: String, lokasi: String, deskripsi: String) =
        repo.validasi(judul, kategori, lokasi, deskripsi)
}
