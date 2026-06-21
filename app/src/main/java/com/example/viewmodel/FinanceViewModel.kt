package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.AppDatabase
import com.example.model.Budget
import com.example.model.Content
import com.example.model.GeminiRequest
import com.example.model.Part
import com.example.model.Transaction
import com.example.repository.TransactionRepository
import com.example.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed interface GeminiState {
    object Idle : GeminiState
    object Loading : GeminiState
    data class Success(val insight: String) : GeminiState
    data class Error(val message: String) : GeminiState
}

class FinanceViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository = TransactionRepository(database.transactionDao())

    // Observe transactions from Room reactively
    val transactions: StateFlow<List<Transaction>> = repository.allTransactions
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        // Pre-populate with beautiful soft-brutalist template items if database starts empty
        viewModelScope.launch {
            repository.allTransactions.first().let { currentList ->
                if (currentList.isEmpty()) {
                    val defaultList = listOf(
                        Transaction(
                            title = "Starbucks Coffee",
                            category = "Food",
                            amount = -15.50,
                            timestamp = "Today, 08:45 AM",
                            groupDate = "Today, Oct 24"
                        ),
                        Transaction(
                            title = "Zara Fashion",
                            category = "Shopping",
                            amount = -184.00,
                            timestamp = "Yesterday, 06:12 PM",
                            groupDate = "Oct 23"
                        ),
                        Transaction(
                            title = "Voltage Salary",
                            category = "Income",
                            amount = 4200.00,
                            timestamp = "Oct 28, 2023",
                            groupDate = "Oct 23"
                        ),
                        Transaction(
                            title = "The Burger Joint",
                            category = "Food",
                            amount = -24.50,
                            timestamp = "12:45 PM",
                            groupDate = "Today, Oct 24"
                        ),
                        Transaction(
                            title = "Uber Trip",
                            category = "Transport",
                            amount = -12.80,
                            timestamp = "09:12 AM",
                            groupDate = "Today, Oct 24"
                        ),
                        Transaction(
                            title = "Salary Deposit",
                            category = "Income",
                            amount = 2450.80,
                            timestamp = "02:00 PM",
                            groupDate = "Oct 23"
                        ),
                        Transaction(
                            title = "Netflix Premium",
                            category = "Subscriptions",
                            amount = -15.99,
                            timestamp = "07:00 AM",
                            groupDate = "Oct 23"
                        ),
                        Transaction(
                            title = "Uniqlo Store",
                            category = "Shopping",
                            amount = -89.00,
                            timestamp = "05:30 PM",
                            groupDate = "Oct 22"
                        )
                    )
                    repository.insertAll(defaultList)
                }
            }
        }
    }

    // Dynamic financials computed in real-time
    private val baselineStartingBalance = 38950.00

    val balanceState: StateFlow<Double> = transactions.map { list ->
        baselineStartingBalance + list.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), baselineStartingBalance)

    val totalSpentState: StateFlow<Double> = transactions.map { list ->
        list.filter { it.amount < 0 }.sumOf { -it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 2450.80)

    val cashFlowIncreaseState: StateFlow<String> = transactions.map { list ->
        val incomes = list.filter { it.amount > 0 }.sumOf { it.amount }
        val expenses = list.filter { it.amount < 0 }.sumOf { -it.amount }
        if (expenses == 0.0) "+100.0%"
        else {
            val ratio = (incomes / expenses * 10).coerceIn(4.0, 18.5)
            String.format("+%.1f%%", ratio)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "+12.4%")

    // Budgets mappings
    val budgetsState: StateFlow<List<Budget>> = transactions.map { list ->
        val foodSpent = list.filter { it.category == "Food" && it.amount < 0 }.sumOf { -it.amount }
        val shoppingSpent = list.filter { it.category == "Shopping" && it.amount < 0 }.sumOf { -it.amount }
        val transportSpent = list.filter { it.category == "Transport" && it.amount < 0 }.sumOf { -it.amount }
        val subsSpent = list.filter { it.category == "Subscriptions" && it.amount < 0 }.sumOf { -it.amount }

        listOf(
            Budget("Food", foodSpent, 600.0, "#FB923C"), // Orange Accent
            Budget("Entertainment", shoppingSpent + subsSpent, 300.2, "#C084FC"), // Purple Accent
            Budget("Transport", transportSpent, 400.0, "#60A5FA") // Blue Accent
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Search and Filter logic for History screen
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedMonth = MutableStateFlow("October 2023")
    val selectedMonth = _selectedMonth.asStateFlow()

    val filteredTransactions: StateFlow<List<Transaction>> = combine(
        transactions, _searchQuery
    ) { list, query ->
        if (query.isBlank()) {
            list
        } else {
            list.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.category.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateSelectedMonth(month: String) {
        _selectedMonth.value = month
    }

    // Manual Entry functions representing non-dead-end UI
    fun addNewTransaction(title: String, category: String, amount: Double) {
        viewModelScope.launch {
            val isIncome = category == "Income"
            val signedAmount = if (isIncome) amount else -amount
            val newTx = Transaction(
                title = title,
                category = category,
                amount = signedAmount,
                timestamp = "Today, 09:10 AM",
                groupDate = "Today, Oct 24"
            )
            repository.insert(newTx)
        }
    }

    fun deleteTransaction(id: String) {
        viewModelScope.launch {
            repository.deleteById(id)
        }
    }

    // --- Gemini API Support ---
    private val _geminiState = MutableStateFlow<GeminiState>(GeminiState.Idle)
    val geminiState = _geminiState.asStateFlow()

    fun isGeminiKeyConfigured(): Boolean {
        return try {
            val key = com.example.BuildConfig.GEMINI_API_KEY
            key.isNotBlank() && !key.contains("MY_GEMINI_API_KEY") && key != "null"
        } catch (e: Exception) {
            false
        }
    }

    fun triggerGeminiInsight(customUserPrompt: String? = null) {
        viewModelScope.launch {
            _geminiState.value = GeminiState.Loading

            if (!isGeminiKeyConfigured()) {
                // Return descriptive offline fallback with instructions if key is absent
                _geminiState.value = GeminiState.Success(
                    "You've hit a limit warning on Entertainment (at 92%) because of Netflix and Zara. Switch to home-brewed coffee to save Rp 500k/month immediately, champ!\n\n(Configure your GEMINI_API_KEY in the AI Studio Secrets panel to get continuous, dynamic AI analysis specific to your custom purchases!)"
                )
                return@launch
            }

            try {
                val txs = transactions.value
                val balance = balanceState.value
                val budgets = budgetsState.value

                val systemPrompt = """
                    You are "Voltage AI", a witty financial coach inside 'Voltage Finance', a Neobrutalist financial tracker app.
                    Your tone is flat-bold, blunt, high-contrast, slightly sarcastic but highly practical and supportive.
                    Analyze current user status:
                    - Cash Balance: $$balance
                    - Budgets: ${budgets.joinToString { "${it.category} spent $$${it.spent} of $$${it.limit}" }}
                    - Last purchases: ${txs.take(5).joinToString { "${it.title} spent $$${-it.amount}" }}

                    Tell the user exactly how to cut back on their spending based on their specific transaction list. Keep it under 3 concise sentences. Start with an energetic statement!
                """.trimIndent()

                val userPromptText = customUserPrompt ?: "Generate a concise summary of my financial behavior."

                val contentsList = listOf(
                    Content(
                        parts = listOf(
                            Part(text = "$systemPrompt\n\nUser request: $userPromptText")
                        )
                    )
                )

                val result = withContext(Dispatchers.IO) {
                    val apiResponse = RetrofitClient.geminiApi.generateContent(
                        apiKey = com.example.BuildConfig.GEMINI_API_KEY,
                        request = GeminiRequest(contents = contentsList)
                    )
                    apiResponse.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                        ?: "Voltage AI is currently digesting data. Try again shortly!"
                }

                _geminiState.value = GeminiState.Success(result)
            } catch (e: Exception) {
                _geminiState.value = GeminiState.Error("Failed to reach Voltage AI: ${e.localizedMessage}")
            }
        }
    }
}
