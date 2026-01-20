package com.example.finals

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.finals.databinding.CardForStoreBinding

class StoreAdapter(
    private val stores: List<StoreData>,
    private val onStoreClick: (StoreData) -> Unit
) : RecyclerView.Adapter<StoreAdapter.StoreViewHolder>() {

    class StoreViewHolder(val binding: CardForStoreBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoreViewHolder {
        val binding = CardForStoreBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoreViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StoreViewHolder, position: Int) {
        val store = stores[position]

        holder.binding.storeName.text = store.name
        holder.binding.scoreText.text = "${store.score}%"
        holder.binding.deliveryTimeText.text = "${store.time} min"
        holder.binding.deliveryFeeText.text = "${store.fee} ₾"

        // GLIDE IMPLEMENTATION FOR STORE LOGO
        Glide.with(holder.itemView.context)
            .load(store.imageUrl)
            .centerCrop()
            .placeholder(android.R.drawable.progress_horizontal)
            .error(android.R.drawable.stat_notify_error)
            .into(holder.binding.storeImage) // Ensure XML ID is @+id/storeImage

        holder.itemView.setOnClickListener {
            onStoreClick(store)
        }
    }

    override fun getItemCount(): Int = stores.size
}