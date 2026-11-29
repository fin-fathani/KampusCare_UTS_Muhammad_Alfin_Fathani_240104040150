package id.ac.uinantasari.kampuscare.ui.list

import android.content.Intent
import android.os.Bundle
import android.view.*
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import id.ac.uinantasari.kampuscare.databinding.FragmentListBinding
import id.ac.uinantasari.kampuscare.ui.CatatanViewModel
import id.ac.uinantasari.kampuscare.ui.MainActivity
import id.ac.uinantasari.kampuscare.ui.StatusUi
import id.ac.uinantasari.kampuscare.ui.form.FormActivity
import kotlinx.coroutines.launch

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val vm: CatatanViewModel by activityViewModels()
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return requireNotNull(_binding).root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val b = requireNotNull(_binding)
        val adapter = CatatanAdapter { (requireActivity() as MainActivity).bukaDetail(it) }
        b.recycler.layoutManager = LinearLayoutManager(requireContext())
        b.recycler.adapter = adapter
        val tambah = View.OnClickListener { startActivity(Intent(requireContext(), FormActivity::class.java)) }
        b.addButton.setOnClickListener(tambah); b.emptyAddButton.setOnClickListener(tambah)
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { vm.pilihanTerbaru.collect { _binding?.orderLabel?.text = if (it) "Urutan: Terbaru dahulu" else "Urutan: Terlama dahulu" } }
                launch { vm.status.collect { s ->
                    val current = _binding ?: return@collect
                    current.emptyGroup.isVisible = s is StatusUi.Kosong
                    current.stateText.isVisible = s is StatusUi.Memuat || s is StatusUi.Gagal
                    current.stateText.text = when(s) { StatusUi.Memuat -> "Memuat catatan..."; is StatusUi.Gagal -> s.pesan; else -> "" }
                    adapter.submitList(if (s is StatusUi.Berhasil) s.data else emptyList())
                } }
            }
        }
    }
    override fun onDestroyView() { _binding?.recycler?.adapter = null; _binding = null; super.onDestroyView() }
}
