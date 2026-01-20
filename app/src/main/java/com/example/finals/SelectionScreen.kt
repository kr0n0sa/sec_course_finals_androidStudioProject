package com.example.finals

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.finals.databinding.FragmentSelectionScreenBinding
import com.google.firebase.database.FirebaseDatabase

class SelectionScreen : Fragment(R.layout.fragment_selection_screen) {

    private var _binding: FragmentSelectionScreenBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrderViewModel by activityViewModels()

    private val fullItemsList = mutableListOf<StoreItem>()
    private val filteredItemsList = mutableListOf<StoreItem>()
    private lateinit var adapter: SelectionAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSelectionScreenBinding.bind(view)

        val storeName = arguments?.getString("storeName") ?: ""
        val node = arguments?.getString("categoryNode") ?: "stores"

        setupRecyclerView()
        fetchProducts(node, storeName)
        setupSearchLogic()

        binding.btnGoToPreview.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_container, PreviewOrderFragment())
                .addToBackStack(null)
                .commit()
        }

        binding.backButtonSelectionScreen.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun setupRecyclerView() {
        adapter = SelectionAdapter(filteredItemsList) { item ->
            viewModel.updateItem(item, item.quantity)
        }
        binding.storeRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.storeRecyclerView.adapter = adapter
    }

    private fun fetchProducts(node: String, storeName: String) {
        val database = FirebaseDatabase.getInstance().getReference(node)

        database.orderByChild("name").equalTo(storeName).get().addOnSuccessListener { snapshot ->
            fullItemsList.clear()
            for (storeSnapshot in snapshot.children) {

                val storeImageUrl = storeSnapshot.child("imageUrl").value.toString()
                if (storeImageUrl.isNotEmpty()) {
                    Glide.with(this)
                        .load(storeImageUrl)
                        .centerCrop()
                        .placeholder(R.drawable.default1)
                        .into(binding.imageView) // დარწმუნდით, რომ XML-ში ბანერის ID არის ivStoreBanner
                }


                val itemsMap = storeSnapshot.child("items").value as? Map<String, Any>

                itemsMap?.forEach { (name, data) ->
                    val productData = data as? Map<String, Any>

                    val price = productData?.get("price").toString().toDoubleOrNull() ?: 0.0
                    val imageUrl = productData?.get("imageUrl").toString()

                    fullItemsList.add(StoreItem(
                        name = name,
                        price = price,
                        imageUrl = imageUrl,
                        category = storeName
                    ))
                }
            }
            filterProducts("")
        }
    }

    private fun setupSearchLogic() {
        binding.etSearchProducts.addTextChangedListener { text ->
            filterProducts(text.toString())
        }
    }

    private fun filterProducts(query: String) {
        filteredItemsList.clear()
        if (query.isEmpty()) {
            filteredItemsList.addAll(fullItemsList)
        } else {
            val lowerCaseQuery = query.lowercase()
            fullItemsList.forEach { item ->
                if (item.name.lowercase().contains(lowerCaseQuery)) {
                    filteredItemsList.add(item)
                }
            }
        }
        adapter.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}