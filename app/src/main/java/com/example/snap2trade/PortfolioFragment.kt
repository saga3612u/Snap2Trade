package com.example.snap2trade

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PortfolioFragment : Fragment() {

    private lateinit var rvHoldings: RecyclerView
    private lateinit var holdingsAdapter: HoldingsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_portfolio, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvHoldings = view.findViewById(R.id.rvHoldings)
        rvHoldings.layoutManager = LinearLayoutManager(context)

        val holdings = listOf(
            Holding("1", "Kapper Steels", "Kapper Steels Inc.", 124.50, 2.50, 24.14, 100, 124.50, 10000.0, R.drawable.ic_kapper),
            Holding("2", "Seklover", "Seklover Group", 124.50, 2.50, 24.14, 100, 124.50, 10000.0, R.drawable.ic_seklover),
            Holding("3", "Kapper Steels", "Kapper Steels Inc.", 124.50, 2.50, 24.14, 100, 124.50, 10000.0, R.drawable.ic_kapper2),
            Holding("4", "Seklover", "Seklover Group", 124.50, 2.50, 24.14, 100, 124.50, 10000.0, R.drawable.ic_seklover2)
        )

        holdingsAdapter = HoldingsAdapter(holdings) { holding ->
            val bundle = Bundle().apply {
                putParcelable("holding", holding)
            }
            findNavController().navigate(R.id.action_navigation_portfolio_to_stockDetailsFragment, bundle)
        }
        rvHoldings.adapter = holdingsAdapter

        view.findViewById<View>(R.id.btnViewAnalysis).setOnClickListener {
            findNavController().navigate(R.id.action_navigation_portfolio_to_portfolioAnalysisFragment)
        }

        view.findViewById<View>(R.id.btnAIRecommendation).setOnClickListener {
            findNavController().navigate(R.id.action_navigation_portfolio_to_aiRecommendationFragment)
        }
    }
}
