package com.example.finals

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class HistoryAdapter(private val orders: List<Order>) :
    RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val dateText: TextView = view.findViewById(R.id.historyDate)
        val priceText: TextView = view.findViewById(R.id.historyPrice)

        val itemsText: TextView = view.findViewById(R.id.historyItems)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_history_row, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val order = orders[position]
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

        holder.dateText.text = "Order: ${sdf.format(Date(order.timestamp))}"
        holder.priceText.text = "Total: ${String.format("%.2f", order.totalPrice)}₾"



        val itemsSummary = order.items.joinToString(separator = "\n") { item ->
            "• ${item.quantity}x ${item.name}"
        }

        holder.itemsText.text = itemsSummary
    }

    override fun getItemCount() = orders.size
}