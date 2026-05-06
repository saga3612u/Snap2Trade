package com.example.snap2trade

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Notification_screen : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_notification_screen, container, false)
        
        val rvNotifications = view.findViewById<RecyclerView>(R.id.rvNotifications)
        rvNotifications.layoutManager = LinearLayoutManager(context)
        
        val notificationList = listOf(
            NotificationItem.DateHeader("28 Mar, 2025"),
            NotificationItem.Content(
                1,
                android.R.drawable.stat_sys_upload, // Deposit icon
                "Deposit Successful",
                "Your deposit of $500 has been successfully added to your balance, You can start investing.",
                "10:33 PM",
                "deposit"
            ),
            NotificationItem.Content(
                2,
                android.R.drawable.stat_sys_download, // Withdraw icon
                "Withdraw Complete",
                "Your withdraw request of $500 has been processed successfully. The funds will be added to your account within 24 hrs.",
                "10:33 PM",
                "withdraw"
            ),
            NotificationItem.DateHeader("27 Mar, 2025"),
            NotificationItem.Content(
                3,
                R.drawable.ic_kapper, // Using available icon
                "Stock Alert : AAPL Upto 5%",
                "Kapper stock is up for 5% today. View your portfolio and see how it will affect your investing.",
                "10:33 PM",
                "alert"
            ),
            NotificationItem.Content(
                4,
                android.R.drawable.ic_menu_report_image, // Placeholder for Netflix icon
                "Stock Alert : AAPL Upto 5%",
                "Kapper stock is up for 5% today. View your portfolio and see how it will affect your investing.",
                "10:33 PM",
                "alert"
            ),
            NotificationItem.Content(
                5,
                android.R.drawable.stat_sys_upload,
                "Deposit Successful",
                "Your deposit of $500 has been successfully added to your balance, You can start investing.",
                "10:33 PM",
                "deposit"
            ),
            NotificationItem.Content(
                6,
                R.drawable.ic_kapper,
                "Stock Alert : AAPL Upto 5%",
                "Kapper stock is up for 5% today. View your portfolio and see how it will affect your investing.",
                "10:33 PM",
                "alert"
            )
        )
        
        rvNotifications.adapter = NotificationAdapter(notificationList)
        
        view.findViewById<View>(R.id.btnBack)?.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        
        return view
    }
}