package com.example.model

import java.util.UUID

data class Transaction(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: String,   // "Food", "Shopping", "Transport", "Subscriptions", "Income"
    val amount: Double,     // negative for spent, positive for income
    val timestamp: String,  // e.g., "12:45 PM"
    val groupDate: String   // e.g., "Today, Oct 24", "Oct 23", "Oct 22"
)

data class Budget(
    val category: String,
    val spent: Double,
    val limit: Double,
    val colorHex: String    // Color accent for branding (e.g. #FB923C for Orange)
)
