package com.example.snap2trade

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.*

class HoldingsAdapter(
    private val holdings: List<Holding>,
    private val onItemClick: (Holding) -> Unit
) : RecyclerView.Adapter<HoldingsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivIcon: ImageView = view.findViewById(R.id.ivStockIcon)
        val tvName: TextView = view.findViewById(R.id.tvStockName)
        val tvDetails: TextView = view.findViewById(R.id.tvStockDetails)
        val tvInvestedValue: TextView = view.findViewById(R.id.tvInvestedValue)
        val tvCurrentPrice: TextView = view.findViewById(R.id.tvCurrentPrice)
        val tvPriceChange: TextView = view.findViewById(R.id.tvPriceChange)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_holding, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val holding = holdings[position]
        holder.ivIcon.setImageResource(holding.iconRes)
        holder.tvName.text = holding.name
        holder.tvDetails.text = "Qty: ${holding.qty} | Avg: $${String.format("%.2f", holding.avgPrice)}"
        holder.tvInvestedValue.text = "$${String.format("%,d", holding.investedAmount.toInt())}"
        holder.tvCurrentPrice.text = "$${String.format("%.2f", holding.price)}"
        
        val sign = if (holding.changePercent >= 0) "+" else ""
        holder.tvPriceChange.text = "$sign${String.format("%.2f", holding.changePercent)}% ($${String.format("%.2f", holding.changeAmount)})"
        
        val color = if (holding.changePercent >= 0) {
            holder.itemView.context.getColor(R.color.green_positive)
        } else {
            holder.itemView.context.getColor(R.color.red_negative)
        }
        holder.tvPriceChange.setTextColor(color)

        holder.itemView.setOnClickListener { onItemClick(holding) }
    }

    override fun getItemCount() = holdings.size
}
