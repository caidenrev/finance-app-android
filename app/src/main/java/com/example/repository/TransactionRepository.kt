package com.example.repository

import com.example.model.Transaction
import com.example.model.TransactionDao
import com.example.model.TransactionEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TransactionRepository(private val transactionDao: TransactionDao) {

    val allTransactions: Flow<List<Transaction>> = transactionDao.getAllTransactions().map { entities ->
        entities.map { it.toTransaction() }
    }

    suspend fun insert(transaction: Transaction) {
        transactionDao.insertTransaction(TransactionEntity.fromTransaction(transaction))
    }

    suspend fun insertAll(transactions: List<Transaction>) {
        transactionDao.insertAll(transactions.map { TransactionEntity.fromTransaction(it) })
    }

    suspend fun deleteById(id: String) {
        transactionDao.deleteTransactionById(id)
    }
}
