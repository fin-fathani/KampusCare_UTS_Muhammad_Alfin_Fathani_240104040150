package id.ac.uinantasari.kampuscare.ui.detail

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import id.ac.uinantasari.kampuscare.data.Catatan
import id.ac.uinantasari.kampuscare.databinding.FragmentDetailBinding
import id.ac.uinantasari.kampuscare.ui.CatatanViewModel
import id.ac.uinantasari.kampuscare.ui.form.FormActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val vm: CatatanViewModel by activityViewModels()
    private val idCatatan get() = requireArguments().getLong(ARG_ID, -1L)
    companion object {
        private const val ARG_ID = "catatan_id"
        fun baru(id: Long) = DetailFragment().apply { arguments = Bundle().apply { putLong(ARG_ID, id) } }
    }
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return requireNotNull(_binding).root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding?.backButton?.setOnClickListener { parentFragmentManager.popBackStack() }
    }
    override fun onResume() { super.onResume(); muat() }
    private fun muat() {
        vm.ambil(idCatatan) { item ->
            if (!isAdded || _binding == null) return@ambil
            if (item == null) {
                Toast.makeText(requireContext(), "Catatan tidak ditemukan.", Toast.LENGTH_LONG).show()
                parentFragmentManager.popBackStack()
            } else tampil(item)
        }
    }
    private fun tampil(item: Catatan) {
        val b = _binding ?: return
        b.titleText.text = item.judul
        b.categoryText.text = "Kategori: ${item.kategori}"
        b.locationText.text = "Lokasi: ${item.lokasi}"
        b.dateText.text = "Dibuat: " + SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID")).format(Date(item.waktuDibuat))
        b.descriptionText.text = item.deskripsi
        b.idText.text = "ID catatan: ${item.id}"
        b.editButton.setOnClickListener { startActivity(Intent(requireContext(), FormActivity::class.java).putExtra(FormActivity.EXTRA_ID, item.id)) }
        b.deleteButton.setOnClickListener {
            AlertDialog.Builder(requireContext()).setTitle("Hapus catatan?")
                .setMessage("Catatan '${item.judul}' akan dihapus dari perangkat.")
                .setNegativeButton("Batal", null)
                .setPositiveButton("Hapus") { _, _ ->
                    b.deleteButton.isEnabled = false
                    vm.hapus(item.id) { berhasil ->
                        if (!isAdded) return@hapus
                        Toast.makeText(requireContext(), if (berhasil) "Catatan dihapus" else "Catatan tidak ditemukan", Toast.LENGTH_SHORT).show()
                        parentFragmentManager.popBackStack()
                    }
                }.show()
        }
    }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
