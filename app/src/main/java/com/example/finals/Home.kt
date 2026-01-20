package com.example.finals
// bottomNavigation ისჰოსტი.
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.finals.databinding.FragmentHomeBinding

class Home : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)


        if (savedInstanceState == null) {
            replaceTab(GridMenuFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    replaceTab(GridMenuFragment())
                    true
                }
                R.id.nav_search -> {
                    replaceTab(Search())
                    true
                }
                R.id.nav_orders -> {
                    replaceTab(Orders())
                    true
                }
                R.id.nav_profile -> {
                    replaceTab(Profile())
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceTab(fragment: Fragment) {
        childFragmentManager.beginTransaction()
            .replace(R.id.nav_host_container, fragment)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}