package com.example.snap2trade

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Holding(
    val id: String,
    val name: String,
    val fullName: String,
    val price: Double,
    val changePercent: Double,
    val changeAmount: Double,
    val qty: Int,
    val avgPrice: Double,
    val investedAmount: Double,
    val iconRes: Int
) : Parcelable

@Parcelize
data class Transaction(
    val id: String,
    val type: String, // "Deposit", "Withdraw", "Buy", "Sell"
    val date: String,
    val amount: Double,
    val status: String
) : Parcelable
