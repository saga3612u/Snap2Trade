package com.example.snap2trade

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TransactionsAdapter(private val transactions: List<Transaction>) :
    RecyclerView.Adapter<TransactionsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivIcon: ImageView = view.findViewById(R.id.ivTypeIcon)
        val tvType: TextView = view.findViewById(R.id.tvType)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvAmount: TextView = view.findViewById(R.id.tvAmount)
        val viewBg: View = view.findViewById(R.id.viewTypeBg)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val transaction = transactions[position]
        holder.tvDate.text = transaction.date
        holder.tvType.text = "${transaction.type} | #${transaction.id}"
        
        val amountStr = if (transaction.type == "Withdraw" || transaction.type == "Buy") {
            holder.tvAmount.setTextColor(holder.itemView.context.getColor(R.color.red_negative))
            "-$$String.format(\"%.2f\", transaction.amount)"
        } else {
            holder.tvAmount.setTextColor(holder.itemView.context.getColor(R.color.green_positive))
            "+$$String.format(\"%.2f\", transaction.amount)"
        }
        holder.tvAmount.text = amountStr

        when (transaction.type) {
            "Withdraw" -> holder.ivIcon.setImageResource(android.R.drawable.stat_sys_download)
            "Deposit" -> holder.ivIcon.setImageResource(android.R.drawable.stat_sys_upload)
            "Buy" -> holder.ivIcon.setImageResource(android.R.drawable.ic_input_add)
            "Sell" -> holder.ivIcon.setImageResource(android.R.drawable.ic_delete)
        }
    }

    override fun getItemCount() = transactions.size
}
