package com.example.snap2trade

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecommendationAdapter(
    private val recommendations: List<Holding>,
    private val onItemClick: (Holding) -> Unit
) : RecyclerView.Adapter<RecommendationAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivLogo: ImageView = view.findViewById(R.id.ivStockLogo)
        val tvName: TextView = view.findViewById(R.id.tvStockName)
        val tvFullName: TextView = view.findViewById(R.id.tvStockFullName)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
        val tvPercent: TextView = view.findViewById(R.id.tvPercent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_explore_stock, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val stock = recommendations[position]
        holder.ivLogo.setImageResource(stock.iconRes)
        holder.tvName.text = stock.name
        holder.tvFullName.text = stock.fullName
        holder.tvPrice.text = "$${String.format("%.2f", stock.price)}"
        
        val sign = if (stock.changePercent >= 0) "+" else ""
        holder.tvPercent.text = "$sign${String.format("%.2f", stock.changePercent)}%"
        
        val color = if (stock.changePercent >= 0) {
            holder.itemView.context.getColor(R.color.green_positive)
        } else {
            holder.itemView.context.getColor(R.color.red_negative)
        }
        holder.tvPercent.setTextColor(color)

        holder.itemView.setOnClickListener { onItemClick(stock) }
    }

    override fun getItemCount() = recommendations.size
}
