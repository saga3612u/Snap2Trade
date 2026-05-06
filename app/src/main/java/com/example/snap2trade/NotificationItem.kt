package com.example.snap2trade

sealed class NotificationItem {
    data class DateHeader(val date: String) : NotificationItem()
    data class Content(
        val id: Int,
        val iconRes: Int,
        val title: String,
        val message: String,
        val time: String,
        val type: String // "deposit", "withdraw", "alert"
    ) : NotificationItem()
}