package com.example.finals

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.finals.databinding.FragmentPreviewOrderBinding

class PreviewOrderFragment : Fragment(R.layout.fragment_preview_order) {

    private var _binding: FragmentPreviewOrderBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrderViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentPreviewOrderBinding.bind(view)

        viewModel.cartItems.observe(viewLifecycleOwner) { items ->

            val trueTotal = items.sumOf { it.price * it.quantity }


            val totalCount = items.sumOf { it.quantity }

            binding.tvPreview.text = "Items: $totalCount | Total: ${String.format("%.2f", trueTotal)} ₾"
        }

        binding.btnGoToBuy.setOnClickListener {

            viewModel.completeOrder()

            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_container, BuyFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}