package com.example.finals

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.finals.databinding.FragmentSearchBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class Search : Fragment(R.layout.fragment_search) {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: StoreAdapter
    private val allStoresFromFirebase = mutableListOf<StoreData>()
    private val filteredList = mutableListOf<StoreData>()


    private val categories = listOf("stores", "products", "pharmacy", "other")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSearchBinding.bind(view)

        setupRecyclerView()
        fetchAllCategories()
        setupSearchLogic()

        binding.backButtonSearch.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun setupRecyclerView() {

        adapter = StoreAdapter(filteredList) { selectedStore ->
            val bundle = Bundle().apply {
                putString("storeName", selectedStore.name)

                putString("categoryNode", selectedStore.categoryNode)
            }
            val selectionFragment = SelectionScreen()
            selectionFragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_container, selectionFragment)
                .addToBackStack(null)
                .commit()
        }
        binding.searchRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.searchRecyclerView.adapter = adapter
    }

    private fun fetchAllCategories() {
        val database = FirebaseDatabase.getInstance().reference
        allStoresFromFirebase.clear()

        for (node in categories) {
            database.child(node).addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    for (storeSnapshot in snapshot.children) {
                        val store = storeSnapshot.getValue(StoreData::class.java)
                        if (store != null) {

                            store.categoryNode = node


                            allStoresFromFirebase.removeAll { it.name == store.name }
                            allStoresFromFirebase.add(store)
                        }
                    }
                    filter(binding.etSearch.text.toString())
                }

                override fun onCancelled(error: DatabaseError) {}
            })
        }
    }

    private fun setupSearchLogic() {
        binding.etSearch.addTextChangedListener { text ->
            filter(text.toString())
        }
    }

    private fun filter(query: String) {
        filteredList.clear()
        if (query.isEmpty()) {
            filteredList.addAll(allStoresFromFirebase)
        } else {
            val lowerCaseQuery = query.lowercase()
            allStoresFromFirebase.forEach {
                if (it.name.lowercase().contains(lowerCaseQuery)) {
                    filteredList.add(it)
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