package com.example.finals

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.finals.databinding.CardItemSelectionBinding

class SelectionAdapter(
    private val itemList: List<StoreItem>,
    private val onQuantityChange: (StoreItem) -> Unit
) : RecyclerView.Adapter<SelectionAdapter.SelectionViewHolder>() {

    class SelectionViewHolder(val binding: CardItemSelectionBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SelectionViewHolder {
        val binding = CardItemSelectionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return SelectionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SelectionViewHolder, position: Int) {
        val item = itemList[position]

        holder.binding.itemName.text = item.name
        holder.binding.tvQuantity.text = item.quantity.toString()


        if (item.imageUrl.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(item.imageUrl)
                .centerCrop()
                .placeholder(android.R.drawable.progress_horizontal)
                .error(android.R.drawable.stat_notify_error)
                .into(holder.binding.itemImage)
        }

        holder.binding.btnPlus.setOnClickListener {
            item.quantity++
            holder.binding.tvQuantity.text = item.quantity.toString()
            onQuantityChange(item)
        }

        holder.binding.btnMinus.setOnClickListener {
            if (item.quantity > 0) {
                item.quantity--
                holder.binding.tvQuantity.text = item.quantity.toString()
                onQuantityChange(item)
            }
        }
    }

    override fun getItemCount(): Int = itemList.size
}