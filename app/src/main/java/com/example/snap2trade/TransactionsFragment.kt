package com.example.snap2trade

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AutoCompleteTextView
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.*

class TransactionsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_transactions, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            findNavController().navigateUp()
        }

        val etFromDate = view.findViewById<AutoCompleteTextView>(R.id.etFromDate)
        val etToDate = view.findViewById<AutoCompleteTextView>(R.id.etToDate)

        etFromDate.setOnClickListener { showDatePicker(etFromDate) }
        etToDate.setOnClickListener { showDatePicker(etToDate) }

        val rvTransactions = view.findViewById<RecyclerView>(R.id.rvTransactions)
        rvTransactions.layoutManager = LinearLayoutManager(context)

        val transactions = listOf(
            Transaction("845212", "Withdraw", "11 Aug, 2025", 124.50, "Completed"),
            Transaction("845212", "Deposit", "11 Aug, 2025", 124.50, "Completed"),
            Transaction("845212", "Withdraw", "11 Aug, 2025", 124.50, "Completed"),
            Transaction("845212", "Deposit", "11 Aug, 2025", 124.50, "Completed"),
            Transaction("845212", "Withdraw", "11 Aug, 2025", 124.50, "Completed"),
            Transaction("845212", "Withdraw", "11 Aug, 2025", 124.50, "Completed"),
            Transaction("845212", "Withdraw", "11 Aug, 2025", 124.50, "Completed")
        )

        rvTransactions.adapter = TransactionsAdapter(transactions)
    }

    private fun showDatePicker(view: AutoCompleteTextView) {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            requireContext(),
            { _, year, month, day ->
                val date = String.format(Locale.getDefault(), "%02d %s, %d", day, getMonthName(month), year)
                view.setText(date)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun getMonthName(month: Int): String {
        return arrayOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")[month]
    }
}
