package com.example.finals

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.finals.databinding.CardForMenuPg1Binding

class CardAdapter(
    private val itemList: List<StoreItem>,
    private val onItemClick: (StoreItem) -> Unit
) : RecyclerView.Adapter<CardAdapter.CardViewHolder>() {

    class CardViewHolder(val binding: CardForMenuPg1Binding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = CardForMenuPg1Binding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        val item = itemList[position]
        val params = holder.itemView.layoutParams as ViewGroup.MarginLayoutParams


        if (item.category == "EMPTY") {
            holder.itemView.visibility = View.INVISIBLE
            if (position in 3..5) { params.height = 200 }
        } else {
            holder.itemView.visibility = View.VISIBLE
            holder.binding.category.text = item.category
            params.height = ViewGroup.LayoutParams.WRAP_CONTENT


            val imageRes = when (item.category) {
                "Building tools \n and materials" -> R.drawable.img1
                "Groceries" -> R.drawable.img2
                "Pharmacy" -> R.drawable.img3
                else -> R.drawable.img4
            }


            Glide.with(holder.itemView.context)
                .load(imageRes)
                .centerCrop()
                .into(holder.binding.menuImage)

            holder.itemView.setOnClickListener { onItemClick(item) }
        }

        params.setMargins(0, 0, 0, 0)
        holder.itemView.layoutParams = params
    }

    override fun getItemCount(): Int = itemList.size
}