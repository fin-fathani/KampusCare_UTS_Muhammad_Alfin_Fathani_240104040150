package id.ac.uinantasari.kampuscare.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import id.ac.uinantasari.kampuscare.databinding.FragmentHomeBinding
import id.ac.uinantasari.kampuscare.ui.CatatanViewModel
import id.ac.uinantasari.kampuscare.ui.MainActivity
import id.ac.uinantasari.kampuscare.ui.form.FormActivity
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val vm: CatatanViewModel by activityViewModels()
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return requireNotNull(_binding).root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val b = requireNotNull(_binding)
        b.addButton.setOnClickListener { startActivity(Intent(requireContext(), FormActivity::class.java)) }
        b.listButton.setOnClickListener { (requireActivity() as MainActivity).bukaDaftar() }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.jumlah.collect { _binding?.countText?.text = it.toString() }
            }
        }
    }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
