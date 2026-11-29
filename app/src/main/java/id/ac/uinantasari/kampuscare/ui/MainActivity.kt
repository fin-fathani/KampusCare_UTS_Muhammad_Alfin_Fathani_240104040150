package id.ac.uinantasari.kampuscare.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import id.ac.uinantasari.kampuscare.R
import id.ac.uinantasari.kampuscare.databinding.ActivityMainBinding
import id.ac.uinantasari.kampuscare.ui.detail.DetailFragment
import id.ac.uinantasari.kampuscare.ui.home.HomeFragment
import id.ac.uinantasari.kampuscare.ui.list.ListFragment
import id.ac.uinantasari.kampuscare.ui.settings.SettingsFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.bottomNavigation.setOnItemSelectedListener { menu ->
            val fragment: Fragment = when (menu.itemId) {
                R.id.nav_home -> HomeFragment()
                R.id.nav_list -> ListFragment()
                R.id.nav_settings -> SettingsFragment()
                else -> return@setOnItemSelectedListener false
            }
            supportFragmentManager.popBackStackImmediate(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE)
            supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer, fragment).commit()
            true
        }
        if (savedInstanceState == null) binding.bottomNavigation.selectedItemId = R.id.nav_home
        

    }
    fun bukaDaftar() { binding.bottomNavigation.selectedItemId = R.id.nav_list }
    fun bukaDetail(id: Long) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, DetailFragment.baru(id))
            .addToBackStack("detail")
            .commit()
    }
}
