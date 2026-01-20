package com.example.finals

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.finals.databinding.FragmentOrdersBinding

class Orders : Fragment(R.layout.fragment_orders) {

    private var _binding: FragmentOrdersBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrderViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentOrdersBinding.bind(view)

        binding.recyclerViewOrders.layoutManager = LinearLayoutManager(context)


        viewModel.orderHistory.observe(viewLifecycleOwner) { history ->

            binding.recyclerViewOrders.adapter = HistoryAdapter(history)
        }

        binding.backButtonOrders.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}