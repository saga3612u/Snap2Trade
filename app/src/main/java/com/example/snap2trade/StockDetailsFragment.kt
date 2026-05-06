package com.example.snap2trade

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StockDetailsFragment : Fragment() {

    private var holding: Holding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            holding = it.getParcelable("holding")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_stock_details, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        holding?.let { h ->
            view.findViewById<ImageView>(R.id.ivStockIcon).setImageResource(h.iconRes)
            view.findViewById<TextView>(R.id.tvStockName).text = h.name
            view.findViewById<TextView>(R.id.tvStockFullName).text = h.fullName
            view.findViewById<TextView>(R.id.tvCurrentPrice).text = "$${String.format("%.2f", h.price)}"
            
            val sign = if (h.changePercent >= 0) "+" else ""
            view.findViewById<TextView>(R.id.tvPriceChange).text = "$sign${String.format("%.2f", h.changePercent)}%"
            
            view.findViewById<TextView>(R.id.tvInvestedAmount).text = "$${String.format("%,d", h.investedAmount.toInt())}"
            view.findViewById<TextView>(R.id.tvCurrentValue).text = "$${String.format("%,d", (h.price * h.qty).toInt())}"
            view.findViewById<TextView>(R.id.tvTotalQty).text = h.qty.toString()
            
            view.findViewById<TextView>(R.id.tvAvgPrice).text = "$${String.format("%.2f", h.avgPrice)}"
            view.findViewById<TextView>(R.id.tvMarketValue).text = "$${String.format("%.2f", h.price * h.qty)}"
        }

        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            findNavController().navigateUp()
        }

        view.findViewById<TextView>(R.id.tvViewAllTransactions).setOnClickListener {
            findNavController().navigate(R.id.action_stockDetailsFragment_to_transactionsFragment)
        }

        view.findViewById<Button>(R.id.btnBuy).setOnClickListener {
            val bundle = Bundle().apply {
                putParcelable("holding", holding)
            }
            findNavController().navigate(R.id.action_stockDetailsFragment_to_buyFragment, bundle)
        }

        // Setup mini transactions list
        val rvTransactions = view.findViewById<RecyclerView>(R.id.rvTransactions)
        rvTransactions.layoutManager = LinearLayoutManager(context)
        val transactions = listOf(
            Transaction("845212", "Withdraw", "11 Aug, 2025", 124.50, "Completed"),
            Transaction("845212", "Deposit", "11 Aug, 2025", 124.50, "Completed"),
            Transaction("845212", "Withdraw", "11 Aug, 2025", 124.50, "Completed")
        )
        rvTransactions.adapter = TransactionsAdapter(transactions)
    }
}
