package com.example.finals

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.finals.databinding.FragmentGridMenuBinding

class GridMenuFragment : Fragment(R.layout.fragment_grid_menu) {

    private var _binding: FragmentGridMenuBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentGridMenuBinding.bind(view)


        val manager = GridLayoutManager(context, 7)
        manager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int = when (position % 3) {
                0, 2 -> 3
                else -> 1
            }
        }
        binding.recyclerView.layoutManager = manager


        val items = listOf(
            StoreItem("Building tools \n and materials", "", 0.0, "https://images.unsplash.com/photo-1513104890138-7c749659a591?q=80&w=500"),
            StoreItem("EMPTY", ""),
            StoreItem("Groceries", "", 0.0, "https://images.unsplash.com/photo-1542838132-92c53300491e?q=80&w=500"),
            StoreItem("EMPTY", ""),
            StoreItem("EMPTY", ""),
            StoreItem("EMPTY", ""),
            StoreItem("Pharmacy", "", 0.0, "https://images.unsplash.com/photo-1586015555751-63bb77f4322a?q=80&w=500"),
            StoreItem("EMPTY", ""),
            StoreItem("Other", "", 0.0, "https://images.unsplash.com/photo-1523275335684-37898b6baf30?q=80&w=500")
        )

        binding.recyclerView.adapter = CardAdapter(items) { selectedItem ->
            val firebaseNode = when (selectedItem.category) {
                "Building tools \n and materials" -> "stores"
                "Groceries" -> "products"
                "Pharmacy"  -> "pharmacy"
                "Other"     -> "other"
                else        -> "stores"
            }

            val bundle = Bundle().apply { putString("categoryNode", firebaseNode) }
            val storeListFragment = StoreList().apply { arguments = bundle }

            parentFragmentManager.beginTransaction()
                .setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
                .replace(R.id.nav_host_container, storeListFragment)
                .addToBackStack(null)
                .commit()
        }


        binding.btnViewOrders.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_container, Orders())
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}