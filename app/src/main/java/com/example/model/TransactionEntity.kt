package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: String,
    val amount: Double,     // negative for expenses, positive for income
    val timestamp: String,
    val groupDate: String   // e.g. "Today, Oct 24"
) {
    fun toTransaction(): Transaction {
        return Transaction(
            id = id,
            title = title,
            category = category,
            amount = amount,
            timestamp = timestamp,
            groupDate = groupDate
        )
    }

    companion object {
        fun fromTransaction(t: Transaction): TransactionEntity {
            return TransactionEntity(
                id = t.id,
                title = t.title,
                category = t.category,
                amount = t.amount,
                timestamp = t.timestamp,
                groupDate = t.groupDate
            )
        }
    }
}
