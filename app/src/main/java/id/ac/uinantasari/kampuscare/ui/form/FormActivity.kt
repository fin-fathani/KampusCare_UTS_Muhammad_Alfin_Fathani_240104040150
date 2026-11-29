package id.ac.uinantasari.kampuscare.ui.form

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import id.ac.uinantasari.kampuscare.R
import id.ac.uinantasari.kampuscare.databinding.ActivityFormBinding
import id.ac.uinantasari.kampuscare.ui.CatatanViewModel

class FormActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_ID = "id_catatan"
    }

    private lateinit var b: ActivityFormBinding
    private val vm: CatatanViewModel by viewModels()
    private var busy = false
    private val editId: Long?
        get() = if (intent.hasExtra(EXTRA_ID)) intent.getLongExtra(
            EXTRA_ID,
            -1L
        ).takeIf { it > 0L } else null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityFormBinding.inflate(layoutInflater)
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(b.root)

        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(b.root) { view, insets ->
            val area = insets.getInsets(
                androidx.core.view.WindowInsetsCompat.Type.systemBars() or
                        androidx.core.view.WindowInsetsCompat.Type.ime() or
                        androidx.core.view.WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(area.left, area.top, area.right, area.bottom)
            insets
        }

        androidx.core.view.ViewCompat.requestApplyInsets(b.root)
        b.inputCategory.adapter = ArrayAdapter.createFromResource(
            this,
            R.array.kategori,
            android.R.layout.simple_spinner_dropdown_item
        )
        b.formTitle.text = if (editId == null) "Tambah Catatan" else "Ubah Catatan"
        b.cancelButton.setOnClickListener { finish() }
        b.saveButton.setOnClickListener { simpan() }
        // Saat rotasi, Android memulihkan teks dan pilihan Spinner secara otomatis.
        // Jangan menggantikan hasil restore dengan isi database lagi.
        if (editId != null && savedInstanceState == null) {
            b.saveButton.isEnabled = false
            vm.ambil(requireNotNull(editId)) { item ->
                if (isFinishing || isDestroyed) return@ambil
                if (item == null) {
                    Toast.makeText(this, "Catatan tidak ditemukan.", Toast.LENGTH_LONG).show()
                    finish()
                } else {
                    b.inputTitle.setText(item.judul)
                    b.inputLocation.setText(item.lokasi)
                    b.inputDescription.setText(item.deskripsi)
                    val kategori = resources.getStringArray(R.array.kategori).indexOf(item.kategori)
                    b.inputCategory.setSelection(kategori.coerceAtLeast(0))
                    b.saveButton.isEnabled = true
                }
            }
        }
    }

    private fun simpan() {
        if (busy) return
        val judul = b.inputTitle.text?.toString().orEmpty()
        val kategori = b.inputCategory.selectedItem?.toString().orEmpty()
        val lokasi = b.inputLocation.text?.toString().orEmpty()
        val deskripsi = b.inputDescription.text?.toString().orEmpty()
        b.titleLayout.error = null; b.locationLayout.error = null; b.descriptionLayout.error = null
        b.categoryError.isVisible = false
        val error = vm.pesanValidasi(judul, kategori, lokasi, deskripsi)
        if (error != null) {
            when {
                error.startsWith("Judul") -> b.titleLayout.error = error
                error.startsWith("Pilih") -> b.categoryError.isVisible = true
                error.startsWith("Lokasi") -> b.locationLayout.error = error
                else -> b.descriptionLayout.error = error
            }
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
            return
        }
        busy = true; b.saveButton.isEnabled = false; b.saveButton.text = "Menyimpan..."
        vm.simpan(editId, judul, kategori, lokasi, deskripsi) { result ->
            busy = false; b.saveButton.isEnabled = true; b.saveButton.text = "Simpan ke Perangkat"
            result.onSuccess {
                Toast.makeText(this, "Berhasil disimpan di perangkat (ID: $it)", Toast.LENGTH_LONG)
                    .show()
                setResult(RESULT_OK); finish()
            }.onFailure {
                Toast.makeText(this, it.message ?: "Gagal menyimpan", Toast.LENGTH_LONG).show()
            }
        }
    }
}
