package id.ac.uinantasari.kampuscare.ui.settings

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import id.ac.uinantasari.kampuscare.databinding.FragmentSettingsBinding
import id.ac.uinantasari.kampuscare.ui.CatatanViewModel

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val vm: CatatanViewModel by activityViewModels()
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return requireNotNull(_binding).root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val b = requireNotNull(_binding)
        if (vm.pilihanTerbaru.value) b.radioNewest.isChecked = true else b.radioOldest.isChecked = true
        b.orderGroup.setOnCheckedChangeListener { _, checkedId ->
            vm.ubahUrutan(checkedId == b.radioNewest.id)
        }
    }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
