package com.example.snap2trade

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class PortfolioAnalysisFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_portfolio_analysis, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            findNavController().navigateUp()
        }

        // Initialize Risk Gauge
        val riskGauge = view.findViewById<RiskGaugeView>(R.id.riskGauge)
        riskGauge.setRiskLevel(50f) // 50 represents "MEDIUM" risk

        val pieChart = view.findViewById<PieChart>(R.id.donutChartDiversification)
        setupDonutChart(pieChart)
    }

    private fun setupDonutChart(pieChart: PieChart) {
        val entries = listOf(
            PieEntry(73f, "Stocks"),
            PieEntry(21f, "Crypto"),
            PieEntry(1.24f, "ETF")
        )

        val dataSet = PieDataSet(entries, "")
        dataSet.colors = listOf(
            Color.parseColor("#2A9D8F"), // Teal
            Color.parseColor("#E9C46A"), // Gold
            Color.parseColor("#000000")  // Black
        )
        dataSet.setDrawValues(false)

        val data = PieData(dataSet)
        pieChart.data = data
        
        // Donut chart styling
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
