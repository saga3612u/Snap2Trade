package com.example.snap2trade

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class BuyFragment : Fragment() {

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
        return inflater.inflate(R.layout.fragment_buy, container, false)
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
        }

        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            findNavController().navigateUp()
        }

        view.findViewById<View>(R.id.btnReviewOrder).setOnClickListener {
            val bundle = Bundle().apply {
                putParcelable("holding", holding)
            }
            findNavController().navigate(R.id.action_buyFragment_to_reviewOrderFragment, bundle)
        }
    }
}
