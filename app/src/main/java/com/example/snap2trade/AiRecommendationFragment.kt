package com.example.snap2trade

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class AiRecommendationFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_ai_recommendation, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            findNavController().navigateUp()
        }

        // Initialize Risk Gauge
        val riskGauge = view.findViewById<RiskGaugeView>(R.id.riskGauge)
        riskGauge.setRiskLevel(50f) // 50 is "MEDIUM" in our RiskGaugeView

        val rvRecommendations = view.findViewById<RecyclerView>(R.id.rvRecommendations)
        rvRecommendations.layoutManager = LinearLayoutManager(context)

        val recommendations = listOf(
            Holding("101", "Tesla", "Tesla Inc.", 240.50, 4.20, 10.14, 0, 240.50, 0.0, android.R.drawable.ic_menu_gallery),
            Holding("102", "Apple", "Apple Inc.", 185.30, 1.10, 5.24, 0, 185.30, 0.0, android.R.drawable.ic_menu_gallery),
            Holding("103", "NVIDIA", "NVIDIA Corp.", 450.00, 3.50, 15.60, 0, 450.00, 0.0, android.R.drawable.ic_menu_gallery),
            Holding("104", "Microsoft", "Microsoft Corp.", 370.20, 0.80, 2.10, 0, 370.20, 0.0, android.R.drawable.ic_menu_gallery)
        )

        val adapter = RecommendationAdapter(recommendations) { holding ->
            val bundle = Bundle().apply {
                putParcelable("holding", holding)
            }
            findNavController().navigate(R.id.action_aiRecommendationFragment_to_stockDetailsFragment, bundle)
        }
        rvRecommendations.adapter = adapter

        val pieChart = view.findViewById<PieChart>(R.id.donutChart)
        setupAiDonutChart(pieChart)
    }

    private fun setupAiDonutChart(pieChart: PieChart) {
        val entries = listOf(
            PieEntry(65f, "Buy"),
            PieEntry(25f, "Hold"),
            PieEntry(10f, "Sell")
        )

        val dataSet = PieDataSet(entries, "")
        dataSet.colors = listOf(
            Color.parseColor("#2A9D8F"), // Teal (Buy)
            Color.parseColor("#E9C46A"), // Gold (Hold)
            Color.parseColor("#000000")  // Black (Sell)
        )
        dataSet.setDrawValues(false)

        val data = PieData(dataSet)
        pieChart.data = data
        
        pieChart.isDrawHoleEnabled = true
        pieChart.holeRadius = 70f
        pieChart.setHoleColor(Color.TRANSPARENT)
        pieChart.description.isEnabled = false
        pieChart.legend.isEnabled = false
        pieChart.setDrawEntryLabels(false)
        pieChart.animateY(1000)
        pieChart.invalidate()
    }
}
