package com.example.finals

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.finals.databinding.FragmentStoreListBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class StoreList : Fragment(R.layout.fragment_store_list) {

    private var _binding: FragmentStoreListBinding? = null
    private val binding get() = _binding!!
    private val storesFromFirebase = mutableListOf<StoreData>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentStoreListBinding.bind(view)


        val node = arguments?.getString("categoryNode") ?: "stores"

        val adapter = StoreAdapter(storesFromFirebase) { selectedStore ->
            val bundle = Bundle().apply {
                putString("storeName", selectedStore.name)
                putString("categoryNode", node)
            }
            val selectionFragment = SelectionScreen()
            selectionFragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_container, selectionFragment)
                .addToBackStack(null)
                .commit()
        }

        binding.storeRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.storeRecyclerView.adapter = adapter


        val database = FirebaseDatabase.getInstance().getReference(node)
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                storesFromFirebase.clear()
                for (storeSnapshot in snapshot.children) {
                    val store = storeSnapshot.getValue(StoreData::class.java)
                    if (store != null) storesFromFirebase.add(store)
                }
                adapter.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {}
        })

        binding.backButtonStoreList.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}